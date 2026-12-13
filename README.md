# Tramadol Tools - Android starter project

This is a native Android Studio project for the first standalone UI version.
- Code field and clipboard paste button work locally.
- Check button is a placeholder; it does not validate codes yet.
- API integration is intentionally not included until you provide the API endpoint/specification.
- Contact button opens Android's share chooser; replace with the developer's real Telegram username/link when known.

## Build APK
1. Open this folder in Android Studio.
2. Allow Gradle sync and install the Android SDK platform 35 if prompted.
3. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Android Studio will show the generated APK location.

Do not put Telegram bot tokens or API secrets inside the APK. Use a backend for secrets.
