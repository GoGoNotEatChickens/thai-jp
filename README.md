# J-Sub Live — Android starter project

Japanese-to-Thai screen OCR/translation overlay prototype.

## Current prototype scope
- User-started Android MediaProjection screen capture (Android displays its system consent prompt).
- Japanese OCR via Google ML Kit Japanese Text Recognition.
- Japanese-to-Thai translation via Google ML Kit Translation (model download may require network access).
- A simple top-of-screen translation overlay.
- GitHub Actions workflow to build a debug APK.

## Open and build
1. Open this folder in Android Studio (JDK 17; Android SDK 35).
2. Allow Gradle sync to download dependencies.
3. Run on a physical Android device.
4. Grant "Display over other apps" and the system screen-capture permission.
5. Tap "เริ่มแปลหน้าจอ".

Or push the project to a GitHub repository and run the `Build J-Sub Live APK` workflow. The debug APK will be available as a workflow artifact.

## Important prototype limitations
- This is a starter prototype, not a release-ready APK. It has not been built or tested on a device in this environment.
- The current change detector compares the full OCR text, so a changed line can cause the whole detected text block to be translated again.
- The overlay currently shows translated text in a single top panel; it does not yet align Thai text to each Japanese text region.
- Screen capture requires explicit Android user consent. Some apps mark their content secure and Android will block capture. Protected video surfaces may therefore appear blank.
- Android 14+ may require additional foreground-service lifecycle handling and notification permission UX before distribution. Test against the exact target Android versions.
- Before public release, add a persistent stop control, lifecycle/error handling, orientation and density handling, rate limiting, privacy disclosure, and signed release configuration.
