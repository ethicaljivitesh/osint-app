# OSINT APP – Cyber Cell Department

Android app (Java + XML, no third-party libraries). Each button opens the OSINT
resource in the phone's browser. Internet is required; the app shows a message if offline.

* minSdk 28 (Android 9) → works on Android 9 … 17
* targetSdk 36 (raise to 37 when your SDK has the Android 17 platform)
* Package: in.cybercell.osintapp   App name: OSINT APP   Icon: shield + magnifier (adaptive)

## Build the APK

### Option A – Android Studio (easiest)
1. Install Android Studio. File → Open → select this folder. Let Gradle sync.
2. Build → Build Bundle(s) / APK(s) → Build APK(s).
3. APK: app/build/outputs/apk/debug/app-debug.apk

### Option B – command line (needs JDK 17+ and Android SDK)
    export ANDROID_HOME=/path/to/Android/sdk
    gradle assembleRelease      # or assembleDebug (Gradle 8.14+; Android Studio also creates a wrapper for you)
APK: app/build/outputs/apk/release/app-release.apk

Copy the APK to the phone and install (allow "Install unknown apps").
For official distribution, sign with your own keystore (see app/build.gradle).

## Automatic APK download (GitHub, no Android Studio needed)
1. Create a free GitHub repository and upload all files in this folder (keep the .github folder).
2. Open the repository's Actions tab -> "Build OSINT APP APK" -> Run workflow
   (it also runs automatically on every push).
3. After about 3 minutes, open the finished run and download "OSINT-APP-apk" from Artifacts.
   Unzip it to get OSINT-APP.apk and install it on the phone.
