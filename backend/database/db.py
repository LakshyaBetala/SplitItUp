"""
Database connection and configuration
Supports both MongoDB Atlas and Firestore
"""

import os
from motor.motor_asyncio import AsyncIOMotorClient
from typing import Optional
import logging

logger = logging.getLogger(__name__)

# Database instance
_database = None
_client = None


async def get_database():
    """Get database instance"""
    global _database
    
    if _database is None:
        await connect_database()
    
    return _database


async def connect_database():
    """Connect to MongoDB Atlas"""
    global _database, _client
    
    mongodb_url = os.getenv("MONGODB_URL", "mongodb://localhost:27017")
    database_name = os.getenv("DATABASE_NAME", "split_bill_app")
    
    try:
        _client = AsyncIOMotorClient(mongodb_url)
        _database = _client[database_name]
        
        # Test connection
        await _client.admin.command('ping')
        logger.info(f"Connected to MongoDB: {database_name}")
        
        # Create indexes
        await create_indexes()
        
    except Exception as e:
        logger.error(f"Failed to connect to MongoDB: {e}")
        raise


async def create_indexes():
    """Create database indexes for better performance"""
    global _database
    
    if _database is None:
        return
    
    try:
        # Users collection indexes
        await _database.users.create_index("email", unique=True, sparse=True)
        await _database.users.create_index("phone", unique=True, sparse=True)
        await _database.users.create_index("anonymous_id", unique=True, sparse=True)
        
        # Expenses collection indexes
        await _database.expenses.create_index("user_id")
        await _database.expenses.create_index("group_id")
        await _database.expenses.create_index("participants")
        await _database.expenses.create_index("created_at")
        
        # Groups collection indexes
        await _database.groups.create_index("members")
        await _database.groups.create_index("created_by")
        
        # Receipts collection indexes
        await _database.receipts.create_index("user_id")
        await _database.receipts.create_index("created_at")
        
        logger.info("Database indexes created successfully")
    except Exception as e:
        logger.warning(f"Failed to create indexes: {e}")


async def close_database():
    """Close database connection"""
    global _client
    
    if _client:
        _client.close()
        logger.info("Database connection closed")


