# Day 15 Deliverables Checklist

Use this checklist to track your progress toward Day 15 completion.

## ✅ Core App & Infrastructure

### Android App Bundle
- [ ] Build signed release AAB
- [ ] Upload to Play Console (production/internal track)
- [ ] Verify AAB is accepted

### Source Code Repo
- [x] GitHub repository created
- [x] README.md with project info
- [x] Branch protection configured
- [ ] Initial issues created (see .github/ISSUES.md)
- [ ] Code pushed to GitHub

### Backend API
- [x] FastAPI structure created
- [x] `/auth` endpoint implemented
- [x] `/upload-receipt` endpoint implemented
- [x] `/create-split` endpoint implemented
- [x] `/group` endpoints implemented
- [x] `/history` endpoint implemented
- [ ] Backend deployed to Render/Heroku
- [ ] API tested and working
- [ ] CORS configured properly

### Database
- [x] MongoDB schema defined
- [x] Models created (User, Expense, Group, Receipt)
- [x] Seed data script created
- [ ] MongoDB Atlas cluster created
- [ ] Database seeded with test data
- [ ] Connection tested

### Jenkins CI Pipeline
- [x] Jenkinsfile created
- [ ] Jenkins server set up
- [ ] Credentials configured in Jenkins
- [ ] Pipeline runs successfully
- [ ] Tests execute in pipeline
- [ ] AAB builds automatically
- [ ] Uploads to Play Console (or stores artifact)

### Play Store Listing
- [x] Title and descriptions prepared
- [x] Screenshot specifications ready
- [ ] 3 screenshots created and uploaded
- [ ] Feature graphic created (1024x500)
- [ ] App icon created (512x512)
- [ ] Privacy policy URL added
- [ ] Data Safety form filled
- [ ] Listing submitted for review

## ✅ Must-Have Features (MVP)

### Receipt Capture
- [x] Camera integration structure
- [x] Gallery integration structure
- [x] Permissions handling in manifest
- [ ] CameraX implementation complete
- [ ] Gallery picker working
- [ ] Permission requests working
- [ ] Graceful permission denial UX

### OCR Processing
- [x] Backend OCR service created
- [x] Google Vision API integration
- [ ] Android OCR implementation (ML Kit or API)
- [ ] Total amount extraction working
- [ ] Line items extraction working
- [ ] Error handling implemented

### Split Creation
- [x] Equal split logic implemented
- [x] Custom split logic implemented
- [x] Item-wise split logic implemented
- [ ] Split UI screens implemented
- [ ] Split calculation working
- [ ] Validation working

### UPI Integration
- [x] UPI deeplink generation service
- [x] UPI message formatting
- [ ] UPI deeplink handling in Android
- [ ] UPI app opens correctly
- [ ] Fallback for missing UPI app

### Sharing
- [x] Share structure prepared
- [ ] WhatsApp share implemented
- [ ] Native share sheet implemented
- [ ] Share message formatting
- [ ] UPI link included in share

### Group Management
- [x] Backend API endpoints
- [x] Local database structure
- [ ] Create group UI
- [ ] Join group UI
- [ ] Group list UI
- [ ] Group details UI

### History
- [x] Backend endpoints
- [x] Local database structure
- [ ] History list UI
- [ ] Filtering working
- [ ] Group history working

### Local Persistence
- [x] Room database configured
- [x] Entities defined
- [x] DAOs created
- [ ] Data persists correctly
- [ ] Offline mode works

### Authentication
- [x] Firebase Auth structure
- [ ] Anonymous sign-in working
- [ ] Email sign-in working
- [ ] Google sign-in working
- [ ] Session persistence

## ✅ Testing

### Test Plan
- [x] Test plan document created
- [x] 20 test cases defined
- [x] Manual checklist created
- [ ] All test cases executed
- [ ] Test evidence documented
- [ ] Bugs found and fixed

## ✅ Documentation

### User Documentation
- [x] USER_GUIDE.md created
- [ ] User guide reviewed and updated

### Developer Documentation
- [x] DEV_SETUP.md created
- [x] README.md created
- [x] Backend README.md created
- [ ] Code comments added

## ✅ Marketing Package

### Assets
- [x] Launch plan created
- [x] Play Store listing content
- [x] Data Safety form content
- [x] Meme templates (10 ideas)
- [ ] 3 screenshots created
- [ ] Feature graphic created
- [ ] Meme images created (10)

## ✅ Privacy & Legal

### Privacy Policy
- [x] Privacy policy HTML created
- [ ] Privacy policy hosted online
- [ ] URL added to Play Store

## 📊 Progress Summary

**Overall**: ___% Complete

**By Category**:
- Core Infrastructure: ___%
- MVP Features: ___%
- Testing: ___%
- Documentation: ___%
- Marketing: ___%

## 🎯 Day 15 Status

- [ ] All deliverables complete
- [ ] App ready for Play Store submission
- [ ] All tests passing
- [ ] Documentation complete
- [ ] Marketing assets ready

---

**Last Updated**: [Date]  
**Next Review**: [Date]


