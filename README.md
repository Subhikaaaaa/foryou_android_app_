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



