# Build Instructions for Math Monsters Adventure

## Quick Start (Windows)

### Option 1: Using Android Studio (Recommended)

1. Open Android Studio
2. Select "Open an existing project"
3. Navigate to: `c:\Users\kleec\OneDrive\MobileApps\MathGame`
4. Click "OK"
5. Wait for Gradle sync to complete (may take 2-5 minutes first time)
6. Click the green "Run" button (▶) or press Shift+F10

### Option 2: Using Command Line

```powershell
# Navigate to project directory
cd "c:\Users\kleec\OneDrive\MobileApps\MathGame"

# Clean and build (if gradlew.bat exists)
.\gradlew.bat clean build

# Install on connected device/emulator
.\gradlew.bat installDebug
```

## Creating Gradle Wrapper (If Missing)

If gradlew.bat doesn't exist, create it in Android Studio:
1. Open Terminal in Android Studio
2. Run: `gradle wrapper`

Or download from: https://gradle.org/install/

## Troubleshooting

### "SDK location not found"
Create `local.properties` in project root:
```
sdk.dir=C\:\\Users\\kleec\\AppData\\Local\\Android\\Sdk
```
(Adjust path to your Android SDK location)

### "Gradle sync failed"
1. Check internet connection
2. File > Invalidate Caches / Restart
3. Build > Clean Project
4. Build > Rebuild Project

### "Compilation error"
1. Ensure JDK 17 is installed
2. File > Project Structure > SDK Location
3. Set Gradle JDK to version 17

### "No connected devices"
1. Create AVD: Tools > Device Manager > Create Device
2. Or connect physical device with USB debugging enabled

## Building APK

```powershell
# Debug APK
.\gradlew.bat assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk

# Release APK (requires signing)
.\gradlew.bat assembleRelease
```

## Running Tests

```powershell
# Unit tests
.\gradlew.bat test

# Instrumented tests (requires emulator/device)
.\gradlew.bat connectedAndroidTest
```

## Project Structure Verification

Ensure these directories exist:
- `app/src/main/java/com/mathmonsters/adventure/`
- `app/src/main/res/`
- `app/src/main/AndroidManifest.xml`
- `app/build.gradle.kts`
- `settings.gradle.kts`
- `build.gradle.kts`

## Dependencies Download

First build will download:
- Android SDK packages
- Gradle dependencies (~150 MB)
- Kotlin compiler
- Jetpack Compose libraries

This is normal and may take 5-10 minutes on first run.

## Minimum System Requirements

- Windows 10 or later
- 8 GB RAM (16 GB recommended)
- 8 GB free disk space
- Internet connection (for first build)

## Success Indicators

✅ Gradle sync completes without errors
✅ No red underlines in source files
✅ "Run" button is enabled
✅ App installs and launches on emulator/device

## Getting Help

- Check README.md for app overview
- Check CLAUDE.md for architecture details
- Android Developer Docs: https://developer.android.com
