# Project Management Tool Report — Smart Attendance System

**Project Name:** Smart Attendance System (Android — Java & XML)  
**Project Key:** `SAS`  
**Student / Lead Developer:** Muhammad Hamza Khan (`24-ARID-1044`)  
**Institution:** PMAS Arid Agriculture University, Rawalpindi (PMAS AAUR)  
**Course:** Application Development (5th Semester)  
**Report Date:** December 15, 2026  
**Overall Status:** Completed & Verified (`assembleDebug` Build Passing)

---

## 1. Executive Summary

The **Smart Attendance System** is an Android application built with Java, Material Components, SQLite, SharedPreferences, REST API (`HttpURLConnection`), and an embedded `WebView` mini browser. All planned Epics and Tasks across **3 Sprints** (Assignments 3 & 4) have been completed, tested, and verified.

### Key Metrics
| Metric | Value |
| :--- | :--- |
| **Total Epics** | 4 |
| **Total Tasks** | 12 |
| **Completed Issues** | 16 / 16 (100%) |
| **Total Story Points** | 43 / 43 Completed |
| **Build Status** | `BUILD SUCCESSFUL` (`assembleDebug`) |

---

## 2. Sprint Breakdown

### Sprint 1 — Authentication & Onboarding
- **Goal:** Establish app entry point, user authentication, and credential persistence.
- **Completed Deliverables:**
  - `SplashActivity` with timed transition to `Login`.
  - `Login` with default credentials (`24-ARID-1044` / `password123`) and `SharedPreferences` auto-remember.
  - `RegisterActivity`, `ForgotPasswordActivity`, and `ResetPasswordActivity`.

### Sprint 2 — Navigation, Attendance Simulation & Reporting
- **Goal:** Implement dashboard navigation, interactive attendance marking, and student/history views.
- **Completed Deliverables:**
  - `LandingActivity` with module cards and `DrawerLayout` / `NavigationView`.
  - `MarkAttendanceActivity` with live interactive simulations for **QR Code Scan**, **Bluetooth Beacon (BLE)**, and **Location-Based (GPS) Geofence** verification.
  - `StudentsActivity` with `TabLayout` (All / Present / Absent SQLite filtering), Options Menu, and Popup Menu.
  - `AttendanceHistoryActivity` and `ReportsActivity`.

### Sprint 3 — Offline Storage, Web Services & Mini Browser (Assignment 4)
- **Goal:** Deliver local persistence, REST API integration, embedded browsing, and final build QA.
- **Completed Deliverables:**
  - `AttendanceDatabaseHelper` (SQLite) managing `students` and `attendance_records`.
  - `SettingsActivity` persisting Notifications and Auto-sync toggles via `SharedPreferences`.
  - `ApiClientActivity` supporting both **GET** and **POST** JSON requests via `HttpURLConnection` plus a Postman testing guide.
  - `WebViewActivity` mini browser with URL bar, Back/Forward/Refresh controls, progress bar, and safe back-press handling.

---

## 3. Jira Issue & Task Backlog

| Key | Type | Summary | Sprint | Priority | Points | Status |
| :--- | :--- | :--- | :--- | :--- | :---: | :--- |
| **SAS-1** | Epic | Authentication & Onboarding | Sprint 1 | High | — | Done |
| **SAS-2** | Task | Implement Splash Screen with Auto-Transition | Sprint 1 | Medium | 2 | Done |
| **SAS-3** | Task | Build Login & Saved Credentials Persistence | Sprint 1 | High | 3 | Done |
| **SAS-4** | Task | Implement Registration & Password Recovery Flows | Sprint 1 | Medium | 3 | Done |
| **SAS-5** | Epic | Navigation & Dashboard Architecture | Sprint 2 | High | — | Done |
| **SAS-6** | Task | Create Landing Dashboard & Navigation Drawer | Sprint 2 | High | 5 | Done |
| **SAS-7** | Task | Implement Student Directory with Tab Filtering & Menus | Sprint 2 | High | 5 | Done |
| **SAS-8** | Epic | Attendance Marking & Simulation | Sprint 2 | Highest | — | Done |
| **SAS-9** | Task | Build Mark Attendance Screen with QR/BLE/GPS Simulations | Sprint 2 | Highest | 8 | Done |
| **SAS-10** | Task | Build Attendance History & Analytics Reports | Sprint 2 | Medium | 3 | Done |
| **SAS-11** | Epic | Offline Storage & Web Services (Assignment 4) | Sprint 3 | Highest | — | Done |
| **SAS-12** | Task | Design SQLite Database Helper | Sprint 3 | High | 5 | Done |
| **SAS-13** | Task | Implement SharedPreferences in SettingsActivity | Sprint 3 | High | 3 | Done |
| **SAS-14** | Task | Implement REST API Client (GET & POST) & Postman Guide | Sprint 3 | High | 5 | Done |
| **SAS-15** | Task | Build Embedded WebView Mini Browser | Sprint 3 | High | 4 | Done |
| **SAS-16** | Task | Build Verification & Debug APK Compilation | Sprint 3 | High | 2 | Done |

---

## 4. How to Import into Jira (1-Click CSV Import)

1. Open your Jira project (e.g., **Smart Attendance System**).
2. In the left sidebar, go to **Issues** → click the **⋯ (More)** menu in the top-right → select **Import issues from CSV**.
3. Upload `docs/jira_import_tasks.csv`.
4. Map the columns (`Issue Type`, `Summary`, `Description`, `Priority`, `Status`, `Labels`, `Sprint`, `Story Points`, `Assignee`) — Jira auto-matches them by header name.
5. Click **Begin Import** to populate your Jira Board and Backlog instantly.
