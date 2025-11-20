\GH'\gh\gh'\gh'# Split Bill App

A modern Android application for splitting bills and expenses among friends, with OCR receipt scanning, UPI payment integration, and group management.

## 🚀 Features

### Core Features (MVP)
- 📸 **Receipt Capture**: Camera and gallery integration for receipt scanning
- 🔍 **OCR Processing**: Automatic extraction of totals and line items using Google Vision API
- 💰 **Smart Splitting**: Equal, custom, or item-wise bill splitting
- 📱 **UPI Integration**: Generate UPI deeplinks and prefilled payment messages
- 📤 **Easy Sharing**: Share splits via WhatsApp and native share sheet
- 👥 **Group Management**: Create and join groups, track shared expenses
- 📊 **History**: View personal and group expense history
- 🔐 **Authentication**: Firebase Auth with anonymous, email, and Google sign-in

### Nice-to-Have Features
- WhatsApp share integration with dynamic links
- In-app referrals with invite codes
- Multi-language support (Hindi)
- Firebase Analytics

## 📁 Project Structure

```
split_bill_app/
├── android/              # Android application (Kotlin)
├── backend/              # FastAPI backend service
├── docs/                  # Documentation
├── ci/                   # CI/CD configuration
└── marketing/            # Marketing assets
```

## 🛠️ Tech Stack

### Android App
- **Language**: Kotlin
- **Architecture**: MVVM with Clean Architecture
- **UI**: Jetpack Compose
- **Local Storage**: Room Database (SQLite)
- **Networking**: Retrofit + OkHttp
- **Image Processing**: CameraX, Coil
- **OCR**: Google ML Kit / Google Vision API
- **Authentication**: Firebase Auth
- **Dependency Injection**: Hilt

### Backend
- **Framework**: FastAPI (Python)
- **Database**: MongoDB Atlas / Firestore
- **Hosting**: Render / Heroku
- **OCR**: Google Vision API

### CI/CD
- **Pipeline**: Jenkins
- **Build**: Gradle
- **Testing**: JUnit, Espresso

## 🚦 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17+
- Python 3.9+
- MongoDB Atlas account (or Firebase)
- Google Cloud Platform account (for Vision API)
- Jenkins server (for CI/CD)

### Quick Start

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/split_bill_app.git
   cd split_bill_app
   ```

2. **Set up Backend**
   ```bash
   cd backend
   python -m venv venv
   source venv/bin/activate  # On Windows: venv\Scripts\activate
   pip install -r requirements.txt
   cp .env.example .env
   # Edit .env with your credentials
   uvicorn main:app --reload
   ```

3. **Set up Android App**
   ```bash
   cd android
   # Open in Android Studio
   # Sync Gradle
   # Add your google-services.json to app/
   # Run the app
   ```

See [DEV_SETUP.md](docs/DEV_SETUP.md) for detailed setup instructions.

## 📚 Documentation

- [Developer Setup Guide](docs/DEV_SETUP.md)
- [User Guide](docs/USER_GUIDE.md)
- [API Documentation](backend/README.md)
- [Test Plan](docs/TEST_PLAN.md)

## 🧪 Testing

Run tests:
```bash
# Android tests
cd android
./gradlew test
./gradlew connectedAndroidTest

# Backend tests
cd backend
pytest
```

## 📦 Building

### Android App Bundle (AAB)
```bash
cd android
./gradlew bundleRelease
# Output: app/build/outputs/bundle/release/app-release.aab
```

### Backend Deployment
See [backend/README.md](backend/README.md) for deployment instructions.

## 🤝 Contributing

1. Create a feature branch from `main`
2. Make your changes
3. Write/update tests
4. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🔗 Links

- [Play Store Listing](#) (Coming soon)
- [Privacy Policy](https://yourdomain.com/privacy)
- [Backend API Docs](https://your-api.herokuapp.com/docs)

## 👥 Team

Built with ❤️ for Day 15 Deliverables

---

**Status**: 🚧 In Development
**Version**: 0.1.0
**Last Updated**: 2024


