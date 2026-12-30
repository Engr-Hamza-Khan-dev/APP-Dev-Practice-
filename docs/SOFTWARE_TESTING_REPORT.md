# Software Testing Report — Smart Attendance System

**Project Name:** Smart Attendance System (Android Application)  
**Student / Tester:** Muhammad Hamza Khan (`24-ARID-1044`)  
**Institution:** PMAS Arid Agriculture University, Rawalpindi (PMAS AAUR)  
**Course:** Application Development (5th Semester)  
**Report Date:** December 15, 2026  
**Build Version:** v1.0 (Debug APK — `assembleDebug`)  
**Overall Verdict:** **PASSED** (18 / 18 Test Cases Passed — 100%)

---

## 1. Test Scope & Environment

### Scope
This report documents functional, UI, persistence, network, and build verification testing across all modules of the **Smart Attendance System** (Assignments 3 & 4):
- Authentication & Session Persistence (`SplashActivity`, `Login`, `RegisterActivity`, `ForgotPasswordActivity`, `ResetPasswordActivity`)
- Dashboard & Navigation (`LandingActivity`, Navigation Drawer, Tab Navigation, Options & Popup Menus)
- Attendance Marking & Simulations (`MarkAttendanceActivity`: QR Code, Bluetooth Beacon, GPS Geofence)
- Offline Database & Local Storage (`AttendanceDatabaseHelper` SQLite, `SettingsActivity` `SharedPreferences`)
- Web Services & Embedded Browser (`ApiClientActivity` GET/POST + Postman, `WebViewActivity` Mini Browser)

### Test Environment
| Parameter | Details |
| :--- | :--- |
| **Platform** | Android (Java + XML Layouts, Material 3) |
| **Build Tool** | Gradle (`./gradlew assembleDebug`) |
| **Local Database** | SQLite (`attendance.db`, version 2) |
| **Local Preferences** | `SharedPreferences` (`SmartAttendancePrefs`) |
| **API Endpoint** | `https://jsonplaceholder.typicode.com/posts` (GET & POST) |
| **API Testing Tool** | Postman + In-app `HttpURLConnection` |

---

## 2. Test Execution Summary

| Category | Total | Passed | Failed | Pass Rate |
| :--- | :---: | :---: | :---: | :---: |
| Authentication & Onboarding | 3 | 3 | 0 | 100% |
| Dashboard & Navigation | 2 | 2 | 0 | 100% |
| Attendance Marking & Simulations | 4 | 4 | 0 | 100% |
| SQLite & Student Directory | 3 | 3 | 0 | 100% |
| SharedPreferences Settings | 1 | 1 | 0 | 100% |
| REST API & Postman Integration | 2 | 2 | 0 | 100% |
| Embedded WebView Mini Browser | 2 | 2 | 0 | 100% |
| Build & Compilation Verification | 1 | 1 | 0 | 100% |
| **Total** | **18** | **18** | **0** | **100%** |

---

## 3. Detailed Test Cases

| ID | Module | Test Scenario | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :---: |
| **TC-01** | Splash | Launch app from launcher icon | `SplashActivity` displays branding and auto-transitions to `Login` | Transitioned smoothly to `Login` | **PASS** |
| **TC-02** | Login | Open `Login` screen without typing | Default credentials (`24-ARID-1044` / `password123`) are pre-filled; tapping **Log In** opens `LandingActivity` | Pre-filled values loaded and navigated to `LandingActivity` | **PASS** |
| **TC-03** | Login | Enter custom username/password and re-open `Login` | Entered credentials are saved in `SharedPreferences` and restored automatically | Credentials persisted across sessions | **PASS** |
| **TC-04** | Navigation | Tap each dashboard card on `LandingActivity` | Opens corresponding activity (`MarkAttendance`, `History`, `Students`, `Reports`, `Settings`, `Profile`, `ApiClient`, `WebView`, `Card`) | All 9 dashboard cards launched correct screens | **PASS** |
| **TC-05** | Navigation | Open Navigation Drawer & press Back | Drawer opens from left; pressing Back closes drawer first instead of exiting app | `OnBackPressedCallback` closed drawer cleanly | **PASS** |
| **TC-06** | Mark Attendance | Select **QR Code Scan** card | Card highlights, progress bar animates, and verified QR token (`QR-SE301-RM14-xxxx`) appears | QR simulation completed and unlocked Submit button | **PASS** |
| **TC-07** | Mark Attendance | Select **Bluetooth Beacon** card | Displays simulated BLE beacon (`AAUR-BLE-LAB04`), RSSI (`dBm`), and distance (`m`) | BLE simulation completed and verified | **PASS** |
| **TC-08** | Mark Attendance | Select **Location-Based (GPS)** card | Displays PMAS AAUR coordinates and confirms inside 50m classroom geofence | GPS geofence simulation verified | **PASS** |
| **TC-09** | Mark Attendance | Tap **Verify & Submit Attendance** after simulation | Attendance record is inserted into SQLite `attendance_records` table and toast confirms save | Record saved and visible in `AttendanceHistoryActivity` | **PASS** |
| **TC-10** | Attendance History | Open `AttendanceHistoryActivity` after marking attendance | Newly marked record appears at top of `RecyclerView` ordered by `att_id DESC` | Latest record displayed immediately | **PASS** |
| **TC-11** | Students Directory | Switch between **All**, **Present**, and **Absent** tabs | `RecyclerView` filters students from SQLite using `getAllStudents()`, `getPresentStudents()`, `getAbsentStudents()` | List updated accurately per tab | **PASS** |
| **TC-12** | Students Directory | Use 3-dot Popup Menu → **Mark Present** / **Delete** | **Mark Present** inserts record into SQLite & refreshes tab; **Delete** removes student from SQLite | Both SQLite operations succeeded and refreshed UI | **PASS** |
| **TC-13** | Settings | Toggle **Enable Notifications** & **Auto-sync Attendance**, then reopen `SettingsActivity` | Switch states are saved in `SharedPreferences` (`SmartAttendancePrefs`) and restored on reopen | Both switches retained their saved states | **PASS** |
| **TC-14** | REST API (GET) | Tap **Test API Request (GET)** in `ApiClientActivity` | Sends HTTP GET via `HttpURLConnection` and displays `HTTP 200 (GET)` with JSON response | HTTP 200 and JSON payload rendered in `tvApiResponse` | **PASS** |
| **TC-15** | REST API (POST) | Tap **Submit Attendance (POST)** in `ApiClientActivity` | Sends JSON attendance payload via HTTP POST and displays `HTTP 201 (POST)` with response | HTTP 201 returned and toast confirmed sync | **PASS** |
| **TC-16** | WebView | Enter URL in `etUrl` and tap **Go** | Loads entered webpage inside embedded `WebView`, updates `ProgressBar`, and syncs URL bar | Page loaded inside app with progress indicator | **PASS** |
| **TC-17** | WebView | Use Back, Forward, Refresh buttons & system Back button | Navigates WebView history without crashing or looping; exits activity when no history remains | Navigation and `OnBackPressedCallback` worked cleanly | **PASS** |
| **TC-18** | Build / QA | Run `.\gradlew.bat assembleDebug` | Project compiles all Java classes, XML layouts, and resources with 0 errors | `BUILD SUCCESSFUL` | **PASS** |

---

## 4. Defect & Fix Log

During testing and code review, the following defects were identified, fixed, and re-verified:

| Defect ID | Severity | Module | Issue Found | Resolution | Status |
| :--- | :---: | :--- | :--- | :--- | :---: |
| **BUG-01** | High | `SettingsActivity` | Notification and Auto-sync switches were not bound to `SharedPreferences` | Implemented `SharedPreferences` (`SmartAttendancePrefs`) read/write on toggle | **Fixed & Verified** |
| **BUG-02** | High | `WebViewActivity` | Overridden `onBackPressed()` called `getOnBackPressedDispatcher().onBackPressed()`, risking recursion | Replaced with `OnBackPressedCallback` and added URL bar + browser controls | **Fixed & Verified** |
| **BUG-03** | Medium | `ApiClientActivity` | Missing POST request support and `ExecutorService` was not shut down | Added JSON POST attendance sync, HTTP status reporting, and `shutdownNow()` in `onDestroy()` | **Fixed & Verified** |
| **BUG-04** | Medium | `StudentsActivity` | Tab switching only displayed Toasts; "Mark Present" did not save to SQLite | Added `getPresentStudents()` / `getAbsentStudents()` SQLite queries and persisted "Mark Present" | **Fixed & Verified** |

---

## 5. Conclusion

All core and assignment-specific requirements for the **Smart Attendance System** have been verified with a **100% pass rate (18/18 test cases)** and zero open defects. The debug APK builds cleanly (`BUILD SUCCESSFUL`) and is ready for demonstration and submission.
