# 📚 Foliora — AI-Powered PDF Book Reader

<p align="center">
  <img src="app/src/main/res/drawable/app_icon.png" alt="Foliora Splash Screen" width="180"/>
</p>

<h3 align="center">Read. Listen. Learn. Explore.</h3>

<p align="center">
  A modern Android PDF reader designed to make reading smarter, more immersive, and more enjoyable with AI-powered assistance and voice reading.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" />
  <img src="https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-blue" />
  <img src="https://img.shields.io/badge/Architecture-Clean%20Architecture-orange" />
  <img src="https://img.shields.io/badge/Status-In%20Development-yellow" />
</p>

---

## 📖 About Foliora

**Foliora** is an AI-powered PDF book reader Android application built to provide a beautiful and intelligent reading experience.

The idea behind Foliora is simple: transform ordinary PDF documents into an interactive digital reading experience.

Users can import their own PDF books, organize them in a personal library, read with a book-like interface, listen to content using text-to-speech, and use AI-powered tools to understand what they are reading.

Whether you are reading educational material, technical documentation, novels, or personal study notes, Foliora aims to make learning easier and more engaging.

## ✨ Key Features

### 📚 Personal Book Library
- Import PDF books directly from device storage.
- Organize imported books in one place.
- Browse and manage your personal collection.
- Continue reading from your last saved position.
- View book details and reading progress.

### 📖 Immersive PDF Reading
- Clean and distraction-free reading interface.
- Smooth page navigation.
- Book-inspired reading experience.
- Page-by-page reading.
- Reading progress tracking.
- Support for locally stored PDF files.

### 🤖 AI-Powered Reading Assistant
- Explain difficult paragraphs in simple language.
- Summarize pages and chapters.
- Ask questions about the current PDF.
- Generate questions and quizzes from reading material.
- Help users understand complex topics.
- Support for multilingual explanations, including Hindi.

### 🔊 AI Voice Reader
- Read PDF content aloud using text-to-speech.
- Sentence-by-sentence reading.
- Highlight text while it is being read.
- Adjust speech speed.
- Play, pause, and resume reading.
- Explore offline voice reading using available device voices.

### 👤 User Profile
- Personal reading profile.
- Reading activity and progress.
- Reading preferences.
- Application settings.

---

# 📱 App Screenshots

The following screenshots show the planned and designed user experience of Foliora.

## 1. Splash Screen

The first screen users see when opening Foliora, introducing the app with its visual identity.

<p align="center">
  <img src="app/screenshots/splash-screen.jpg" alt="Foliora Splash Screen" width="260"/>
</p>

## 2. Onboarding Screens

A three-screen introduction explaining the reading experience and the main capabilities of Foliora.

### Onboarding 1 — Discover Your Reading Experience

<p align="center">
  <img src="app/screenshots/onboarding-1.jpg" alt="Onboarding Screen 1" width="240"/>
</p>

### Onboarding 2 — Build Your Digital Library

<p align="center">
  <img src="screenshots/onboarding-2.jpg" alt="Onboarding Screen 2" width="240"/>
</p>

### Onboarding 3 — Read Smarter with AI

<p align="center">
  <img src="app/screenshots/onboarding-3.jpg" alt="Onboarding Screen 3" width="240"/>
</p>

## 3. Login Screen

A simple authentication experience with Google sign-in.

<p align="center">
  <img src="app/screenshots/login-screen.jpg" alt="Login Screen" width="260"/>
</p>

## 4. Home Screens

The home experience gives users access to their books, reading activity, and library features.

### Home Screen 1

<p align="center">
  <img src="app/screenshots/home-screen-1.jpg" alt="Home Screen 1" width="240"/>
</p>

### Home Screen 2

<p align="center">
  <img src="app/screenshots/home-screen-2.jpg" alt="Home Screen 2" width="240"/>
</p>

## 5. Add Book Screen

Users can select and import PDF files from their device to build their personal reading library.

<p align="center">
  <img src="app/screenshots/addBook-Screen.jpg" alt="Add Book Screen" width="260"/>
</p>

## 6. Library Screen

A dedicated space to browse and manage imported books.

<p align="center">
  <img src="app/screenshots/library-screen.jpg" alt="Library Screen" width="260"/>
</p>

## 7. PDF Reader Screens

The core reading experience of Foliora, designed to make digital reading feel more like reading a physical book.

### Reader Screen 1

<p align="center">
  <img src="app/screenshots/reader-screen-1.jpg" alt="Reader Screen 1" width="240"/>
</p>

### Reader Screen 2

<p align="center">
  <img src="app/screenshots/reader-screen-2.jpg" alt="Reader Screen 2" width="240"/>
</p>

### Reader Screen 3

<p align="center">
  <img src="app/screenshots/reader-screen-3.jpg" alt="Reader Screen 3" width="240"/>
</p>

### Reader Screen 4

<p align="center">
  <img src="app/screenshots/reader-screen-4.jpg" alt="Reader Screen 4" width="240"/>
</p>

### Reader Screen 5

<p align="center">
  <img src="app/screenshots/reader-screen-5.jpg" alt="Reader Screen 5" width="240"/>
</p>

## 8. Profile Screens

Manage personal reading preferences and application settings.

### Profile Screen 1

<p align="center">
  <img src="app/screenshots/profile-screen-1.jpg" alt="Profile Screen 1" width="240"/>
</p>

### Profile Screen 2

<p align="center">
  <img src="app/screenshots/profile-screen-2.jpg" alt="Profile Screen 2" width="240"/>
</p>

---

# 🛠️ Tech Stack

Foliora is being developed using modern Android development technologies.

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Modern declarative UI |
| MVVM | Presentation architecture |
| Clean Architecture | Separation of concerns |
| Kotlin Coroutines | Asynchronous operations |
| StateFlow / Flow | Reactive state management |
| Hilt | Dependency injection |
| Room Database | Local data persistence |
| DataStore | User preferences |
| Android PdfRenderer | PDF page rendering |
| Android TextToSpeech | Voice reading |
| ML Kit | On-device text recognition where needed |
| Navigation Compose | App navigation |
| Material 3 | UI components and design |

*Libraries and integrations may evolve during development.*

# 🏗️ Architecture

Foliora follows **MVVM with Clean Architecture** to keep the codebase maintainable, testable, and scalable.

```text
com.example.pdfreader
│
├── app
│   ├── MainActivity.kt
│   └── FolioraApp.kt
│
├── core
│   ├── common
│   ├── designsystem
│   ├── navigation
│   └── utils
│
├── data
│   ├── local
│   │   ├── database
│   │   ├── dao
│   │   └── datastore
│   │
│   ├── repository
│   └── mapper
│
├── domain
│   ├── model
│   ├── repository
│   └── usecase
│
├── feature
│   ├── splash
│   ├── onboarding
│   ├── authentication
│   ├── home
│   ├── library
│   ├── addbook
│   ├── reader
│   ├── aiassistant
│   ├── voicereader
│   └── profile
│
└── di
    └── AppModule.kt
```

This is the intended architectural organization; the actual package structure may change as implementation progresses.

# 📂 Project Structure

```text
pdfreader/
│
├── app/
│
├── screenshots/
│   ├── splash-screen.jpg
│   ├── onboarding-1.jpg
│   ├── onboarding-2.jpg
│   ├── onboarding-3.jpg
│   ├── login-screen.jpg
│   ├── home-screen-1.jpg
│   ├── addBook-Screen.jpg
│   ├── home-screen-2.jpg
│   ├── library-screen.jpg
│   ├── profile-screen-1.jpg
│   ├── profile-screen-2.jpg
│   ├── reader-screen-1.jpg
│   ├── reader-screen-2.jpg
│   ├── reader-screen-3.jpg
│   ├── reader-screen-4.jpg
│   └── reader-screen-5.jpg
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

# 🚀 Development Journey

Foliora is being developed step by step, starting with the visual experience and gradually moving toward complete PDF reading and AI functionality.

### Phase 1 — UI & App Foundation

- [x] Splash screen design
- [x] Onboarding screen designs
- [x] Login screen design
- [x] Home screen designs
- [x] Add Book screen design
- [x] Library screen design
- [x] PDF Reader screen designs
- [x] Profile screen designs
- [ ] Implement complete UI in Jetpack Compose
- [ ] Set up navigation architecture

### Phase 2 — PDF Library & Reading

- [ ] Import PDF files from device storage
- [ ] Display imported books in the library
- [ ] Extract PDF metadata
- [ ] Render PDF pages
- [ ] Implement page navigation
- [ ] Save reading progress
- [ ] Add bookmarks
- [ ] Add search functionality

### Phase 3 — Voice Reading

- [ ] Extract readable text from PDFs
- [ ] Integrate Android TextToSpeech
- [ ] Implement sentence-by-sentence reading
- [ ] Highlight currently spoken sentences
- [ ] Add speech speed controls
- [ ] Add play, pause, and resume
- [ ] Explore offline voice support

### Phase 4 — AI Reading Assistant

- [ ] Integrate an on-device AI model
- [ ] Explain selected text
- [ ] Summarize pages
- [ ] Summarize chapters
- [ ] Ask questions about books
- [ ] Generate quizzes
- [ ] Add multilingual explanations
- [ ] Optimize AI inference for supported devices

### Phase 5 — Performance & Release

- [ ] Improve PDF rendering performance
- [ ] Optimize memory usage
- [ ] Handle large PDF documents
- [ ] Add error handling
- [ ] Write unit and UI tests
- [ ] Test on different Android devices
- [ ] Prepare release build

# ⚙️ Getting Started

Follow these steps to run Foliora locally.

### Prerequisites

- Android Studio
- Android SDK
- Kotlin
- JDK compatible with the project's Gradle configuration
- Android device or emulator

### Clone the Repository

```bash
git clone https://github.com/RAHUL-Android-Developer/Foliora.git
```

### Open the Project

1. Open Android Studio.
2. Select **Open**.
3. Choose the cloned `Foliora` directory.
4. Wait for Gradle sync to finish.
5. Run the `app` configuration on an Android device or emulator.

# 🔐 Privacy & Offline-First Approach

Privacy and accessibility are important goals for Foliora.

- Imported PDF files should remain under the user's control.
- Local reading features should work without requiring an account.
- Explore on-device AI processing to reduce dependence on cloud APIs.
- Use locally available text-to-speech voices where possible.
- Avoid uploading personal documents without the user's knowledge and consent.

Some AI capabilities may require a compatible downloaded model and sufficient device resources. Offline availability depends on the feature, model, and installed device components.

# 🎯 Project Goals

The long-term vision of Foliora is to build a complete digital reading companion.

- Make PDF reading more immersive.
- Help users understand difficult topics.
- Make books accessible through voice reading.
- Support learning in multiple languages.
- Provide useful AI assistance without requiring expensive subscriptions.
- Keep the reading experience simple, fast, and user-friendly.

# 🤝 Contributing

Contributions, suggestions, and feedback are welcome.

If you want to contribute:

1. Fork the repository.
2. Create a feature branch.
3. Make your changes.
4. Commit your changes.
5. Open a Pull Request.

```bash
git checkout -b feature/your-feature-name

git add .

git commit -m "feat: add your feature"

git push origin feature/your-feature-name
```

# 📄 License

This project is currently under development. A license will be added when the project is ready for public distribution.

# 👨‍💻 Developer

**Rahul Kumar**

Android Developer | Kotlin | Jetpack Compose

- GitHub: [RAHUL-Android-Developer](https://github.com/RAHUL-Android-Developer)
- Project: [Foliora](https://github.com/RAHUL-Android-Developer/Foliora)

---

<p align="center">
  <b>Foliora — Every Book Has a Story. Make Every Reading Smarter.</b>
</p>

<p align="center">
  Made with ❤️ using Kotlin and Jetpack Compose.
</p>
