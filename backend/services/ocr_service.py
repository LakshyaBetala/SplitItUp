"""
OCR Service for receipt processing
Uses Google Vision API for text extraction
"""

import os
import base64
import json
from typing import Dict, List, Optional
import logging
from google.cloud import vision
import re

logger = logging.getLogger(__name__)


class OCRService:
    """Service for processing receipts with OCR"""
    
    def __init__(self):
        # Initialize Google Vision API client
        self.vision_client = None
        try:
            # Check for credentials file
            credentials_path = os.getenv("GOOGLE_APPLICATION_CREDENTIALS")
            if credentials_path and os.path.exists(credentials_path):
                self.vision_client = vision.ImageAnnotatorClient()
            else:
                logger.warning("Google Vision API credentials not found. OCR will use fallback.")
        except Exception as e:
            logger.warning(f"Failed to initialize Vision API: {e}")
    
    async def process_receipt(self, image_content: bytes) -> Dict:
        """Process receipt image and extract total and items"""
        try:
            if self.vision_client:
                return await self._process_with_vision_api(image_content)
            else:
                return await self._process_with_fallback(image_content)
        except Exception as e:
            logger.error(f"OCR processing failed: {e}")
            raise Exception(f"Failed to process receipt: {str(e)}")
    
    async def _process_with_vision_api(self, image_content: bytes) -> Dict:
        """Process using Google Vision API"""
        image = vision.Image(content=image_content)
        
        # Perform text detection
        response = self.vision_client.text_detection(image=image)
        texts = response.text_annotations
        
        if not texts:
            raise Exception("No text found in image")
        
        # Get full text
        full_text = texts[0].description
        
        # Extract total amount
        total_amount = self._extract_total(full_text)
        
        # Extract items
        items = self._extract_items(full_text)
        
        # Extract merchant name (usually first line)
        merchant_name = self._extract_merchant_name(full_text)
        
        return {
            "total_amount": total_amount,
            "items": items,
            "merchant_name": merchant_name,
            "raw_text": full_text
        }
    
    async def _process_with_fallback(self, image_content: bytes) -> Dict:
        """Fallback OCR processing (for development/testing)"""
        # This is a placeholder for when Vision API is not available
        # In production, you should always use Vision API or Tesseract
        logger.warning("Using fallback OCR - returning mock data")
        
        return {
            "total_amount": 0.0,
            "items": [],
            "merchant_name": "Unknown Merchant",
            "raw_text": "Fallback mode - OCR not configured"
        }
    
    def _extract_total(self, text: str) -> float:
        """Extract total amount from receipt text"""
        # Common patterns for total
        patterns = [
            r'total[:\s]+[\$₹]?([\d,]+\.?\d*)',
            r'amount[:\s]+[\$₹]?([\d,]+\.?\d*)',
            r'grand\s+total[:\s]+[\$₹]?([\d,]+\.?\d*)',
            r'[\$₹]([\d,]+\.?\d*)\s*(?:total|final)',
        ]
        
        text_lower = text.lower()
        
        for pattern in patterns:
            match = re.search(pattern, text_lower, re.IGNORECASE)
            if match:
                amount_str = match.group(1).replace(',', '')
                try:
                    return float(amount_str)
                except ValueError:
                    continue
        
        # Fallback: find largest number that looks like a price
        numbers = re.findall(r'[\$₹]?([\d,]+\.?\d{2})', text)
        if numbers:
            try:
                amounts = [float(n.replace(',', '')) for n in numbers]
                return max(amounts)  # Assume largest is total
            except ValueError:
                pass
        
        return 0.0
    
    def _extract_items(self, text: str) -> List[Dict]:
        """Extract line items from receipt"""
        items = []
        lines = text.split('\n')
        
        # Look for lines with item names and prices
        price_pattern = r'[\$₹]?([\d,]+\.?\d{2})'
        
        for line in lines:
            line = line.strip()
            if not line or len(line) < 3:
                continue
            
            # Skip header/footer lines
            if any(skip in line.lower() for skip in ['total', 'subtotal', 'tax', 'date', 'merchant']):
                continue
            
            # Check if line contains a price
            price_match = re.search(price_pattern, line)
            if price_match:
                price = float(price_match.group(1).replace(',', ''))
                item_name = re.sub(price_pattern, '', line).strip()
                
                if item_name and price > 0:
                    items.append({
                        "name": item_name,
                        "price": price,
                        "quantity": 1
                    })
        
        return items[:20]  # Limit to 20 items
    
    def _extract_merchant_name(self, text: str) -> Optional[str]:
        """Extract merchant name (usually first non-empty line)"""
        lines = text.split('\n')
        for line in lines[:5]:  # Check first 5 lines
            line = line.strip()
            if line and len(line) > 2:
                # Skip lines that look like addresses or dates
                if not re.search(r'\d{4}', line):  # No year
                    return line
        return None


