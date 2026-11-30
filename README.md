# FeedbackApp

Android multi-screen feedback form that collects personal details, experience, and a rating, then shows a summary. Data is passed between activities with Intent extras (no database or network).

## Features

- Step 1: Personal details (name, email, phone) with validation
- Step 2: Experience (service Spinner, satisfaction RadioGroup, liked CheckBoxes)
- Step 3: Rating and comments (RatingBar, recommend Switch, comments EditText)
- Summary screen showing all collected answers
- Forward Intent extras across screens with `putExtras()`
- "Submit Another Feedback" clears the back stack and restarts from Step 1
- Toast / inline errors when required fields are missing

## Flow

```
MainActivity (Compose)
  → ExperienceActivity (XML Views)
    → RatingActivity (XML Views)
      → SummaryActivity (XML Views)
```

## Tech stack

| Item | Value |
|------|-------|
| Language | Kotlin |
| UI | Mixed: Jetpack Compose (Step 1) + Android Views / XML (Steps 2–3, Summary) |
| Min SDK | 24 |
| Compile / Target SDK | 37 / 36 |
| Libraries | Compose Material3, AppCompat, Material Components, Activity Compose, core-ktx |
| Data passing | Intent extras (no Room, SharedPreferences, or API) |

## Project files

| File | Purpose |
|------|---------|
| `MainActivity.kt` | Step 1: Compose form for name, email, phone; validates then starts ExperienceActivity |
| `ExperienceActivity.kt` | Step 2: Spinner, RadioGroup, CheckBoxes; validates then starts RatingActivity |
| `RatingActivity.kt` | Step 3: RatingBar, SwitchCompat, comments; validates then starts SummaryActivity |
| `SummaryActivity.kt` | Shows all extras; button restarts MainActivity with CLEAR_TOP |
| `ui/theme/` | Compose theme (`Color.kt`, `Theme.kt`, `Type.kt`) |
| `res/layout/activity_main.xml` | Legacy XML layout for Step 1 (UI is Compose in code) |
| `res/layout/activity_experience.xml` | Step 2 layout |
| `res/layout/activity_rating.xml` | Step 3 layout |
| `res/layout/activity_summary.xml` | Summary layout |
| `res/values/strings.xml` | Strings, validation messages, services string-array |
| `AndroidManifest.xml` | Declares all four activities; MainActivity is launcher |
| `.gitignore` | Standard Android ignore rules |
| `README.md` | Project documentation |

## Setup and run

1. Open the project in **Android Studio** (Hedgehog or newer recommended).
2. Let Gradle sync finish (internet required for dependencies).
3. Connect an emulator or device with **API 24+** (minSdk 24).
4. Click **Run** (green play button) or press `Shift+F10`.

## Push to GitHub

```bash
cd /path/to/FeedbackApp
git init
git add .
git commit -m "Initial commit: FeedbackApp multi-screen feedback form"
git branch -M main
git remote add origin https://github.com/<your-username>/FeedbackApp.git
git push -u origin main
```

Replace `<your-username>` with your GitHub username (or use an SSH remote if you prefer).
