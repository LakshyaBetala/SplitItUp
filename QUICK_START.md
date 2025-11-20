# Quick Start Guide

Get up and running with the Split Bill App in 15 minutes.

## 🚀 Fast Setup

### 1. Backend (5 minutes)

```bash
cd backend
python -m venv venv
source venv/bin/activate  # Windows: venv\Scripts\activate
pip install -r requirements.txt
cp .env.example .env
# Edit .env with your MongoDB and Google Vision API credentials
uvicorn main:app --reload
```

**Backend running at**: http://localhost:8000  
**API Docs**: http://localhost:8000/docs

### 2. Android App (10 minutes)

1. Open `android/` folder in Android Studio
2. Add `google-services.json` to `android/app/` (from Firebase Console)
3. Update API URL in `RetrofitModule.kt`:
   ```kotlin
   private const val BASE_URL = "http://10.0.2.2:8000"  // For emulator
   // Or your deployed URL: "https://your-api.herokuapp.com"
   ```
4. Sync Gradle
5. Run on device/emulator

## 📋 Prerequisites Checklist

### Backend
- [ ] Python 3.9+ installed
- [ ] MongoDB Atlas account created
- [ ] Google Cloud Vision API enabled
- [ ] Service account key downloaded

### Android
- [ ] Android Studio installed
- [ ] JDK 17+ installed
- [ ] Android device/emulator ready
- [ ] Firebase project created
- [ ] `google-services.json` downloaded

## 🔧 Configuration

### Backend `.env` File
```env
MONGODB_URL=mongodb+srv://user:pass@cluster.mongodb.net/
DATABASE_NAME=split_bill_app
GOOGLE_APPLICATION_CREDENTIALS=./service-account-key.json
```

### Android API URL
Edit: `android/app/src/main/java/com/splitbill/app/data/remote/RetrofitModule.kt`

For local testing (emulator):
```kotlin
private const val BASE_URL = "http://10.0.2.2:8000"
```

For production:
```kotlin
private const val BASE_URL = "https://your-api.herokuapp.com"
```

## ✅ Verify Setup

### Backend
1. Visit http://localhost:8000/docs
2. Try `/auth` endpoint (POST)
3. Check MongoDB connection

### Android
1. Build project: `./gradlew assembleDebug`
2. Install on device: `./gradlew installDebug`
3. Open app and check if it connects to backend

## 🐛 Common Issues

**Backend won't start**
- Check MongoDB connection string
- Verify Python version (3.9+)
- Check if port 8000 is available

**Android build fails**
- Sync Gradle: File > Sync Project with Gradle Files
- Invalidate caches: File > Invalidate Caches
- Check JDK version (must be 17+)

**Can't connect to backend**
- For emulator: Use `10.0.2.2:8000`
- For physical device: Use your computer's IP address
- Check firewall settings
- Verify backend is running

## 📚 Next Steps

1. Read [DEV_SETUP.md](docs/DEV_SETUP.md) for detailed setup
2. Review [USER_GUIDE.md](docs/USER_GUIDE.md) for app features
3. Check [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) for project status
4. Implement remaining UI screens (see TODO list)

## 🆘 Need Help?

- Check [DEV_SETUP.md](docs/DEV_SETUP.md) troubleshooting section
- Review error messages carefully
- Check backend logs: `uvicorn main:app --reload --log-level debug`
- Check Android logs: `adb logcat`

---

**Ready to code!** 🎉


