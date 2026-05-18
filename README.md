# NammaMistri - Construction Assistant App

## How to Build & Run in Android Studio

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17 (bundled with Android Studio)
- Android SDK API 34
- A physical Android device (API 24+) or emulator

### Steps

1. **Open the project**
   - Launch Android Studio
   - Click `File → Open`
   - Navigate to and select the `NammaMistri` folder
   - Click **OK**

2. **Wait for Gradle sync**
   - Android Studio will automatically download all dependencies
   - This may take 2–5 minutes on first open (requires internet)
   - You'll see "Gradle sync finished" in the bottom status bar

3. **Run the app**
   - Connect your Android phone via USB (enable USB Debugging in Developer Options)
   - OR create an emulator: `Tools → Device Manager → Create Device`
   - Click the green ▶ **Run** button (or press `Shift+F10`)
   - Select your device and click **OK**

### If Gradle sync fails
- Go to `File → Settings → Build, Execution, Deployment → Gradle`
- Set Gradle JDK to the bundled JDK (usually `jbr-17`)
- Click `File → Sync Project with Gradle Files`

---

## App Features

| Feature | Description |
|---|---|
| 🧱 Calculator | Enter L×W×H → get bricks, cement, sand estimates |
| 👷 Labor Diary | Add workers, track attendance, calculate wages & balance |
| 📸 Site Photos | Capture or upload photos, organize by category |
| 💰 Rates | View and edit local material prices |

## Project Structure

```
app/src/main/
├── java/com/nammamistri/
│   ├── MainActivity.java          ← Bottom nav host
│   ├── calculator/                ← Material estimator
│   ├── labor/                     ← Worker & wage management
│   ├── photos/                    ← Site photo gallery
│   ├── rates/                     ← Material price editor
│   └── database/                  ← Room DB (entities + DAOs)
└── res/
    ├── layout/                    ← All XML layouts
    ├── drawable/                  ← Vector icons & backgrounds
    ├── values/                    ← Colors, strings, themes
    └── menu/                      ← Navigation menus
```
