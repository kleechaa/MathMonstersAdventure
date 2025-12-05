# Math Monsters Adventure 🐉🎮

An educational Android game for children aged 4-10, teaching math skills through fun mini-games and adventures.

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/platform-Android-green.svg)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/kotlin-1.9.20-purple.svg)](https://kotlinlang.org/)
[![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)](https://android-arsenal.com/api?level=24)

## 📱 Repository

**GitHub:** [https://github.com/kleechaa/MathMonstersAdventure](https://github.com/kleechaa/MathMonstersAdventure)

## 🎯 Features

- **7 Themed Regions**: Count Forest, Shape Canyon, Minus Marsh, Plus Prairie, Times Tower, Logic Lagoon, and Boss Mountain
- **6 Mini-Games**: Number Sorting, Monster Snack Factory, Shape Detective, Times Tower Run, Pattern Pirates, and Treasure Path
- **Adaptive Difficulty**: Automatically adjusts based on player performance
- **Kid-Friendly Design**: Large buttons, colorful graphics, positive feedback
- **Progress Tracking**: Stars, coins, and achievement system
- **Parent Dashboard**: Monitor progress and performance
- **Offline-First**: Works without internet connection
- **Safe for Kids**: No ads, no in-app purchases (free version), no external links

## 🏗️ Architecture

- **Language**: Kotlin
- **UI**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Navigation**: Jetpack Navigation Compose
- **Async**: Kotlin Coroutines + Flow

## 📁 Project Structure

```
app/
├── data/
│   ├── models/              # Data classes (Player, Progress, Metrics, etc.)
│   ├── database/            # Room DAOs and Database
│   └── repository/          # Data repository layer
├── domain/
│   ├── models/              # Business logic models (Questions, etc.)
│   └── usecases/            # Use cases (AdaptiveDifficulty, Progression, QuestionGenerator)
├── ui/
│   ├── screens/             # Compose screens
│   │   └── minigames/       # Mini-game implementations
│   ├── components/          # Reusable UI components
│   ├── viewmodels/          # ViewModels
│   ├── navigation/          # Navigation setup
│   └── theme/               # App theme, colors, typography
└── MainActivity.kt          # Entry point
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK with:
  - Minimum SDK: API 24 (Android 7.0)
  - Target SDK: API 34 (Android 14)

### Clone the Repository

```bash
git clone https://github.com/kleechaa/MathMonstersAdventure.git
cd MathMonstersAdventure
```

### Building the Project

1. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

2. **Sync Gradle files**
   - Android Studio should automatically prompt to sync
   - Or click: `File > Sync Project with Gradle Files`

3. **Build the project**
   ```
   Build > Make Project
   ```
   Or press `Ctrl+F9` (Windows/Linux) or `Cmd+F9` (Mac)

4. **Run on emulator or device**
   - Click the "Run" button or press `Shift+F10`
   - Select an emulator or connected device
   - The app will install and launch automatically

### Running on Physical Device

1. Enable Developer Options on your Android device
2. Enable USB Debugging
3. Connect device via USB
4. Select your device from the device dropdown
5. Click Run

## 🎮 How to Play

1. **Create a Player Profile**: Enter name and age
2. **Choose a Region**: Start with Count Forest (unlocked by default)
3. **Play Levels**: Complete mini-games to earn stars and coins
4. **Unlock New Regions**: Earn enough stars to unlock new adventures
5. **Customize**: Use coins to unlock cosmetic items

## 🎨 Design Highlights

### Adaptive Learning System
- Tracks response time and accuracy
- Adjusts difficulty dynamically (1-3 levels)
- Ensures optimal challenge for each child

### Educational Content
- **Count Forest**: Number recognition, counting (1-50)
- **Shape Canyon**: Geometric shapes, spatial awareness
- **Minus Marsh**: Subtraction (0-100)
- **Plus Prairie**: Addition with carry
- **Times Tower**: Multiplication tables
- **Logic Lagoon**: Patterns and sequences

### Accessibility
- Large touch targets (minimum 72dp)
- High contrast colors
- Dyslexia-friendly typography
- "Calm Mode" option (no timers)
- Voice narration support (framework ready)

## 👨‍👩‍👧 Parent Dashboard

Access the parent dashboard from the home screen to view:
- Progress by skill category
- Accuracy rates
- Time played
- Strengths and areas for improvement
- Completed levels and stars earned

## 🔧 Development

### Key Dependencies

```kotlin
// Jetpack Compose
implementation("androidx.compose:compose-bom:2023.10.01")
implementation("androidx.compose.material3:material3")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.5")

// Room Database
implementation("androidx.room:room-runtime:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

### Adding New Mini-Games

1. Create question model in `domain/models/GameQuestion.kt`
2. Add question generator logic in `QuestionGeneratorUseCase.kt`
3. Create mini-game screen in `ui/screens/minigames/`
4. Add game type to `MiniGameType` enum
5. Integrate into `GameViewModel.kt`

### Database Schema

- **players**: Player profiles (name, age, avatar, stats)
- **player_progress**: Level completion and stars
- **performance_metrics**: Adaptive difficulty tracking
- **cosmetics**: Unlocked items and equipment

## 🎯 Future Enhancements

- [ ] Voice-over narration for all instructions
- [ ] Animated character interactions
- [ ] More mini-game variations (30-60 levels each)
- [ ] Multiplayer challenges
- [ ] Printable worksheets from parent dashboard
- [ ] Cloud save synchronization
- [ ] Additional language support
- [ ] Tablet-optimized layouts

## 📱 Minimum Requirements

- Android 7.0 (API 24) or higher
- 100 MB free storage
- Works on phones and tablets

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 🐛 Known Issues

Check the [Issues](https://github.com/kleechaa/MathMonstersAdventure/issues) page for known bugs and feature requests.

## 📄 License

Educational project - Safe for children. No ads, no tracking, no external links.

See [LICENSE](LICENSE) file for details.

## 📞 Support

- **Issues**: [GitHub Issues](https://github.com/kleechaa/MathMonstersAdventure/issues)
- **Documentation**: Check [CLAUDE.md](CLAUDE.md) for architecture details
- **Quick Reference**: See [QUICK_REFERENCE.md](QUICK_REFERENCE.md)

## 🙏 Acknowledgments

- Design inspired by educational game best practices
- Built with modern Android development tools
- Created with ❤️ for young learners

---

**Made with ❤️ for young learners**

**Repository:** [https://github.com/kleechaa/MathMonstersAdventure](https://github.com/kleechaa/MathMonstersAdventure)
