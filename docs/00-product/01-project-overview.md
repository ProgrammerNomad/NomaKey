> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 01 - Project Overview

## Purpose

**What is NomaKey?** An **Identity Security Hub** - V1 ships as an offline-first TOTP/HOTP authenticator for Android and Wear OS. Architecture must support passkeys, security keys, and enterprise profiles without rebranding.

## Vision

Not "another authenticator."

| Pillar | Description |
|--------|-------------|
| Offline-first | OTP generated locally; no server |
| Privacy-first | Zero telemetry; no custom cloud |
| Watch-first | Wear OS is an independent authenticator |
| No vendor lock-in | RFC 6238/4226; export/import |
| Material 3 | Modern Compose UI; adaptive layouts |
| Open architecture | Multi-module; documented ADRs |
| Zero telemetry | No analytics SDKs |

## Mission

> NomaKey enables secure two-factor authentication on Android phones and Wear OS devices without relying on proprietary cloud services, while providing seamless recovery through secure local storage and Android's built-in backup ecosystem.

## Goals

### Functional
- Generate TOTP/HOTP - **Implemented** (`TotpGenerator`, `HotpGenerator`)
- Import Google Authenticator, Aegis, otpauth - **Partial** (`AuthenticatorImportParser`)
- Export securely - **Partial** (JSON via `BackupManager`)
- Phone + Watch independent operation - **Partial** (`WatchSyncManager`)
- Device awareness dashboard - **Planned** ([68-device-awareness](68-device-awareness.md))

### Non-functional
- Cold start <300ms
- OTP generation <1ms
- Crash-free sessions >99.5%
- Battery <1%/day

## Target Users

| Persona | Needs |
|---------|--------|
| Normal user | ~5 accounts; simplicity |
| Developer | 100+ accounts; GitHub, AWS, Azure |
| Business owner | Banking, Stripe, cloud consoles |
| Traveler | Offline; watch without phone |

## Platforms

| Platform | Status |
|----------|--------|
| Android Phone | **Implemented** |
| Wear OS | **Implemented** (partial UI) |
| Tablet | **Planned** |
| Desktop | **Planned** ([56-desktop-app](../08-future/56-desktop-app.md)) |

## Standards

- TOTP RFC 6238 - SHA-1/256/512; 6/8 digits; 30/60s
- HOTP RFC 4226
- `otpauth://` URI scheme

## Key Features

| Feature | Status |
|---------|--------|
| QR Scan | Partial - `QrScanner.kt` |
| Manual Entry | Implemented - `AddAccountScreen` |
| Watch Sync | Partial - Wear Data Layer |
| Encrypted Storage | Implemented - Keystore + EncryptedSharedPreferences |
| Security Health | Planned - doc 18 |
| Device Awareness | Planned - doc 68 |

## Out of Scope (V1)

SMS OTP, password manager, push MFA, cloud OTP generation, custom NomaKey servers, browser extension.

## Identity Security Hub (Future)

| Capability | Doc |
|------------|-----|
| Passkeys (FIDO2) | [28-roadmap](../08-future/28-roadmap.md) |
| Security keys | 08-future |
| Recovery codes | [15-storage](../05-architecture/15-storage.md) |
| Enterprise profiles | [58-business](../08-future/58-business.md) |

## Code References

- Package: `com.nomakey.authenticator`
- Modules: `:core`, `:phone`, `:watch`
- Account model: `core/.../model/Account.kt`
