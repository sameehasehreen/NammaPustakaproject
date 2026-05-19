# ನಮ್ಮ ಪುಸ್ತಕ — Namma Pustaka
**Smart Library Assistant for Rural Schools**
Project No. 6 | Student: Pankaj Kumar R | USN: 1OX23CS409 | Mindmatrix

---

## Setup Instructions

### 1. Open in Android Studio
- Open Android Studio → **File → Open** → select the `NammaPustaka` folder
- Wait for Gradle sync to complete

### 2. Add your Anthropic API Key
- Open `app/src/main/java/com/nammapustaka/utils/GenAiHelper.java`
- Replace `YOUR_ANTHROPIC_API_KEY_HERE` with your actual key

### 3. Run the App
- Connect an Android device (API 26+) or start an emulator
- Click **Run ▶**

---

## Default Login Credentials

| Role    | School Code | Credential  | PIN  |
|---------|-------------|-------------|------|
| Teacher | Any (e.g. `SCH001`) | Any text | `1234` |
| Student | Same school code | Roll Number | — |

> Teacher must first add students via the **Students** menu (toolbar ⋮).

---

## Features Implemented

| Feature | Status |
|---|---|
| Teacher / Student login | ✅ |
| Book catalog (grid view) | ✅ |
| Category filter chips | ✅ |
| Real-time search | ✅ |
| Add book (with AI metadata fill) | ✅ |
| Kannada AI summary (GenAI) | ✅ |
| QR code scanning (ML Kit) | ✅ |
| Issue book via QR | ✅ |
| Return book via QR | ✅ |
| Book reservation (student) | ✅ |
| Overdue detection & red highlight | ✅ |
| Daily overdue notification (WorkManager) | ✅ |
| Student reviews & star rating | ✅ |
| Reading leaderboard | ✅ |
| Teacher dashboard (stats) | ✅ |
| Add/manage students | ✅ |
| My Books (student history) | ✅ |
| Offline-first Room DB | ✅ |
| MVVM + Repository architecture | ✅ |

## Remaining (Good-to-Have / V2)
- QR label PDF export
- Reading badges / gamification
- CSV bulk import / export
- AI book recommendations
- Camera OCR book entry (auto-detect from photo)

---

## Tech Stack
- **Language**: Java
- **Database**: Room DB (SQLite)
- **Architecture**: MVVM + Repository
- **QR Scanning**: Google ML Kit
- **Camera**: CameraX
- **AI**: Anthropic Claude API
- **Notifications**: WorkManager
- **Image Loading**: Glide
- **Min SDK**: API 26 (Android 8.0)
