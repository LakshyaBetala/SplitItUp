# Android Studio Beta Setup Guide

Complete guide for setting up the SplitItUp app in Android Studio Beta.

## Prerequisites

1. **Download Android Studio Beta**
   - Visit: https://developer.android.com/studio/preview
   - Download the latest Beta version
   - Install following the wizard

2. **System Requirements**
   - Windows 10/11 (64-bit)
   - 8 GB RAM minimum (16 GB recommended)
   - 8 GB free disk space
   - JDK 17 or later

## Step-by-Step Setup

### 1. Open Project in Android Studio Beta

1. Launch Android Studio Beta
2. Click **"Open"** or **"File > Open"**
3. Navigate to: `C:\Users\laksh\split_bill_app\android`
4. Click **"OK"**
5. Wait for Gradle sync to complete (first time may take 5-10 minutes)

### 2. Install Required SDK Components

1. Go to **Tools > SDK Manager**
2. In **SDK Platforms** tab:
   - Check **Android 14.0 (API 34)** - Target SDK
   - Check **Android 7.0 (API 24)** - Minimum SDK
   - Click **Apply** and wait for installation

3. In **SDK Tools** tab, ensure these are checked:
   - ✅ Android SDK Build-Tools
   - ✅ Android SDK Command-line Tools
   - ✅ Android SDK Platform-Tools
   - ✅ Android Emulator
   - ✅ Google Play services
   - ✅ Intel x86 Emulator Accelerator (HAXM installer) - if on Intel CPU

### 3. Configure JDK

1. Go to **File > Project Structure** (or press `Ctrl+Alt+Shift+S`)
2. Under **SDK Location**, set:
   - **JDK location**: Should point to JDK 17
   - If not set, click **Download JDK** and select version 17
3. Click **OK**

### 4. Set Up Firebase

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or select existing
3. Click **Add App > Android**
4. Enter package name: `com.splitbill.app`
5. Download `google-services.json`
6. In Android Studio:
   - Copy `google-services.json` to `android/app/` folder
   - Right-click the file > **Sync Project with Gradle Files**

### 5. Configure Signing (For Release Builds)

1. Create keystore (in terminal):
   ```bash
   cd android
   keytool -genkey -v -keystore split-bill-release.keystore -alias split-bill -keyalg RSA -keysize 2048 -validity 10000
   ```
   - Enter password (remember it!)
   - Fill in details
   - Move keystore to `android/app/` folder

2. Create `android/keystore.properties`:
   ```properties
   storePassword=your_store_password
   keyPassword=your_key_password
   keyAlias=split-bill
   storeFile=app/split-bill-release.keystore
   ```

3. Update `android/app/build.gradle.kts` to use signing config (see below)

### 6. Update API Base URL

1. Open: `android/app/src/main/java/com/splitbill/app/data/remote/RetrofitModule.kt`
2. Change `BASE_URL`:
   ```kotlin
   // For local testing (emulator)
   private const val BASE_URL = "http://10.0.2.2:8000"
   
   // For production
   // private const val BASE_URL = "https://your-api.herokuapp.com"
   ```

### 7. Sync and Build

1. Click **File > Sync Project with Gradle Files**
2. Wait for sync to complete
3. Click **Build > Make Project** (or press `Ctrl+F9`)
4. Fix any errors that appear

### 8. Set Up Emulator or Connect Device

#### Option A: Android Emulator
1. Go to **Tools > Device Manager**
2. Click **Create Device**
3. Select a device (e.g., Pixel 5)
4. Download a system image (API 34 recommended)
5. Click **Finish**
6. Click **Play** button to start emulator

#### Option B: Physical Device
1. Enable **Developer Options** on your phone:
   - Go to Settings > About Phone
   - Tap **Build Number** 7 times
2. Enable **USB Debugging**:
   - Settings > Developer Options > USB Debugging
3. Connect phone via USB
4. Allow USB debugging when prompted
5. Device should appear in Android Studio

### 9. Run the App

1. Select your device/emulator from dropdown
2. Click **Run** button (green play icon) or press `Shift+F10`
3. Wait for app to install and launch
4. Grant permissions when prompted

## Troubleshooting

### Gradle Sync Failed
- **Solution**: 
  - File > Invalidate Caches > Invalidate and Restart
  - Check internet connection
  - Try: **File > Sync Project with Gradle Files** again

### Build Errors
- **"SDK not found"**: Install SDK in SDK Manager
- **"JDK not found"**: Set JDK in Project Structure
- **"google-services.json not found"**: Add file to `android/app/`

### Emulator Won't Start
- Enable virtualization in BIOS
- Install HAXM (Intel) or use ARM system images
- Try cold boot: **Tools > Device Manager > Cold Boot Now**

### App Crashes on Launch
- Check Logcat for errors: **View > Tool Windows > Logcat**
- Verify `google-services.json` is correct
- Check if backend is running (if using localhost)

### Permission Denied
- Check `AndroidManifest.xml` has required permissions
- Grant permissions manually in device settings

## Signing Config for Release

Add this to `android/app/build.gradle.kts`:

```kotlin
android {
    // ... existing code ...
    
    signingConfigs {
        create("release") {
            val keystorePropertiesFile = rootProject.file("keystore.properties")
            val keystoreProperties = java.util.Properties()
            if (keystorePropertiesFile.exists()) {
                keystoreProperties.load(java.io.FileInputStream(keystorePropertiesFile))
                storeFile = file(keystoreProperties["storeFile"] as String)
                storePassword = keystoreProperties["storePassword"] as String
                keyAlias = keystoreProperties["keyAlias"] as String
                keyPassword = keystoreProperties["keyPassword"] as String
            }
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            // ... existing code ...
        }
    }
}
```

## Next Steps

1. ✅ Project opens successfully
2. ✅ App builds without errors
3. ✅ App runs on device/emulator
4. ✅ All permissions granted
5. ✅ Backend API connected

## Useful Android Studio Shortcuts

- `Ctrl+F9` - Build project
- `Shift+F10` - Run app
- `Shift+F9` - Debug app
- `Ctrl+Alt+L` - Reformat code
- `Ctrl+Shift+F` - Search in project
- `Alt+Enter` - Quick fix
- `Ctrl+B` - Go to declaration

## Getting Help

- Check Logcat for runtime errors
- Review build output for compile errors
- Check [Android Studio Beta Release Notes](https://developer.android.com/studio/preview)
- Stack Overflow for specific errors

---

**Ready to code!** 🚀

