# Setup Instructions for 112 For Her App

## Prerequisites

1. **Android Studio** - Latest version (2024 or later)
2. **JDK 11** - Make sure you have Java 11 or later installed
3. **Android SDK** - API 24 (Android 7.0) and API 36
4. **Git** - For version control (optional)

## Current Project Location

You already have the project locally at:
```
C:\Users\91966\AndroidStudioProjects\forher
```

## Step-by-Step Setup

### 1. Open Project in Android Studio

Since you already have the project, simply:

1. Launch Android Studio
2. Select "Open"
3. Navigate to: `C:\Users\91966\AndroidStudioProjects\forher`
4. Click "OK"

### 2. Set up Firebase

Firebase is required for authentication, chat, and notifications.

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Add Project" or select existing project
3. Enter project name: "ForHer Emergency"
4. Disable Google Analytics (optional)
5. Click "Create project"

#### Add Android App to Firebase

1. In Firebase Console, click the Android icon to add Android app
2. Package name: `com.example.forher`
3. App nickname: "ForHer Emergency"
4. Click "Register app"
5. Download `google-services.json` file
6. Place the file in: `app/google-services.json`

**⚠️ Important**: Do NOT commit this file to version control if it contains real credentials!

### 3. Set up Google Maps API

Google Maps is required for location features and police station finder.

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing one
3. Enable the following APIs:
   - Maps SDK for Android
   - Places API
   - Geocoding API
4. Go to "Credentials" → "Create Credentials" → "API Key"
5. Copy your API key
6. In Android Studio, open `app/build.gradle.kts`
7. Find the line: `resValue("string", "google_maps_api_key", "YOUR_API_KEY_HERE")`
8. Replace `YOUR_API_KEY_HERE` with your actual API key

**Example:**
```kotlin
resValue("string", "google_maps_api_key", "AIzaSyBxxxxxxxxxxxxxxxxxxxxxxx")
```

### 4. Sync Gradle

1. In Android Studio, click "Sync Project with Gradle Files" (button in toolbar)
2. Wait for sync to complete
3. Fix any errors if they appear

### 5. Build the Project

```bash
# In Android Studio terminal or PowerShell
.\gradlew build

# Or use Android Studio's Build menu
# Build → Make Project
```

### 6. Run on Device/Emulator

#### Option A: Run on Real Device

1. Enable Developer Options on your Android device:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Settings → Developer Options → USB Debugging
3. Connect device via USB
4. In Android Studio, click "Run" button
5. Select your device and click "OK"

#### Option B: Run on Emulator

1. In Android Studio, go to Tools → Device Manager
2. Click "Create Device"
3. Select a device (e.g., Pixel 6)
4. Download a system image (e.g., Android 11)
5. Click "Finish"
6. Run the app

### 7. Grant Permissions

When the app launches, grant the following permissions:

- **Location** - For emergency location tracking
- **Phone** - For making emergency calls
- **SMS** - For sending emergency alerts
- **Contacts** - For adding emergency contacts
- **Storage** - For photo uploads
- **Camera** - For profile photos

## Testing Features

### 1. Emergency Calling

- Open the app
- Tap any emergency service button (e.g., POLICE, FIRE)
- Should trigger phone dialer

⚠️ **Note**: Do not dial real emergency numbers during testing!

### 2. Battery Monitoring

- Go to Settings → Battery Monitor
- Enable "Low Battery Auto SOS"
- Set threshold (default: 15%)
- Connect device to charger
- Battery monitoring runs in background

**Note**: Battery monitoring requires a real device (not emulator)

### 3. Location Services

- Tap "Get Location" button
- Should show current location
- Tap "Track Me" to start continuous tracking

### 4. Find Police Stations

- Go to "Police Near" section
- Shows nearby police stations on map
- Tap station for details
- Use "Navigate" button for directions

### 5. Profile Setup

- Tap "Profile" button
- Enter your details:
  - Name, Age, Gender
  - Phone Number
  - Blood Group
  - Address
- Add Emergency Contacts (minimum 3)
- Save profile

### 6. Emergency Contacts

- Tap "Emergency Contacts"
- Add contact:
  - Name
  - Phone Number
  - Relationship
- Mark primary contact if needed
- Minimum 3 contacts required

## Troubleshooting

### Issue: "Cannot resolve symbol" errors

**Solution**: 
1. File → Invalidate Caches / Restart
2. Build → Clean Project
3. Build → Rebuild Project

### Issue: Google Maps not showing

**Solution**:
1. Verify API key is correct
2. Check if Maps SDK is enabled in Google Cloud Console
3. Ensure device has internet connection
4. Check AndroidManifest.xml has correct permissions

### Issue: Firebase errors

**Solution**:
1. Verify `google-services.json` is in `app/` directory
2. Check package name matches: `com.example.forher`
3. Re-run: `.\gradlew clean build`

### Issue: Battery monitoring not working

**Solution**:
1. This feature requires a real device (not emulator)
2. Check battery optimization settings:
   - Settings → Apps → For Her → Battery Optimization → Don't optimize
3. Ensure service is enabled in app settings

### Issue: SMS permission denied

**Solution**:
1. Some devices require additional authorization
2. Go to Settings → Apps → For Her → Permissions
3. Enable SMS permission manually
4. On Samsung devices: Settings → Apps → Special Access → Send SMS

## Development Guidelines

### Code Style

- Follow Java coding conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep methods focused (single responsibility)

### Database Changes

When modifying Room entities:
1. Update `@Entity` annotation
2. Increment database version in `AppDatabase.java`
3. Update migration if needed

### Adding New Features

1. Create UI layout in `res/layout/`
2. Create Activity/Fragment in `ui/` package
3. Add ViewModel if using MVVM
4. Update AndroidManifest.xml if needed
5. Add tests

### Testing

Run tests:
```bash
# Unit tests
.\gradlew test

# Instrumented tests
.\gradlew connectedAndroidTest
```

## Project Structure

```
forher/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/forher/
│   │   │   ├── data/          # Database entities and DAOs
│   │   │   ├── ui/             # Activities
│   │   │   ├── services/       # Background services
│   │   │   ├── utils/          # Utility classes
│   │   │   └── viewmodel/      # ViewModels
│   │   ├── res/                # Resources
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
└── README.md
```

## Next Steps

1. ✅ Open project in Android Studio
2. ⬜ Configure Firebase
3. ⬜ Add Google Maps API key
4. ⬜ Build and run app
5. ⬜ Test core features
6. ⬜ Add custom icons and images
7. ⬜ Implement remaining features
8. ⬜ Write unit tests
9. ⬜ Prepare for release

## Resources

- [Android Development Guide](https://developer.android.com/)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Google Maps API](https://developers.google.com/maps/documentation)
- [Material Design](https://material.io/design)
- [Room Database](https://developer.android.com/training/data-storage/room)

## Support

For issues or questions:
- Create an issue on GitHub (if you push to a repository)
- Contact: your.email@example.com

---

**Happy Coding! 🚀**


