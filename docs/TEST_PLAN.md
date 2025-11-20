# Split Bill App - Test Plan

Comprehensive test plan for the Split Bill Android application.

## Test Overview

**Application**: Split Bill App  
**Version**: 0.1.0  
**Platform**: Android (API 24+)  
**Test Date**: 2024  
**Tester**: [Your Name]

## Test Environment

- **Device**: [Device Model]
- **OS Version**: Android [Version]
- **App Version**: 0.1.0
- **Backend API**: [API URL]
- **Network**: WiFi / Mobile Data

## Manual Test Checklist

### Pre-Test Setup
- [ ] App installed successfully
- [ ] Permissions granted (Camera, Storage)
- [ ] User account created/logged in
- [ ] Backend API accessible
- [ ] Test data prepared

### Authentication Tests
- [ ] Anonymous sign-in works
- [ ] Email sign-in works
- [ ] Google sign-in works
- [ ] Sign-out works
- [ ] Session persistence after app restart

### Permission Tests
- [ ] Camera permission request appears
- [ ] Storage permission request appears
- [ ] App handles permission denial gracefully
- [ ] Permission can be granted from settings
- [ ] App works with permissions denied (limited functionality)

### Receipt Capture Tests
- [ ] Camera opens successfully
- [ ] Can capture receipt image
- [ ] Can select image from gallery
- [ ] Image preview displays correctly
- [ ] Can retake/select different image
- [ ] Image saves correctly

### OCR Processing Tests
- [ ] OCR processes receipt successfully
- [ ] Total amount extracted correctly
- [ ] Line items extracted correctly
- [ ] Merchant name extracted (if available)
- [ ] Handles poor quality images gracefully
- [ ] Shows processing indicator
- [ ] Error message on OCR failure

### Split Creation Tests
- [ ] Equal split calculates correctly
- [ ] Custom split accepts manual amounts
- [ ] Item-wise split assigns items correctly
- [ ] Can add/remove participants
- [ ] Validation prevents invalid splits
- [ ] Split saves to database

### UPI Integration Tests
- [ ] UPI deeplink generated correctly
- [ ] UPI app opens with prefilled amount
- [ ] UPI message formatted correctly
- [ ] Can copy UPI message
- [ ] Handles missing UPI app gracefully

### Sharing Tests
- [ ] WhatsApp share works
- [ ] Native share sheet works
- [ ] Share message includes all details
- [ ] UPI link included in share
- [ ] Can share to multiple apps

### Group Management Tests
- [ ] Can create new group
- [ ] Can add members to group
- [ ] Can join group via link/code
- [ ] Group list displays correctly
- [ ] Can view group details
- [ ] Can leave group

### History Tests
- [ ] Personal history displays correctly
- [ ] Group history displays correctly
- [ ] Can filter by date range
- [ ] Can view expense details
- [ ] History syncs with backend

### Local Persistence Tests
- [ ] Data persists after app restart
- [ ] Offline mode works (limited)
- [ ] Data syncs when online
- [ ] No data loss on app update

## Detailed Test Cases

### Test Case 1: Receipt Scan - Camera Capture
**Priority**: High  
**Steps**:
1. Open app
2. Tap "Scan Receipt"
3. Grant camera permission
4. Point camera at test receipt
5. Tap capture button
6. Wait for OCR processing

**Expected**: Receipt captured, OCR processes, total and items displayed  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 2: Receipt Scan - Gallery Selection
**Priority**: High  
**Steps**:
1. Open app
2. Tap "Scan Receipt"
3. Tap gallery icon
4. Select receipt image
5. Wait for OCR processing

**Expected**: Image selected, OCR processes, results displayed  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 3: OCR Accuracy - Clear Receipt
**Priority**: High  
**Steps**:
1. Scan clear, well-lit receipt
2. Verify extracted total
3. Verify extracted items

**Expected**: Total within ₹1 of actual, 80%+ items correct  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 4: OCR Accuracy - Poor Quality Receipt
**Priority**: Medium  
**Steps**:
1. Scan blurry/dark receipt
2. Check OCR results
3. Verify error handling

**Expected**: Shows error or allows manual entry  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 5: Equal Split - 2 People
**Priority**: High  
**Steps**:
1. Scan receipt (₹1000)
2. Select "Equal Split"
3. Add 2 participants
4. Create split

**Expected**: Each person owes ₹500  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 6: Equal Split - 3 People
**Priority**: High  
**Steps**:
1. Scan receipt (₹1000)
2. Select "Equal Split"
3. Add 3 participants
4. Create split

**Expected**: Each person owes ₹333.33 (with rounding adjustment)  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 7: Custom Split
**Priority**: High  
**Steps**:
1. Scan receipt (₹1000)
2. Select "Custom Split"
3. Add participants
4. Enter amounts: ₹600, ₹400
5. Create split

**Expected**: Split created with custom amounts  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 8: Custom Split - Invalid Total
**Priority**: Medium  
**Steps**:
1. Scan receipt (₹1000)
2. Select "Custom Split"
3. Enter amounts totaling ₹900
4. Try to create split

**Expected**: Error message, split not created  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 9: Item-wise Split
**Priority**: Medium  
**Steps**:
1. Scan receipt with multiple items
2. Select "Item-wise Split"
3. Assign items to participants
4. Create split

**Expected**: Split created with correct per-person totals  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 10: UPI Deeplink Generation
**Priority**: High  
**Steps**:
1. Create a split
2. Tap "Pay via UPI"
3. Verify UPI app opens

**Expected**: UPI app opens with prefilled amount  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 11: WhatsApp Share
**Priority**: High  
**Steps**:
1. Create a split
2. Tap "Share"
3. Select WhatsApp
4. Choose contact

**Expected**: WhatsApp opens with share message  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 12: Native Share Sheet
**Priority**: Medium  
**Steps**:
1. Create a split
2. Tap "Share"
3. Select other app (SMS/Email)

**Expected**: Share sheet opens, can share to selected app  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 13: Create Group
**Priority**: High  
**Steps**:
1. Go to "My Groups"
2. Tap "+" button
3. Enter group name
4. Add members
5. Create group

**Expected**: Group created, appears in list  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 14: Join Group
**Priority**: High  
**Steps**:
1. Receive group invite
2. Tap join link/code
3. Confirm join

**Expected**: Successfully joined group  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 15: View Group History
**Priority**: Medium  
**Steps**:
1. Go to "My Groups"
2. Select a group
3. View group expenses

**Expected**: Group expenses displayed correctly  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 16: View Personal History
**Priority**: High  
**Steps**:
1. Go to "History"
2. View expense list
3. Tap on expense

**Expected**: All expenses displayed, details viewable  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 17: Anonymous Sign-in
**Priority**: Medium  
**Steps**:
1. Open app
2. Select "Continue as Guest"
3. Use app features

**Expected**: Can use app without account  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 18: Permission Denial - Camera
**Priority**: Medium  
**Steps**:
1. Deny camera permission
2. Try to scan receipt
3. Check error handling

**Expected**: Shows permission request, graceful error message  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 19: Offline Mode
**Priority**: Low  
**Steps**:
1. Turn off internet
2. Try to use app
3. Check functionality

**Expected**: Limited functionality, data syncs when online  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

### Test Case 20: Data Persistence
**Priority**: High  
**Steps**:
1. Create splits and groups
2. Close app
3. Reopen app
4. Verify data still present

**Expected**: All data persists after app restart  
**Actual**: [ ] Pass [ ] Fail  
**Notes**: 

---

## Test Results Summary

**Total Test Cases**: 20  
**Passed**: ___  
**Failed**: ___  
**Blocked**: ___  
**Pass Rate**: ___%

## Critical Issues Found

1. [Issue description]
2. [Issue description]
3. [Issue description]

## Recommendations

1. [Recommendation]
2. [Recommendation]
3. [Recommendation]

## Sign-off

**Tester**: _________________  
**Date**: _________________  
**Status**: [ ] Ready for Release [ ] Needs Fixes


