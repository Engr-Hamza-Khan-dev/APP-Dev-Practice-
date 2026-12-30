# Smart Attendance System - Assignment 3 & 4

An advanced Android attendance management application built with **Java** and **XML layouts**, featuring offline SQLite support, SharedPreferences persistence, REST API integration with Postman testing, embedded WebView mini browser, tab navigation, and a navigation drawer.

## 🚀 Newly Implemented Features (Assignment 4)

1. **Offline Support & SharedPreferences**:
   - Implemented `SharedPreferences` in `SettingsActivity` to persist user configuration and preferences (Notifications toggle, Auto-sync status) locally on the device.
   - Maintained offline SQLite database (`AttendanceDatabaseHelper`) for students and attendance history persistence.

2. **Web Services & REST API Integration**:
   - Implemented `ApiClientActivity` to perform network requests (`HttpURLConnection`) to fetch JSON data from remote web services.
   - Included structured instructions for **Postman API Testing** (GET & POST endpoints for remote attendance sync).

3. **Mini Browser / Embedded WebView**:
   - Implemented `WebViewActivity` allowing users to browse external web pages or university portal inside an embedded mini browser (`WebView`).

4. **Navigation Components & Menus (Assignment 3)**:
   - **Navigation Drawer**: `DrawerLayout` & `NavigationView` in `LandingActivity`.
   - **Tab Navigation**: `TabLayout` in `StudentsActivity`.
   - **Options & Popup Menus**: Search, refresh, and item actions.

## 📱 Core Application Screens
- **Splash Screen**: Initial loading screen with smooth timer transition.
- **Authentication**: Login, Registration, Forgot Password, and Reset Password.
- **Home / Dashboard**: Grid view of all attendance modules.
- **Mark Attendance**: Three attendance marking methods:
  1. QR Code Scan
  2. Bluetooth Beacon
  3. Location-Based (GPS)
- **Attendance History & Reports**: Past logs and attendance percentage analytics.
- **User Profile & Settings**: Personal account details and app preferences.

## 🛠️ Technology Stack & Architecture
- **Language**: Java
- **UI Toolkit**: Android Views & Material Components (XML layouts)
- **Database**: SQLite (`SQLiteOpenHelper`)
- **Local Persistence**: `SharedPreferences`
- **Network / API**: `HttpURLConnection` & Postman testing
- **Browser**: `WebView`
- **Navigation**: Intents, Tab Navigation (`TabLayout`), and Navigation Drawer (`DrawerLayout`)
