"""
Split calculation service
Handles different split types: equal, custom, item-wise
"""

from typing import Dict, List, Optional
import logging

logger = logging.getLogger(__name__)


class SplitService:
    """Service for calculating bill splits"""
    
    async def calculate_split(
        self,
        total_amount: float,
        participants: List[str],
        split_type: str,
        custom_amounts: Optional[Dict[str, float]] = None,
        items: Optional[List[Dict]] = None
    ) -> Dict:
        """Calculate split amounts based on type"""
        
        if split_type == "equal":
            return self._calculate_equal_split(total_amount, participants)
        
        elif split_type == "custom":
            if not custom_amounts:
                raise ValueError("Custom amounts required for custom split")
            return self._calculate_custom_split(total_amount, participants, custom_amounts)
        
        elif split_type == "item-wise":
            if not items:
                raise ValueError("Items required for item-wise split")
            return self._calculate_itemwise_split(items, participants)
        
        else:
            raise ValueError(f"Unknown split type: {split_type}")
    
    def _calculate_equal_split(self, total: float, participants: List[str]) -> Dict:
        """Calculate equal split among all participants"""
        if not participants:
            raise ValueError("At least one participant required")
        
        per_person = total / len(participants)
        
        # Handle rounding to ensure total is correct
        result = {pid: round(per_person, 2) for pid in participants}
        
        # Adjust for rounding errors
        actual_total = sum(result.values())
        if actual_total != total:
            diff = total - actual_total
            # Add difference to first participant
            first_participant = participants[0]
            result[first_participant] = round(result[first_participant] + diff, 2)
        
        return {"per_person_amount": result}
    
    def _calculate_custom_split(
        self,
        total: float,
        participants: List[str],
        custom_amounts: Dict[str, float]
    ) -> Dict:
        """Calculate custom split based on provided amounts"""
        # Validate all participants have amounts
        for pid in participants:
            if pid not in custom_amounts:
                raise ValueError(f"Amount missing for participant: {pid}")
        
        # Validate total matches
        custom_total = sum(custom_amounts.values())
        if abs(custom_total - total) > 0.01:  # Allow small rounding difference
            raise ValueError(f"Custom amounts total ({custom_total}) doesn't match bill total ({total})")
        
        return {"per_person_amount": {pid: round(amount, 2) for pid, amount in custom_amounts.items()}}
    
    def _calculate_itemwise_split(
        self,
        items: List[Dict],
        participants: List[str]
    ) -> Dict:
        """Calculate split based on item assignments"""
        # For MVP, we'll do a simple assignment
        # In full version, items would have assigned participants
        
        total = sum(item.get("price", 0) * item.get("quantity", 1) for item in items)
        
        # Simple distribution: assign items round-robin
        per_person = {}
        for pid in participants:
            per_person[pid] = 0.0
        
        for i, item in enumerate(items):
            item_total = item.get("price", 0) * item.get("quantity", 1)
            # Assign to participant in round-robin fashion
            participant_idx = i % len(participants)
            participant_id = participants[participant_idx]
            per_person[participant_id] += item_total
        
        # Round amounts
        per_person = {pid: round(amount, 2) for pid, amount in per_person.items()}
        
        return {"per_person_amount": per_person}
    
    def generate_upi_deeplink(
        self,
        amount: float,
        note: str = "",
        upi_id: Optional[str] = None
    ) -> Dict:
        """Generate UPI deeplink and prefilled message"""
        # UPI deeplink format: upi://pay?pa=<UPI_ID>&am=<AMOUNT>&tn=<NOTE>&cu=INR
        
        # For MVP, we'll generate a generic deeplink
        # In production, you'd use actual UPI ID from user profile
        
        upi_id = upi_id or "your-upi@paytm"  # Placeholder
        
        deeplink = f"upi://pay?pa={upi_id}&am={amount:.2f}&tn={note}&cu=INR"
        
        # Prefilled message for manual payment
        message = f"Please pay ₹{amount:.2f} for {note}. UPI ID: {upi_id}"
        
        return {
            "deeplink": deeplink,
            "message": message,
            "amount": amount,
            "upi_id": upi_id
        }


