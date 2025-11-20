"""
Data models for the Split Bill App
"""

from pydantic import BaseModel, EmailStr
from typing import List, Optional, Dict
from datetime import datetime
from bson import ObjectId


class PyObjectId(ObjectId):
    @classmethod
    def __get_validators__(cls):
        yield cls.validate

    @classmethod
    def validate(cls, v):
        if not ObjectId.is_valid(v):
            raise ValueError("Invalid objectid")
        return ObjectId(v)

    @classmethod
    def __modify_schema__(cls, field_schema):
        field_schema.update(type="string")


class User(BaseModel):
    id: Optional[PyObjectId] = None
    email: Optional[EmailStr] = None
    phone: Optional[str] = None
    name: Optional[str] = None
    anonymous_id: Optional[str] = None
    created_at: datetime = datetime.utcnow()
    updated_at: datetime = datetime.utcnow()

    class Config:
        arbitrary_types_allowed = True
        json_encoders = {ObjectId: str}


class Receipt(BaseModel):
    id: Optional[PyObjectId] = None
    user_id: str
    total_amount: float
    items: List[Dict] = []
    merchant_name: Optional[str] = None
    image_url: Optional[str] = None
    created_at: datetime = datetime.utcnow()

    class Config:
        arbitrary_types_allowed = True
        json_encoders = {ObjectId: str}


class Expense(BaseModel):
    id: Optional[PyObjectId] = None
    user_id: str
    group_id: Optional[str] = None
    receipt_id: Optional[str] = None
    total_amount: float
    participants: List[str]
    split_type: str  # "equal", "custom", "item-wise"
    per_person_amount: Dict[str, float]  # {user_id: amount}
    custom_amounts: Optional[Dict[str, float]] = None
    items: Optional[List[Dict]] = None
    created_at: datetime = datetime.utcnow()

    class Config:
        arbitrary_types_allowed = True
        json_encoders = {ObjectId: str}


class Group(BaseModel):
    id: Optional[PyObjectId] = None
    name: str
    description: Optional[str] = None
    members: List[str]  # User IDs
    created_by: str
    created_at: datetime = datetime.utcnow()
    updated_at: datetime = datetime.utcnow()

    class Config:
        arbitrary_types_allowed = True
        json_encoders = {ObjectId: str}


