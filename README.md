# ForgeAPK Web App

Package a website folder as an installable Android APK using a small native Android WebView app and GitHub Actions.

## Add your website

1. Open the [`upload/` folder](https://github.com/escabillaconandoyle-ui/forgeapk.webapp-v1.0.0-android-apk-project/tree/main/upload).
2. Choose **Add file → Upload files** and upload your website files, including its `index.html`. Keep images, CSS, and JavaScript in their folders. You can upload a ZIP, but extract it first so `index.html` is directly inside `upload/`.
3. Commit the upload to `main`. The **Build APK** workflow will package the site and build a debug APK.
4. Open the repository's **Actions** tab, select the latest **Build APK** run, and download the `forgeapk-debug-apk` artifact. Extract the downloaded ZIP to get the APK.

The starter `upload/index.html` is only a placeholder; replace it with your own website. The APK is debug-signed for testing and is not a Play Store release build.

## Project layout

- `upload/` — website files to package
- `app/` — Android WebView application
- `.github/workflows/build-apk.yml` — builds the APK on pushes to `main` and on manual runs
