# 112 For Her - Emergency Services App

A comprehensive Android emergency response application similar to India's national emergency number service (112). This app provides quick access to emergency services, location tracking, automatic SOS alerts, and police station finder.

## Features

### Core Features
- **Emergency Calling**: Direct dial to 112 and category-specific emergency numbers
- **Home Screen**: Quick access to all emergency services with intuitive UI
- **User Profile**: Complete profile management with emergency contacts
- **Location Services**: Real-time location tracking and sharing
- **SOS History**: Track all past emergency requests
- **Emergency Categories**: 
  - Police (100)
  - Fire (101) 
  - Medical (102)
  - Disaster (108)
  - Woman Helpline (1091)
  - Child Helpline (1098)
  - Elderly Care (14567)
  - Railway (139)

### Advanced Features
- **Low Battery Auto-SOS**: Automatically sends emergency alerts when battery drops below threshold
- **Nearest Police Station Finder**: Shows nearby police stations on map with navigation
- **Track Me**: Share live location during emergencies
- **Chat System**: In-app chat with emergency operators
- **Notifications**: Firebase Cloud Messaging integration
- **FAQ Section**: Top questions and answers

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/forher/
│   │   ├── data/
│   │   │   ├── entity/         # Room database entities
│   │   │   ├── dao/             # Data Access Objects
│   │   │   ├── repository/      # Repository classes
│   │   │   └── AppDatabase.java
│   │   ├── services/            # Background services
│   │   │   ├── BatteryMonitoringService.java
│   │   │   └── LocationTrackingService.java
│   │   ├── receivers/           # Broadcast receivers
│   │   │   ├── BootReceiver.java
│   │   │   └── BatteryReceiver.java
│   │   ├── ui/                  # Activities
│   │   │   ├── SplashActivity.java
│   │   │   └── MainActivity.java
│   │   ├── utils/               # Utility classes
│   │   │   ├── LocationHelper.java
│   │   │   ├── PoliceStationFinder.java
│   │   │   └── EmergencyHelper.java
│   │   └── viewmodel/           # ViewModels
│   │       └── HomeViewModel.java
│   └── res/
│       ├── layout/              # XML layouts
│       ├── values/               # Resources
│       └── menu/                 # Menu files
```

## Setup Instructions

### Prerequisites
- Android Studio
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: API 36 (Latest)
- Java 11

### Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/forher.git
   cd forher
   ```

2. **Set up Firebase**
   - Go to [Firebase Console](https://console.firebase.google.com/)
   - Create a new project
   - Add Android app with package name: `com.example.forher`
   - Download `google-services.json`
   - Place it in `app/` directory

3. **Configure Google Maps API**
   - Go to [Google Cloud Console](https://console.cloud.google.com/)
   - Enable Maps SDK for Android
   - Enable Places API
   - Create API key
   - Add API key to `app/src/main/res/values/strings.xml`:
     ```xml
     <string name="google_maps_api_key">YOUR_API_KEY_HERE</string>
     ```

4. **Build the project**
   ```bash
   ./gradlew build
   ```

5. **Run on device/emulator**
   - Connect Android device or start emulator
   - Click Run in Android Studio

## Permissions

The app requires the following permissions:
- `ACCESS_FINE_LOCATION` - For location tracking
- `ACCESS_COARSE_LOCATION` - For approximate location
- `ACCESS_BACKGROUND_LOCATION` - For background location tracking
- `CALL_PHONE` - For emergency calls
- `SEND_SMS` - For emergency SMS alerts
- `READ_CONTACTS` - For emergency contacts
- `READ_EXTERNAL_STORAGE` - For image uploads
- `CAMERA` - For photo capture
- `RECORD_AUDIO` - For voice input
- `FOREGROUND_SERVICE` - For background services
- `FOREGROUND_SERVICE_LOCATION` - For location services
- `RECEIVE_BOOT_COMPLETED` - For auto-start after boot
- `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` - For reliable background monitoring
- `WAKE_LOCK` - Keep device awake during emergencies
- `VIBRATE` - For alerts

## Architecture

- **MVVM Pattern**: Model-View-ViewModel architecture for separation of concerns
- **Room Database**: Local database for offline functionality
- **Repository Pattern**: Single source of truth for data
- **LiveData**: Reactive data observation
- **ViewBinding**: Type-safe view references

## Database Schema

### User Entity
- Name, Age, Gender
- Phone Number
- Blood Group
- Address
- Medical Conditions
- Allergies
- Photo URI

### Emergency Contact Entity
- User ID
- Name
- Phone Number
- Relationship
- Is Primary

### SOS History Entity
- Category
- Description
- Location (lat/lng)
- Timestamp
- Status
- Emergency Type
- Battery Level

### Police Station Entity
- Name
- Address
- Phone Number
- Coordinates
- Distance
- Place ID

## Key Features Implementation

### Battery Monitoring Service
The app monitors battery level in the background and automatically sends emergency alerts when battery drops below threshold (default 15%). Features:
- Runs as Foreground Service with persistent notification
- Restarts automatically after device reboot
- Configurable battery threshold
- User toggle to enable/disable
- Sends SMS to all emergency contacts with location

### Police Station Finder
Find nearest police stations with:
- Google Maps integration showing user location
- Markers for all nearby stations (5km radius)
- Distance calculation and sorting
- List view with station details
- Navigation and call buttons
- Cached results for offline access

### Location Services
- Continuous location tracking during emergencies
- Share live location link
- Last known location fallback
- Background location tracking with Foreground Service

## Usage

1. **First Launch**: Grant all permissions when prompted
2. **Set up Profile**: Complete profile with emergency contacts
3. **Enable Auto-SOS**: Go to Settings → Battery Auto-SOS
4. **Emergency**: Tap EMERGENCY SOS button or specific service button
5. **Track Me**: Start tracking to share live location
6. **Find Police**: Navigate to nearest police stations

## Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

## Build Variants

- **Debug**: Development build with extra logging
- **Release**: Production build with ProGuard

## Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For issues and feature requests, please use [GitHub Issues](https://github.com/yourusername/forher/issues).

## Acknowledgments

- Material Design 3
- Google Maps API
- Firebase
- Room Database

## Future Enhancements

- [ ] Offline maps support
- [ ] Multilingual support
- [ ] Voice commands
- [ ] Face recognition for emergency
- [ ] Integration with smartwatches
- [ ] Real-time chat with emergency operators
- [ ] Video calling in emergencies
- [ ] Emergency medical ID
- [ ] SOS automation with IFTTT integration

## Security & Privacy

- All user data stored locally with Room database
- Firebase for real-time features only
- No data collection or tracking
- Emergency contacts stored securely
- User can delete all data anytime

## Important Notes

⚠️ **Testing in Production**:
- Do not test emergency calls repeatedly
- Use test numbers for development
- Battery monitoring requires real device (not emulator)

⚠️ **Google Maps API**:
- Requires valid API key with billing enabled
- Free tier has usage limits
- Configure API restrictions properly

⚠️ **SMS Permissions**:
- May trigger security warnings on some devices
- Users must grant SMS permission explicitly
- Consider alternative communication methods

## Contact

For questions or support, please contact: your.email@example.com

---

**Made with ❤️ for women's safety**


