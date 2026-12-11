# Tfa3al Assistant (Android source)

This is a small companion app for Android. It opens Tfa3al and a TikTok profile from a manually entered username, then reminds the user to return and confirm the task.

## Important limits
- It does not automatically follow accounts, like, comment, or submit task confirmations.
- It does not bypass CAPTCHA, platform limits, or website verification.
- No TikTok password is requested or stored.

## Build the APK using only your phone
1. Create a GitHub account if needed.
2. In GitHub, create a new empty repository named `Tfa3alAssistant`.
3. Upload the contents of this ZIP to the repository (make sure `.github/workflows/build-apk.yml` is included).
4. Open the repository's **Actions** tab.
5. Select **Build Tfa3al Assistant APK** and press **Run workflow** (or wait for the upload-triggered build).
6. When it finishes, open the run, scroll to **Artifacts**, and download `Tfa3alAssistant-debug-apk`.
7. Extract the artifact ZIP; install `app-debug.apk`. Android may ask you to allow installs from that browser/files app.

## Build note
The workflow uses the Gradle command available on the runner if a Gradle wrapper is not present. For a production release, use a signed release build and review Android's current target SDK requirements.
