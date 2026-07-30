> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 66 - Time Integrity

## Problem

TOTP requires accurate time. Manual clock changes cause silent OTP failures.

## Detection

`TimeDriftChecker.kt` - compares device time vs trusted estimate - **Partial**.

## Conditions Checked

| Check | Status |
|-------|--------|
| Auto time disabled | **Partial** |
| Timezone mismatch | **Planned** |
| Large drift (>30s) | **Partial** |
| Manual clock change | **Planned** |

## UX

- Home banner: "Device time may be incorrect"
- Tap → system Date & Time settings
- Dismiss until time fixed - **Planned**

## Watch

Same check on watch launch - **Planned**.

## No NTP Phone Home

Use system time APIs only; optional SNTP verify - **Planned** for drift only.
