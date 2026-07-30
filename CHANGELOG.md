# Changelog

All notable changes to NomaKey will be documented in this file.

## [Unreleased]

### Added
- Noma design system: theme tokens, 10 `Noma*` Compose components
- Phone screens: onboarding, scanner preview, import preview/summary, export selection/QR, backup/restore, security health, devices, about/diagnostics
- Wear UI: horizontal pager, tap-to-copy, wear theme tokens and components

### Changed
- Home, settings, add account, lock, and detail screens aligned with v4 screen specs
- Navigation expanded to 15 routes; settings hub pattern
- Wear `WatchOtpScreen` refactored per docs (pager, haptics, empty state)

### Documentation
- DDD workflow updated: Docs → Compose → Test (no Figma gate)

## [1.0.0] - 2026-07-30

### Added
- Phone app with account list, live TOTP/HOTP display, search, swipe-to-delete
- QR scanning and manual account entry with `otpauth://` parsing
- Import from Google Authenticator migration URIs and Aegis JSON
- Encrypted local storage with schema versioning
- App lock (PIN + biometrics), screenshot blocking, clipboard auto-clear
- Settings with backup status, encrypted export/import
- Wear OS module with independent OTP display and phone sync
- Core unit tests (RFC TOTP/HOTP vectors) and CI pipeline
