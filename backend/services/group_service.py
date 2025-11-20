"""
Group management service
"""

from typing import List, Optional
from models import Group
from database.db import get_database
import logging

logger = logging.getLogger(__name__)


class GroupService:
    """Service for managing groups"""
    
    async def create_group(
        self,
        name: str,
        description: Optional[str],
        members: List[str],
        created_by: str
    ) -> Group:
        """Create a new group"""
        db = await get_database()
        
        group = Group(
            name=name,
            description=description,
            members=members,
            created_by=created_by
        )
        
        result = await db.groups.insert_one(group.dict())
        group.id = result.inserted_id
        
        logger.info(f"Created group: {group.id}")
        return group
    
    async def get_group(self, group_id: str) -> Optional[Group]:
        """Get group by ID"""
        db = await get_database()
        group_data = await db.groups.find_one({"_id": group_id})
        
        if group_data:
            return Group(**group_data)
        return None
    
    async def add_member(self, group_id: str, user_id: str) -> bool:
        """Add member to group"""
        db = await get_database()
        result = await db.groups.update_one(
            {"_id": group_id},
            {"$addToSet": {"members": user_id}}
        )
        return result.modified_count > 0
    
    async def get_user_groups(self, user_id: str) -> List[Group]:
        """Get all groups for a user"""
        db = await get_database()
        groups_data = await db.groups.find({"members": user_id}).to_list(length=100)
        return [Group(**g) for g in groups_data]


