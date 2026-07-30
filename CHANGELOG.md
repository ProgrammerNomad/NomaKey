# Changelog

All notable changes to NomaKey will be documented in this file.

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
