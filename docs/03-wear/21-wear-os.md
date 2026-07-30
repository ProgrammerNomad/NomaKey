> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 21 - Wear OS Product Overview

## Philosophy

Wear is **another authenticator**, not a phone mirror.

| Principle | Detail |
|-----------|--------|
| Offline | OTP without phone nearby |
| Local generation | TOTP computed on watch CPU |
| Minimal UI | Swipe between accounts |
| Battery conscious | 1Hz timer max |

## User Story

> I left my phone in the car. My watch still shows GitHub OTP.

## Architecture

- Module: `:watch`
- Entry: `watch/.../MainActivity.kt`
- UI: `WatchOtpScreen.kt`
- Sync: `WatchSyncService.kt`

## Restore

Re-pair watch → sync from phone. No standalone watch backup - **Planned** discussion in [42-watch-recovery](42-watch-recovery.md).

## Parity Rule (DDD)

Any phone feature affecting accounts must document watch impact or "N/A".
