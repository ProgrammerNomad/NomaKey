> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 38 - Wear Components

## WatchOTPCard

- Large monospace OTP (24sp+)
- Circular countdown ring
- Issuer truncated to one line

## WatchTimerRing

- Sweeping arc for TOTP period
- Red pulse when <5s - **Planned**

## WatchAccountChip

- Small issuer label for list mode

## WatchSyncBadge

- Icon: synced / stale / error

## WatchEmptyState

- "Open NomaKey on phone to sync"

## WatchConfirmDialog

- Full-screen confirm for delete - **Planned**

## Design Tokens

Reuse Noma colors from phone theme where possible; larger touch targets (48dp min).

**Partial** - basic Compose layout in `WatchOtpScreen.kt`.
