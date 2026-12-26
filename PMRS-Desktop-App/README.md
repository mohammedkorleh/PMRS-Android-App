# PMRS Windows Desktop App

This project packages the existing live PMRS website as an installable Windows desktop application.

- Website: https://postal-management-revenue-system.vercel.app/
- Product name: PMRS
- Windows installer: NSIS `.exe` (64-bit)
- App icon: supplied Ministry of Posts & Telecommunications seal
- Desktop and Start Menu shortcuts are created by the installer.

## Build locally

Requires Node.js 20 or newer.

```bash
npm install
npm run dist
```

The installer is created in `dist/`.

## Build with GitHub Actions

The workflow `.github/workflows/build-windows-desktop.yml` builds the installer on GitHub's Windows runner and uploads it as the `PMRS-Windows-Installer` artifact.

This is a website-wrapping desktop app: it opens the existing live PMRS site, so the website's existing authentication, roles, permissions and Supabase-backed data remain the source of truth. An internet connection is required. It does not create a separate database.
