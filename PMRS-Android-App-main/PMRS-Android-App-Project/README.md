# PMRS Android App

This Android WebView app opens the existing PMRS website:
https://postal-management-revenue-system.vercel.app/

## Branding update
- Uses the supplied Ministry of Posts & Telecommunications seal as the Android launcher icon.
- Shows a Ministry-branded PMRS opening screen while the website loads.
- Keeps the existing website URL and WebView/Supabase-backed website workflow unchanged.

## Build an APK
The GitHub Actions workflow at `.github/workflows/build-apk.yml` builds a debug APK when manually run or when changes are pushed to `main`.
