# SKT AI Music Android Project

## Khmer setup guide

Project នេះជា Android app សម្រាប់ SKT AI Music។ វាមាន៖
- បង្ហាញប្រភេទបទចម្រៀងខ្មែរ និងអង់គ្លេស
- ប្តូរភាសា ខ្មែរ / English
- Favorite list
- បើក YouTube channel ផ្លូវការ
- Google AdMob banner

### របៀប Upload ទៅ GitHub
1. Extract ZIP នេះលើកុំព្យូទ័រ។
2. បើក GitHub repository `SKT-AI-Music`។
3. Upload ឯកសារ និង folder ទាំងអស់នៅក្នុង ZIP ទៅ repository root (កុំ Upload ZIP ជាឯកសារតែមួយ)។
4. ពិនិត្យថា GitHub root បង្ហាញ `app` folder, `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`, និង `codemagic.yaml`។
5. Commit changes។

### Build APK with Codemagic
1. Open the app in Codemagic.
2. Click Start new build.
3. Select branch `main`.
4. Select workflow `SKT AI Music - Android APK`.
5. Start build and wait for completion.
6. Download the APK from Artifacts when the build succeeds.

## AdMob safety
- Debug APK uses Google's official test banner ad unit.
- Release build uses the production banner ad unit configured for this project.
- Never click your own live ads. Before publishing, complete AdMob app setup, privacy policy, consent requirements, and Google Play policy checks.
- This project opens the official YouTube channel; it does not download or host copyrighted music.

## English
This is a native Kotlin + Jetpack Compose Android project. The Codemagic workflow builds a debug APK using Gradle 8.9. The project root must contain the `app/` directory and Gradle build files.
