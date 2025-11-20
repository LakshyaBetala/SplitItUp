# Play Store Deployment Guide

Complete guide for deploying Split Bill App to Google Play Store.

## Prerequisites

1. **Google Play Console Account**
   - Visit: https://play.google.com/console
   - Create account ($25 one-time fee)
   - Complete account setup

2. **App Requirements**
   - ✅ Signed release AAB built
   - ✅ App tested thoroughly
   - ✅ Privacy policy URL ready
   - ✅ Screenshots prepared
   - ✅ App icon ready

## Step 1: Build Release AAB

### In Android Studio

1. **Select Release Build Variant**:
   - Bottom toolbar > **Build Variants**
   - Change `app` variant to **release**

2. **Build Signed Bundle**:
   - **Build > Generate Signed Bundle / APK**
   - Select **Android App Bundle**
   - Click **Next**
   - Select your keystore file
   - Enter passwords
   - Click **Next**
   - Select **release** build variant
   - Click **Create**

3. **Locate AAB**:
   - File will be at: `android/app/release/app-release.aab`

### Via Command Line

```bash
cd android
./gradlew bundleRelease
# Output: app/build/outputs/bundle/release/app-release.aab
```

## Step 2: Create App in Play Console

1. **Go to Play Console**: https://play.google.com/console
2. **Click "Create app"**
3. **Fill App Details**:
   - App name: **Split Bill**
   - Default language: **English (United States)**
   - App or game: **App**
   - Free or paid: **Free**
   - Click **Create**

## Step 3: Complete Store Listing

### Basic Information

1. **App name**: Split Bill - Easy Bill Splitting
2. **Short description** (80 chars):
   ```
   Split bills instantly with friends. Scan receipts, split fairly, pay via UPI.
   ```
3. **Full description**: Copy from `marketing/PLAY_STORE_LISTING.md`
4. **App icon**: Upload 512x512 PNG
5. **Feature graphic**: Upload 1024x500 PNG
6. **Screenshots**:
   - Phone: At least 2, up to 8 (1080x1920 or higher)
   - Tablet (optional): 1200x1920 or higher

### Categorization

- **App category**: Finance
- **Tags**: Bill splitting, expense tracker, UPI payment
- **Content rating**: Complete questionnaire (Everyone)

### Privacy Policy

1. **Privacy Policy URL**: 
   - Host `privacy-policy.html` on your website
   - Or use GitHub Pages, Firebase Hosting, etc.
   - Enter URL in Play Console

2. **Data Safety**:
   - Fill out Data Safety form
   - Use content from `marketing/DATA_SAFETY_FORM.md`
   - Answer all questions accurately

## Step 4: Upload AAB

1. **Go to**: Production (or Internal testing)
2. **Click**: "Create new release"
3. **Upload AAB**:
   - Drag and drop `app-release.aab`
   - Or click "Upload" button
4. **Release name**: `0.1.0 (1)` - First release
5. **Release notes**:
   ```
   🎉 Initial Release
   - Scan receipts with OCR
   - Split bills equally or custom
   - UPI payment integration
   - Group management
   - Expense history
   ```

## Step 5: Complete Content Rating

1. **Go to**: Content rating
2. **Answer questionnaire**:
   - Does your app contain user-generated content? **No**
   - Does your app contain ads? **No**
   - Does your app allow users to make payments? **Yes** (UPI)
   - Complete all questions
3. **Submit for rating**
4. Wait for rating (usually instant)

## Step 6: Complete App Access

1. **Go to**: App access
2. **Select**: "All functionality is available without restrictions"
3. **Save**

## Step 7: Set Up Pricing & Distribution

1. **Go to**: Pricing & distribution
2. **Select**: Free
3. **Countries**: Select all or specific countries
4. **Content guidelines**: Check all boxes
5. **US export laws**: Check box
6. **Save**

## Step 8: Review and Submit

1. **Go to**: Dashboard
2. **Check all sections**:
   - ✅ Store listing (complete)
   - ✅ Content rating (complete)
   - ✅ App access (complete)
   - ✅ Pricing & distribution (complete)
   - ✅ Production release (AAB uploaded)

3. **Click**: "Start rollout to Production"
4. **Review**: Check all details
5. **Confirm**: Submit for review

## Step 9: Review Process

- **Timeline**: Usually 1-3 days
- **Status**: Check in Play Console
- **Notifications**: You'll receive email updates

### Common Rejection Reasons

1. **Privacy Policy Issues**:
   - Missing or broken link
   - Doesn't match app functionality
   - **Fix**: Update privacy policy

2. **Permissions**:
   - Over-requesting permissions
   - Not explaining usage
   - **Fix**: Add permission explanations

3. **Content Rating**:
   - Incorrect rating
   - **Fix**: Re-submit questionnaire

4. **App Crashes**:
   - Test on multiple devices
   - **Fix**: Debug and resubmit

## Step 10: After Approval

1. **App goes live**: Usually within hours
2. **Monitor**:
   - User reviews
   - Crash reports
   - Analytics
3. **Update**:
   - Fix bugs
   - Add features
   - Upload new AAB

## Internal Testing (Recommended First)

Before production, test with internal testers:

1. **Create Internal Testing Track**:
   - Go to Testing > Internal testing
   - Create release
   - Upload AAB
   - Add testers (email addresses)

2. **Share Test Link**:
   - Copy opt-in URL
   - Share with testers
   - They join testing program

3. **Collect Feedback**:
   - Fix issues
   - Iterate
   - Then submit to production

## Release Checklist

Before submitting:

- [ ] AAB built and signed
- [ ] App tested on multiple devices
- [ ] All features working
- [ ] No crashes
- [ ] Privacy policy hosted
- [ ] Screenshots ready (at least 2)
- [ ] Feature graphic ready
- [ ] App icon ready
- [ ] Store listing complete
- [ ] Data Safety form filled
- [ ] Content rating complete
- [ ] Pricing set
- [ ] Countries selected

## Version Management

### Version Code
- Increment for each release
- Current: `1` (versionCode in build.gradle)

### Version Name
- User-visible version
- Current: `0.1.0` (versionName in build.gradle)

### Update Process

1. **Increment versions** in `build.gradle.kts`:
   ```kotlin
   versionCode = 2
   versionName = "0.1.1"
   ```

2. **Build new AAB**
3. **Upload to Play Console**
4. **Add release notes**
5. **Submit for review**

## Monitoring After Launch

### Key Metrics

1. **Installs**: Track in Play Console
2. **Ratings**: Monitor average rating
3. **Reviews**: Respond to user feedback
4. **Crashes**: Check Android Vitals
5. **ANR**: Application Not Responding issues

### Tools

- **Play Console**: Analytics, reviews, crashes
- **Firebase Analytics**: User behavior
- **Crashlytics**: Crash reports

## Troubleshooting

### AAB Upload Fails
- Check file size (max 150MB)
- Verify signing
- Check internet connection

### Review Rejected
- Read rejection reason
- Fix issues
- Resubmit

### App Not Showing
- Wait 24-48 hours for indexing
- Check if available in selected countries
- Verify app is published (not draft)

## Resources

- [Play Console Help](https://support.google.com/googleplay/android-developer)
- [App Bundle Guide](https://developer.android.com/guide/app-bundle)
- [Play Policy](https://play.google.com/about/developer-content-policy/)

---

**Good luck with your launch!** 🚀

