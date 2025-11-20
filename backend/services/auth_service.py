"""
Authentication service
Handles user creation and authentication
"""

import uuid
from typing import Optional
from datetime import datetime
from models import User
from database.db import get_database
import logging

logger = logging.getLogger(__name__)


class AuthService:
    """Service for handling authentication and user management"""
    
    async def create_or_get_user(
        self,
        email: Optional[str] = None,
        phone: Optional[str] = None,
        name: Optional[str] = None
    ) -> User:
        """Create a new user or get existing user"""
        db = await get_database()
        
        # Try to find existing user
        query = {}
        if email:
            query["email"] = email
        elif phone:
            query["phone"] = phone
        
        existing_user = await db.users.find_one(query)
        
        if existing_user:
            user = User(**existing_user)
            # Update name if provided
            if name and not user.name:
                from bson import ObjectId
                await db.users.update_one(
                    {"_id": ObjectId(str(user.id))},
                    {"$set": {"name": name, "updated_at": datetime.utcnow()}}
                )
                user.name = name
            return user
        
        # Create new user
        anonymous_id = str(uuid.uuid4())
        user = User(
            email=email,
            phone=phone,
            name=name,
            anonymous_id=anonymous_id
        )
        
        result = await db.users.insert_one(user.dict())
        user.id = result.inserted_id
        
        logger.info(f"Created new user: {user.id}")
        return user
    
    async def verify_token(self, token: str) -> Optional[User]:
        """Verify authentication token and return user"""
        # For MVP, we'll use a simple token scheme
        # In production, use JWT or Firebase Auth tokens
        db = await get_database()
        
        # Simple implementation: token could be user_id or anonymous_id
        from bson import ObjectId
        try:
            # Try as ObjectId first
            user = await db.users.find_one({"_id": ObjectId(token)})
            if user:
                return User(**user)
        except:
            pass
        
        # Try as anonymous_id
        user = await db.users.find_one({"anonymous_id": token})
        
        if user:
            return User(**user)
        
        return None

