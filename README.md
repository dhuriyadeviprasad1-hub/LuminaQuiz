# 🧠 LuminaQuiz

LuminaQuiz is a modern Android quiz application developed using **Kotlin** and **Material Design 3** as part of a BCA Summer Training Project. The app combines an engaging user experience, dynamic quiz generation, interactive audio, local data persistence, and detailed performance analytics to create a complete learning and assessment platform.

---

## ✨ Features

### 🎬 Interactive Splash Experience

* High-definition video splash screen
* Smooth transition into the application
* Modern branding and immersive first impression

### 📚 Multiple Quiz Categories

Choose from eight knowledge domains:

* 🌍 General Knowledge
* 🔬 Science
* ⚽ Sports
* 💻 Technology
* 📜 History (New!)
* 📐 Mathematics (New!)
* 🎮 Anime & Gaming (New!)
* 🎬 Movies & Entertainment (New!)

### 🧠 Smart Quiz Engine

* Randomized question selection
* 200+ total questions across all categories
* Customizable quiz length (5, 10, or 20 questions)
* Different experience on every attempt
* Category-based filtering

### 📊 Detailed Performance Analysis

* Final score calculation
* Accuracy percentage
* Correct answer count
* Wrong answer count
* Detailed question-by-question review

### 📝 User Feedback System

* Dedicated feedback screen
* Star rating system (1-5 stars)
* Feature preference selection
* Suggestion box for user improvements
* Real-time synchronization with cloud storage

### 💾 Local Data Persistence

* Saves quiz history locally
* Stores:

  * User name
  * Category
  * Score
  * Percentage
  * Date & Time
* Persistent high-score tracking

### 🗑️ Data Management

* Delete all saved quiz records
* Clear complete local history
* Reset stored progress instantly

### 🎵 Interactive Audio System

* Background ambient music
* Button click sound effects
* Global sound toggle
* Mute/Unmute support across activities

### 🎨 Modern User Interface

* Material Design 3 components
* Edge-to-Edge layout support
* MaterialCardViews
* Custom drawable assets
* Responsive layouts
* Smooth navigation flow

### 🌐 Developer & Social Integration

* About screen
* Developer information
* Clickable GitHub profile link
* Clickable LinkedIn profile link

### 🛠️ Application Monitoring

* Real-time crash reporting
* User interaction analytics
* Automated stability tracking

### ❓ Built-in Help System

* User instructions
* Gameplay guidance
* Navigation help

---

## 🔥 Firebase Integration

### Firebase Crashlytics
Firebase Crashlytics is integrated for real-time crash reporting and stability monitoring. Unexpected crashes, fatal exceptions, and runtime issues are automatically collected and reported to the Firebase Console. This helps improve application reliability and debugging by providing detailed stack traces and device information for every crash.

### Firebase Realtime Database
The application utilizes Firebase Realtime Database to manage and store user feedback. Feedback data, including user emails, ratings, preferred features, and suggestions, is synchronized and stored in a structured format in the cloud. This allows for seamless collection of user insights and application improvement based on real-world usage.

### Firebase Analytics
Firebase Analytics is implemented to track user interactions and key events throughout the application. It monitors events such as quiz starts, quiz completions, and category selections. This data provides valuable insights into user behavior and helps in understanding which features and categories are most popular.

---

## 📱 Screenshots

### 🏠 Home Screen

![Home Screen](screenshots/Screenshot_20260604_154942_LuminaQuiz.jpg)

### 📚 Category Selection

![Category Selection](screenshots/Screenshot_20260604_155004_LuminaQuiz.jpg)

### ℹ️ About App

![About App](screenshots/Screenshot_20260604_155425_LuminaQuiz.jpg)

### ❓ Quiz Question Screen 1

![Question Screen 1](screenshots/Screenshot_20260604_155059_LuminaQuiz.jpg)

### ❓ Quiz Question Screen 2

![Question Screen 2](screenshots/Screenshot_20260604_155325_LuminaQuiz.jpg)

### ✅ Correct Answer Feedback

![Correct Answer Feedback](screenshots/Screenshot_20260604_155400_LuminaQuiz.jpg)

### 🏆 Result Screen

![Result Screen](screenshots/Screenshot_20260604_155344_LuminaQuiz.jpg)

### 📜 Quiz History

![Quiz History](screenshots/Screenshot_20260604_155408_LuminaQuiz.jpg)

---

## 📱 Screens & Functionality

### 🚀 SplashActivity

* Video-based splash screen
* App branding display
* Automatic navigation to Home Screen

### 🏠 MainActivity (Home Screen)

* User name entry
* Start quiz
* Sound toggle
* Access quiz history
* Open About section
* Open Help section

### 📚 MainActivity2 (Category Selection)

* Select quiz category
* Select number of questions (5, 10, or 20)
* Modern card-based category interface
* Category-specific quiz generation

### ❓ MainActivity3 (Quiz Screen)

* Dynamic question loading
* Multiple-choice answers
* Progress tracking
* Score calculation logic
* Randomized quiz sessions based on selected length

### 🏆 MainActivity4 (Result Summary)

* Final score display
* Percentage calculation
* Correct/Wrong answer statistics

### 🔍 MainActivity5 (Question Review)

* Detailed answer analysis
* User answer comparison
* Correct answer display
* Save result option

### 📜 MainActivity6 (History & Records)

* Displays previous quiz attempts
* Chronological record list
* Local data management
* Delete all records functionality

### ℹ️ MainActivity7 (About App)

* Project information
* Developer profile
* GitHub integration
* LinkedIn integration
* Access to Feedback section

### ❓ MainActivity8 (Help & Instructions)

* Gameplay instructions
* Feature explanations
* User guidance

### 📝 FeedbackActivity (Feedback Screen)

* User email input
* Interactive star rating
* Feature preference selection
* Suggestion submission
* Automated cloud synchronization

---

## 🛠️ Technical Implementation

### Architecture

LuminaQuiz follows an Activity-based Android architecture with dedicated classes for quiz management, media control, data persistence, and cloud synchronization.

### Core Components

#### 🔥 Firebase Services

* **Crashlytics**: Automated crash reporting and logging.
* **Realtime Database**: Persistent cloud storage for user feedback.
* **Analytics**: Tracking of user behavior and quiz events.

#### 🧠 QuestionBank.kt

Responsible for:

* Storing all quiz questions (200+ repository)
* Category filtering (including 4 new categories)
* Question randomization and custom count handling
* Supplying quiz data

#### 📄 Question.kt

Data model representing:

* Question text
* Multiple-choice options
* Correct answer
* Category mapping

#### 🎵 MusicManager.kt

Handles:

* Global music playback
* Looping background audio
* Sound state persistence
* Mute/Unmute functionality

#### 💾 SharedPreferences

Used for storing:

* Quiz history
* User records
* High scores
* Sound preferences

#### 🎬 Media Components

* VideoView
* MediaPlayer
* Audio resources
* Interactive sound effects

#### 🎨 Material Design 3

Extensive usage of:

* MaterialCardView
* MaterialButton & ToggleGroup
* TextInputLayout
* Edge-to-Edge layouts

---

## 📂 Project Structure

```text
com.allenhouse.luminaquiz
│
├── 🚀 SplashActivity      -> Video splash experience
├── 🏠 MainActivity        -> Home screen
├── 📚 MainActivity2       -> Category selection & count
├── ❓ MainActivity3       -> Quiz engine
├── 🏆 MainActivity4       -> Result summary
├── 🔍 MainActivity5       -> Question review
├── 📜 MainActivity6       -> History & data management
├── ℹ️ MainActivity7       -> About application
├── ❓ MainActivity8       -> Help & instructions
├── 📝 FeedbackActivity    -> User feedback system
│
├── 🧠 QuestionBank        -> Question repository
├── 📄 Question            -> Data model
└── 🎵 MusicManager        -> Audio controller
```

---

## 🛠️ Built With

* Kotlin
* Android Studio
* Android SDK
* Firebase Realtime Database
* Firebase Crashlytics
* Firebase Analytics
* XML Layouts
* AndroidX Libraries
* Material Design 3
* SharedPreferences
* MediaPlayer
* VideoView

---

## 🚀 Installation

### Prerequisites

* Android Studio Hedgehog or newer
* Android SDK 34+
* Gradle support enabled
* `google-services.json` (for Firebase functionality)

### Steps

1. Clone the repository

```bash
git clone <https://github.com/dhuriyadeviprasad1-hub/LuminaQuiz>
```

2. Open the project in Android Studio

3. Sync Gradle files

4. Build the project

5. Run on:

  * Android Emulator
  * Physical Android Device (API 24+)

---

## 🎓 Learning Outcomes

This project demonstrates:

### Kotlin Development

* Object-Oriented Programming
* Collection handling
* Activity lifecycle management
* Data modeling

### Android Development

* Activity navigation
* Intent communication
* SharedPreferences persistence
* Media integration

### Cloud & Backend Integration

* Firebase Realtime Database implementation
* Automated crash reporting with Crashlytics
* Event-driven analytics tracking

### UI/UX Design

* Material Design 3
* Responsive layouts
* Custom drawables
* Edge-to-Edge interfaces

### Data Management

* Local storage
* History tracking
* State persistence
* Cloud synchronization

### Media Handling

* Background music
* Video splash screens
* Interactive audio feedback

---

## 🔮 Future Improvements

Potential future enhancements:

* Online leaderboard system
* User authentication (Firebase Auth)
* Dark/Light theme switching
* Difficulty levels
* Achievement badges
* Additional quiz categories
* Cloud synchronization
* Multiplayer quiz mode

---

## 👤 Author

**Devi Prasad Dhuriya**

Developed as part of the **BCA Summer Training Project** at **AllenHouse Business School**.

## Download APK

[📥 Download LuminaQuiz APK](apk/LuminaQuiz-v1.0.apk)

### Connect With Me

* GitHub <https://github.com/dhuriyadeviprasad1-hub>
* LinkedIn <https://www.linkedin.com/in/devi-prasad-dhuriya-12aa273b1/>

---

⭐ If you like this project, consider giving it a star on GitHub!
