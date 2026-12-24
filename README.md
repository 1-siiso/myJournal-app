# MyJournal 📖

<p align="center">
  <img src="UI/myjournal_app_icon.jpeg" alt="MyJournal App Icon" width="120" />
</p>

<h3 align="center">Your thoughts. Your memories. Your private space.</h3>

<p align="center">
  A private, offline-first Android journaling app for capturing life's moments, attaching media, organizing memories, and reflecting on your personal journey.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-3DDC84?logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/Storage-Offline%20First-245B45" />
  <img src="https://img.shields.io/badge/Version-1.0.0-D6B56D" />
</p>

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [App Navigation](#-app-navigation)
- [Screenshots](#-screenshots)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Installation](#-installation)
- [Privacy and Security](#-privacy-and-security)
- [Project Structure](#-project-structure)
- [Future Improvements](#-future-improvements)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🌿 Overview

**MyJournal** is a personal journaling application built for people who want a calm, private, and organized space to document everyday life.

Write down your thoughts, record how you feel, attach photos, videos, and voice notes, and revisit your memories anytime — all stored locally on your device with no account required.

## ✨ Features

### 🔐 Privacy and Setup
- First-launch setup with personal name, optional profile photo, and 4-digit or 6-digit PIN.
- Dedicated PIN unlock screen with circular keypad and dot indicators.
- Persistent app preferences stored locally.
- Lock journal & biometric unlock preference toggles in Settings.

### 📝 Personal Journaling (Memories)
- Separate **View** and **Edit** modes for every memory.
- Create, read, edit, favorite, and delete memories.
- Live word count and timestamps.
- 8 colorful moods to tag how you feel.

### 📎 Media Attachments
- **Upload from phone**: choose existing photos, videos, or audio files.
- **Live capture**: take photos, record videos, or record voice notes directly in the app (with runtime Camera & Microphone permission prompts).
- WhatsApp-style 2-column media grid with full-screen photo preview and built-in audio playback.
- Attached media is copied into app-private storage so it stays available offline.

### 🏠 Home
- Personalized dashboard with your profile name.
- Quick button to write a new memory.
- Recent memories and journal summary stats.
- Quick lock toggle and archive shortcut.

### 📅 Calendar
- Browse memories by date in a monthly grid.
- Clear month navigation with `<` and `>` controls.
- See days with recorded memories and jump straight into them.

### 📚 History
- Search memories by text.
- Filter by mood or favorites.
- Sort and manage past memories easily.

### 📊 Insights
- Total memories, streaks, and writing habits.
- **Writing Activity** chart showing the last 7 days with the current month header.
- Mood distribution and mood calendar.
- Media memories summary and personal milestones.

### ⚙️ Settings
- **Profile**: update your display name and pick a profile photo.
- **Security**: toggle journal lock and biometric preference.
- **Appearance**: choose from 7 stunning themes (Light, Black, Forest, Ocean, Lavender, Rose, Sand) via a dedicated Themes screen with color palette previews (persisted across restarts).
- **Data Management**: export JSON backup, import JSON backup, export memories as plain text, or delete all data.
- **About**: app version, offline privacy info, and developer credit.

## 🧭 App Navigation

| Section | Purpose |
|---|---|
| **Home** | Your personal dashboard and recent memories. |
| **Calendar** | Explore memories through dates. |
| **History** | Search, filter, and manage past memories. |
| **Insights** | View writing streaks, mood breakdown, and 7-day activity. |
| **Settings** | Manage your profile, theme, security, and backups. |

## 📱 Screenshots

<p align="center">
  <b>Click to see images</b>
</p>

<p align="center">
  <a href="screenshots/home.jpg">Home Dashboard</a> &nbsp;•&nbsp;
  <a href="screenshots/calendar.jpg">Calendar View</a> &nbsp;•&nbsp;
  <a href="UI/pinpage.jpeg">PIN Unlock Screen</a> &nbsp;•&nbsp;
  <a href="UI/setting.jpeg">Settings Screen</a> &nbsp;•&nbsp;
  <a href="UI/writing-memory.jpeg">Writing Memory Screen</a>
</p>

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Modern declarative UI |
| Material 3 | Design system & light/dark theming |
| Room Database | Local database for memories and media |
| Hilt | Dependency injection |
| SharedPreferences | Persistent user profile, PIN, and theme settings |
| Navigation Compose | Multi-screen navigation |
| Kotlin Coroutines & Flow | Async work and reactive state |
| Android Photo Picker | Selecting photos and videos from the gallery |
| MediaRecorder & MediaPlayer | Recording and playing voice notes |
| FileProvider | Secure camera photo/video capture |

## 🏗️ Architecture

MyJournal uses a clean layered Android architecture:

- **UI Layer:** Jetpack Compose screens, reusable components, and theme (`ui/`).
- **ViewModel Layer:** Reactive state management with `StateFlow` and Hilt (`ui/screens/`).
- **Domain Layer:** Models, repository interfaces, and use cases (`domain/`).
- **Data Layer:** Room database, DAOs, entities, and repositories (`data/`).
- **DI Layer:** Hilt module wiring (`di/`).

## 🚀 Installation

### Requirements

- Android device running **Android 8.0 (API 26)** or newer (targeted at **API 35**).
- The `myjournal-v1.0.0.apk` file.

### Download

- 📦 **[myjournal-v1.0.0.apk](https://github.com/apdiaziiiiz/myJournal-app/releases/latest/download/myjournal-v1.0.0.apk)** — Latest Android APK (MyJournal v1.0.0)
- Browse all versions on the [Releases](https://github.com/apdiaziiiiz/myJournal-app/releases) page

### Install the Application

1. Tap **[myjournal-v1.0.0.apk](https://github.com/apdiaziiiiz/myJournal-app/releases/latest/download/myjournal-v1.0.0.apk)** above to download the app (or find it locally at `releases/myjournal-v1.0.0.apk`).
2. Open the downloaded APK file on your Android device.
3. Allow **"Install unknown apps"** from your file manager or browser if prompted.
4. When you tap **Install**, Google Play Protect may prompt you to **Scan** or **Uninstall** — choose to **scan / install**. It will check the APK for viruses and then install normally.
5. Open **MyJournal**, complete your first-launch profile and PIN setup, and start writing your memories.

## 🔒 Privacy and Security

- Works completely offline — no internet connection or account required.
- Memories, media files, profile info, PIN, and theme settings are stored locally on your device.
- No cloud sync or third-party tracking.

**Important:** Because data is stored locally on your device, keep regular backups using **Settings → Data Management → Export journal backup (JSON)** so you don't lose your memories if you uninstall the app or change phones.

## 📂 Project Structure

```text
myJournal-app/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/myjournal/
│           │   ├── data/
│           │   ├── di/
│           │   ├── domain/
│           │   └── ui/
│           ├── res/
│           └── AndroidManifest.xml
├── gradle/
├── releases/               # Local APK builds (ignored by git)
├── UI/                     # Design mockups & app icon
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🔮 Future Improvements

- Real Android `BiometricPrompt` integration.
- Encrypted database and encrypted backup files.
- PDF export support.
- Home-screen widgets and daily writing reminders.
- More personalization and organization tools (tags, custom themes).

## 🤝 Contributing

Contributions, suggestions, and bug reports are welcome.

1. Fork this repository.
2. Create a new branch.
3. Make your changes.
4. Submit a pull request.

## 📄 License

This project is distributed under the MIT License. See the `LICENSE` file for more information.

---

<p align="center">
  Made with ❤️ by Abdiasiis using Kotlin and Jetpack Compose.
</p>

<p align="center">
  <b>MyJournal — Every memory deserves a place.</b>
</p>
