# Developer Setup Guide

Complete guide for setting up the Split Bill App development environment.

## Prerequisites

### Required Software
- **Android Studio**: Hedgehog (2023.1.1) or later
- **JDK**: 17 or later
- **Python**: 3.9 or later
- **Git**: Latest version
- **Node.js**: 18+ (for Firebase CLI, optional)

### Required Accounts
- **Google Cloud Platform**: For Vision API
- **MongoDB Atlas**: For database (or Firebase)
- **Firebase**: For authentication and analytics
- **Google Play Console**: For app publishing

## Backend Setup

### 1. Clone Repository
```bash
git clone https://github.com/yourusername/split_bill_app.git
cd split_bill_app
```

### 2. Set Up Python Environment
```bash
cd backend
python -m venv venv

# On Windows
venv\Scripts\activate

# On macOS/Linux
source venv/bin/activate

pip install -r requirements.txt
```

### 3. Configure Environment Variables
```bash
cp .env.example .env
```

Edit `.env` with your credentials:
```env
MONGODB_URL=mongodb+srv://username:password@cluster.mongodb.net/?retryWrites=true&w=majority
DATABASE_NAME=split_bill_app
GOOGLE_APPLICATION_CREDENTIALS=path/to/service-account-key.json
```

### 4. Set Up MongoDB Atlas
1. Create account at https://www.mongodb.com/cloud/atlas
2. Create a new cluster (free tier is fine)
3. Create database user
4. Whitelist your IP address
5. Get connection string and add to `.env`

### 5. Set Up Google Vision API
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing
3. Enable "Cloud Vision API"
4. Create a service account
5. Download JSON key file
6. Set path in `.env` as `GOOGLE_APPLICATION_CREDENTIALS`

### 6. Run Backend Server
```bash
uvicorn main:app --reload
```

Server will run at `http://localhost:8000`
- API docs: http://localhost:8000/docs
- ReDoc: http://localhost:8000/redoc

### 7. Seed Database (Optional)
```bash
python seed_data.py
```

## Android App Setup

### 1. Open Project in Android Studio
1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to `split_bill_app/android`
4. Click "OK"

### 2. Configure Firebase
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project
3. Add Android app with package name: `com.splitbill.app`
4. Download `google-services.json`
5. Place it in `android/app/` directory

### 3. Configure Signing
1. Generate keystore:
```bash
keytool -genkey -v -keystore split-bill-release.keystore -alias split-bill -keyalg RSA -keysize 2048 -validity 10000
```

2. Create `android/keystore.properties`:
```properties
storePassword=your_store_password
keyPassword=your_key_password
keyAlias=split-bill
storeFile=../split-bill-release.keystore
```

3. Update `android/app/build.gradle.kts` to use signing config (see Android docs)

### 4. Update API Base URL
Edit `android/app/src/main/java/com/splitbill/app/data/remote/RetrofitModule.kt`:
```kotlin
private const val BASE_URL = "https://your-api.herokuapp.com"
```

### 5. Sync and Build
1. Click "Sync Project with Gradle Files"
2. Wait for dependencies to download
3. Build project: `Build > Make Project`

### 6. Run on Device/Emulator
1. Connect Android device or start emulator
2. Click "Run" button or press `Shift+F10`
3. Select device and click "OK"

## CI/CD Setup (Jenkins)

### 1. Install Jenkins
```bash
# Using Docker
docker run -p 8080:8080 -p 50000:50000 jenkins/jenkins:lts
```

### 2. Install Required Plugins
- Android Emulator Plugin
- Gradle Plugin
- Pipeline Plugin

### 3. Configure Credentials
In Jenkins, add credentials:
- `keystore-file`: Upload your keystore file
- `keystore-password`: Your keystore password
- `key-alias`: Your key alias
- `key-password`: Your key password
- `play-service-account`: Google Play service account JSON

### 4. Create Pipeline Job
1. New Item > Pipeline
2. Pipeline definition: "Pipeline script from SCM"
3. SCM: Git
4. Repository URL: Your GitHub repo
5. Script Path: `ci/Jenkinsfile`

### 5. Run Pipeline
Click "Build Now" to trigger the pipeline.

## Testing

### Backend Tests
```bash
cd backend
pytest
```

### Android Unit Tests
```bash
cd android
./gradlew test
```

### Android Instrumented Tests
```bash
cd android
./gradlew connectedAndroidTest
```

## Troubleshooting

### Backend Issues
- **MongoDB connection failed**: Check IP whitelist and credentials
- **Vision API error**: Verify service account key and API enablement
- **Port already in use**: Change port in `uvicorn` command

### Android Issues
- **Gradle sync failed**: Check internet connection, invalidate caches
- **Build failed**: Check JDK version (must be 17+)
- **Firebase not working**: Verify `google-services.json` is in correct location
- **Permission denied**: Check AndroidManifest.xml permissions

### CI/CD Issues
- **Jenkins build fails**: Check Android SDK path in Jenkinsfile
- **Signing fails**: Verify keystore credentials
- **Upload fails**: Check Play Console API credentials

## Development Workflow

1. Create feature branch: `git checkout -b feature/your-feature`
2. Make changes
3. Write/update tests
4. Run tests locally
5. Commit: `git commit -m "Add feature"`
6. Push: `git push origin feature/your-feature`
7. Create Pull Request
8. After review, merge to `main`
9. Jenkins automatically builds and uploads to Play Console

## Useful Commands

### Backend
```bash
# Run server
uvicorn main:app --reload

# Run tests
pytest

# Format code
black .

# Lint
flake8 .
```

### Android
```bash
# Build debug APK
./gradlew assembleDebug

# Build release AAB
./gradlew bundleRelease

# Run tests
./gradlew test

# Lint
./gradlew lint

# Clean build
./gradlew clean
```

## Next Steps

- Read [USER_GUIDE.md](USER_GUIDE.md) for app usage
- Check [TEST_PLAN.md](TEST_PLAN.md) for testing procedures
- Review API documentation at `/docs` endpoint

## Support

For issues or questions:
- Create an issue on GitHub
- Check existing issues
- Review documentation


