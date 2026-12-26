# PMRS Android App

This Android WebView app opens the existing PMRS website:
https://postal-management-revenue-system.vercel.app/

## Build an APK with GitHub Actions
1. Upload the contents of this folder to the root of your GitHub repository (not the ZIP file itself).
2. Commit the files to the `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build PMRS Android APK** and click **Run workflow** (or wait for the push build).
5. Open the completed workflow run and download the `PMRS-Android-APK` artifact.
6. Extract the downloaded artifact ZIP to get `app-debug.apk` and install it on your Android phone.

The website remains hosted on Vercel. GitHub is used only to compile the APK.
