"""
Split Bill App - FastAPI Backend
Main application entry point with all API endpoints
"""

from fastapi import FastAPI, HTTPException, Depends, UploadFile, File
from fastapi.middleware.cors import CORSMiddleware
from fastapi.security import HTTPBearer, HTTPAuthorizationCredentials
from pydantic import BaseModel, EmailStr
from typing import List, Optional
from datetime import datetime
import os
from dotenv import load_dotenv

from services.auth_service import AuthService
from services.ocr_service import OCRService
from services.split_service import SplitService
from services.group_service import GroupService
from database.db import get_database
from models import User, Expense, Group, Receipt

load_dotenv()

app = FastAPI(
    title="Split Bill API",
    description="Backend API for Split Bill Android App",
    version="0.1.0"
)

# CORS middleware
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Configure appropriately for production
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

security = HTTPBearer()

# Initialize services
auth_service = AuthService()
ocr_service = OCRService()
split_service = SplitService()
group_service = GroupService()


# Pydantic models for request/response
class UserCreate(BaseModel):
    email: Optional[EmailStr] = None
    phone: Optional[str] = None
    name: Optional[str] = None


class UserResponse(BaseModel):
    id: str
    email: Optional[str]
    phone: Optional[str]
    name: Optional[str]
    created_at: datetime

    class Config:
        from_attributes = True


class ReceiptUploadResponse(BaseModel):
    receipt_id: str
    total_amount: float
    items: List[dict]
    merchant_name: Optional[str]
    date: Optional[datetime]


class SplitCreateRequest(BaseModel):
    receipt_id: Optional[str] = None
    total_amount: float
    participants: List[str]  # User IDs
    split_type: str  # "equal", "custom", "item-wise"
    custom_amounts: Optional[dict] = None  # {user_id: amount}
    items: Optional[List[dict]] = None  # For item-wise splits


class SplitResponse(BaseModel):
    split_id: str
    total_amount: float
    per_person_amount: dict  # {user_id: amount}
    upi_deeplink: str
    upi_message: str
    created_at: datetime


class GroupCreateRequest(BaseModel):
    name: str
    description: Optional[str] = None
    members: List[str]  # User IDs


class GroupResponse(BaseModel):
    group_id: str
    name: str
    description: Optional[str]
    members: List[str]
    created_at: datetime


class HistoryResponse(BaseModel):
    expenses: List[dict]
    total_count: int


# Dependency to get current user
async def get_current_user(credentials: HTTPAuthorizationCredentials = Depends(security)):
    token = credentials.credentials
    user = await auth_service.verify_token(token)
    if not user:
        raise HTTPException(status_code=401, detail="Invalid authentication token")
    return user


# Health check
@app.get("/")
async def root():
    return {"message": "Split Bill API", "version": "0.1.0", "status": "healthy"}


# Auth endpoints
@app.post("/auth", response_model=UserResponse)
async def authenticate(user_data: UserCreate):
    """Optional minimal auth - creates or retrieves user"""
    try:
        user = await auth_service.create_or_get_user(
            email=user_data.email,
            phone=user_data.phone,
            name=user_data.name
        )
        return UserResponse(
            id=str(user.id),
            email=user.email,
            phone=user.phone,
            name=user.name,
            created_at=user.created_at
        )
    except Exception as e:
        raise HTTPException(status_code=400, detail=str(e))


@app.get("/auth/me", response_model=UserResponse)
async def get_current_user_info(current_user: User = Depends(get_current_user)):
    """Get current authenticated user info"""
    return UserResponse(
        id=str(current_user.id),
        email=current_user.email,
        phone=current_user.phone,
        name=current_user.name,
        created_at=current_user.created_at
    )


# Receipt upload and OCR
@app.post("/upload-receipt", response_model=ReceiptUploadResponse)
async def upload_receipt(
    file: UploadFile = File(...),
    current_user: User = Depends(get_current_user)
):
    """Upload receipt image and process with OCR"""
    try:
        # Save uploaded file temporarily
        file_content = await file.read()
        
        # Process with OCR
        ocr_result = await ocr_service.process_receipt(file_content)
        
        # Save receipt to database
        db = await get_database()
        receipt = Receipt(
            user_id=str(current_user.id),
            total_amount=ocr_result["total_amount"],
            items=ocr_result.get("items", []),
            merchant_name=ocr_result.get("merchant_name"),
            image_url=ocr_result.get("image_url"),
            created_at=datetime.utcnow()
        )
        await db.receipts.insert_one(receipt.dict())
        
        return ReceiptUploadResponse(
            receipt_id=str(receipt.id),
            total_amount=ocr_result["total_amount"],
            items=ocr_result.get("items", []),
            merchant_name=ocr_result.get("merchant_name"),
            date=receipt.created_at
        )
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"OCR processing failed: {str(e)}")


# Split creation
@app.post("/create-split", response_model=SplitResponse)
async def create_split(
    split_data: SplitCreateRequest,
    current_user: User = Depends(get_current_user)
):
    """Create a new expense split"""
    try:
        # Calculate split amounts
        split_result = await split_service.calculate_split(
            total_amount=split_data.total_amount,
            participants=split_data.participants,
            split_type=split_data.split_type,
            custom_amounts=split_data.custom_amounts,
            items=split_data.items
        )
        
        # Generate UPI deeplink and message
        upi_data = split_service.generate_upi_deeplink(
            amount=split_result["per_person_amount"][str(current_user.id)],
            note=f"Split bill payment"
        )
        
        # Save expense to database
        db = await get_database()
        expense = Expense(
            user_id=str(current_user.id),
            total_amount=split_data.total_amount,
            participants=split_data.participants,
            split_type=split_data.split_type,
            per_person_amount=split_result["per_person_amount"],
            receipt_id=split_data.receipt_id,
            created_at=datetime.utcnow()
        )
        result = await db.expenses.insert_one(expense.dict())
        
        return SplitResponse(
            split_id=str(result.inserted_id),
            total_amount=split_data.total_amount,
            per_person_amount=split_result["per_person_amount"],
            upi_deeplink=upi_data["deeplink"],
            upi_message=upi_data["message"],
            created_at=expense.created_at
        )
    except Exception as e:
        raise HTTPException(status_code=400, detail=str(e))


# Group management
@app.post("/group", response_model=GroupResponse)
async def create_group(
    group_data: GroupCreateRequest,
    current_user: User = Depends(get_current_user)
):
    """Create a new group"""
    try:
        db = await get_database()
        group = Group(
            name=group_data.name,
            description=group_data.description,
            members=group_data.members + [str(current_user.id)],  # Add creator
            created_by=str(current_user.id),
            created_at=datetime.utcnow()
        )
        result = await db.groups.insert_one(group.dict())
        
        return GroupResponse(
            group_id=str(result.inserted_id),
            name=group.name,
            description=group.description,
            members=group.members,
            created_at=group.created_at
        )
    except Exception as e:
        raise HTTPException(status_code=400, detail=str(e))


@app.get("/group/{group_id}", response_model=GroupResponse)
async def get_group(group_id: str, current_user: User = Depends(get_current_user)):
    """Get group details"""
    db = await get_database()
    group = await db.groups.find_one({"_id": group_id})
    if not group:
        raise HTTPException(status_code=404, detail="Group not found")
    return GroupResponse(**group)


@app.post("/group/{group_id}/join")
async def join_group(group_id: str, current_user: User = Depends(get_current_user)):
    """Join an existing group"""
    db = await get_database()
    result = await db.groups.update_one(
        {"_id": group_id},
        {"$addToSet": {"members": str(current_user.id)}}
    )
    if result.matched_count == 0:
        raise HTTPException(status_code=404, detail="Group not found")
    return {"message": "Successfully joined group", "group_id": group_id}


@app.get("/group", response_model=List[GroupResponse])
async def list_user_groups(current_user: User = Depends(get_current_user)):
    """List all groups for current user"""
    db = await get_database()
    groups = await db.groups.find({"members": str(current_user.id)}).to_list(length=100)
    return [GroupResponse(**group) for group in groups]


# History
@app.get("/history", response_model=HistoryResponse)
async def get_history(
    group_id: Optional[str] = None,
    limit: int = 50,
    offset: int = 0,
    current_user: User = Depends(get_current_user)
):
    """Get expense history for user or group"""
    db = await get_database()
    query = {}
    
    if group_id:
        query["group_id"] = group_id
    else:
        # User's personal expenses or expenses where user is a participant
        query["$or"] = [
            {"user_id": str(current_user.id)},
            {"participants": str(current_user.id)}
        ]
    
    expenses = await db.expenses.find(query).skip(offset).limit(limit).to_list(length=limit)
    total = await db.expenses.count_documents(query)
    
    return HistoryResponse(
        expenses=[expense for expense in expenses],
        total_count=total
    )


if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)


