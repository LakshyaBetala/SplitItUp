"""
Seed script to populate database with sample data
"""

import asyncio
from datetime import datetime, timedelta
from database.db import connect_database, get_database
from models import User, Group, Expense, Receipt
import random


async def seed_database():
    """Seed database with sample data"""
    await connect_database()
    db = await get_database()
    
    # Clear existing data (optional - comment out in production)
    # await db.users.delete_many({})
    # await db.groups.delete_many({})
    # await db.expenses.delete_many({})
    # await db.receipts.delete_many({})
    
    # Create sample users
    users = []
    for i in range(5):
        user = User(
            email=f"user{i+1}@example.com",
            phone=f"+9198765432{i}",
            name=f"User {i+1}",
            anonymous_id=f"anon_{i+1}"
        )
        result = await db.users.insert_one(user.dict())
        user.id = result.inserted_id
        users.append(user)
        print(f"Created user: {user.name} ({user.id})")
    
    # Create sample groups
    groups = []
    group1 = Group(
        name="Weekend Trip",
        description="Goa trip expenses",
        members=[str(users[0].id), str(users[1].id), str(users[2].id)],
        created_by=str(users[0].id)
    )
    result = await db.groups.insert_one(group1.dict())
    group1.id = result.inserted_id
    groups.append(group1)
    print(f"Created group: {group1.name}")
    
    group2 = Group(
        name="Office Lunch",
        description="Daily lunch expenses",
        members=[str(users[2].id), str(users[3].id), str(users[4].id)],
        created_by=str(users[2].id)
    )
    result = await db.groups.insert_one(group2.dict())
    group2.id = result.inserted_id
    groups.append(group2)
    print(f"Created group: {group2.name}")
    
    # Create sample expenses
    for i in range(10):
        group = random.choice(groups)
        participants = group.members[:random.randint(2, len(group.members))]
        total = round(random.uniform(100, 5000), 2)
        
        # Calculate equal split
        per_person = total / len(participants)
        per_person_amount = {pid: round(per_person, 2) for pid in participants}
        
        expense = Expense(
            user_id=random.choice(participants),
            group_id=str(group.id),
            total_amount=total,
            participants=participants,
            split_type="equal",
            per_person_amount=per_person_amount,
            created_at=datetime.utcnow() - timedelta(days=random.randint(0, 30))
        )
        result = await db.expenses.insert_one(expense.dict())
        print(f"Created expense: ₹{total} split among {len(participants)} people")
    
    # Create sample receipts
    for i in range(5):
        user = random.choice(users)
        receipt = Receipt(
            user_id=str(user.id),
            total_amount=round(random.uniform(200, 3000), 2),
            items=[
                {"name": f"Item {j+1}", "price": round(random.uniform(50, 500), 2), "quantity": 1}
                for j in range(random.randint(2, 8))
            ],
            merchant_name=f"Merchant {i+1}",
            created_at=datetime.utcnow() - timedelta(days=random.randint(0, 15))
        )
        result = await db.receipts.insert_one(receipt.dict())
        print(f"Created receipt: ₹{receipt.total_amount} from {receipt.merchant_name}")
    
    print("\n✅ Database seeded successfully!")
    print(f"Created: {len(users)} users, {len(groups)} groups, 10 expenses, 5 receipts")


if __name__ == "__main__":
    asyncio.run(seed_database())


