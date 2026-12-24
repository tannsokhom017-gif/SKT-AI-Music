# SKT AI Music – Android + AdMob starter

## Included
- Kotlin + Jetpack Compose Android app
- Khmer / English toggle
- Khmer and English music category filters
- Favorites (temporary in-memory; reset when app closes)
- Opens the official SKT AI Music YouTube channel
- Google AdMob banner using Google's official TEST banner unit

## Important before release
This project uses Google's sample AdMob App ID and TEST banner ad unit. They do not earn money.
Never click your own ads. Do not ask users to click ads. Keep test ads enabled while testing.
To earn from ads, create/verify your own AdMob account, register this app, create a banner ad unit,
and replace BOTH IDs in the project:
1. App ID in `app/src/main/AndroidManifest.xml`
2. Banner unit ID in `MainActivity.kt` (`TEST_BANNER_ID`)

Google may require app review / app-ads.txt / privacy disclosures and consent configuration
depending on your app, traffic, region and applicable policies. Revenue is not guaranteed.

## Build (requires a computer)
1. Install Android Studio on Windows/Mac/Linux.
2. Open this project folder (`SKTAIMusicAdMob`) in Android Studio.
3. Let Gradle sync and install the Android SDK Platform 35 if prompted.
4. Connect an Android phone with USB debugging enabled, or start an emulator.
5. Press Run. The app should open and show TEST banner ads.
6. To make an APK: Build > Build Bundle(s) / APK(s) > Build APK(s).
7. The debug APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Install APK on Android
Transfer `app-debug.apk` to the phone, open it, and allow installation from that file manager
if Android asks. This is a debug/test build, not a Play Store release build.

## Set up AdMob
1. Go to https://admob.google.com/ and sign in.
2. Add an Android app named `SKT AI Music` (you can select not yet published).
3. Create a Banner ad unit.
4. Copy the AdMob App ID (contains `~`) into AndroidManifest.xml.
5. Copy the Banner ad unit ID (contains `/`) into `TEST_BANNER_ID`.
6. Rebuild and test carefully. Use test IDs during development; use your own IDs only after
   the app is correctly configured and ready for compliant release.

## Project settings
- Application ID: `com.skt.aimusic`
- Minimum Android: 7.0 (API 24)
- Compile / target SDK: 35
- Kotlin: 2.0.21
- Google Mobile Ads SDK: 24.0.0

## Music content
This starter links to the SKT AI Music YouTube channel. It does not download or host audio.
Add only music you own or are authorized to distribute. Do not embed other people's copyrighted
audio without permission.
