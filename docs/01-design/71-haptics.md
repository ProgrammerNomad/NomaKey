> Status: Reviewed
> Implementation: Planned
> Last aligned with code: v1.0.0

---

# 71 - Haptic Feedback

Premium feel through selective vibration. **Never** haptic on every OTP tick.

## Global Rules

- Respect system haptic settings
- No haptic if reduce motion / accessibility haptic disabled
- Pair with visual feedback always (haptic alone is insufficient)

## Event Matrix

| Event | Haptic | Constant |
|-------|--------|----------|
| QR scanned successfully | Light confirm | `CONFIRM` |
| Account added | Medium success | `CONFIRM` |
| Account deleted (confirmed) | Heavy once | `LONG_PRESS` |
| Export complete | Light confirm | `CONFIRM` |
| Import complete | Light confirm | `CONFIRM` |
| Error (invalid QR) | Reject pattern | `REJECT` |
| Watch sync complete | Light confirm | `CONFIRM` |
| Biometric success | System default | Platform |
| Biometric failure | Reject | `REJECT` |
| Undo snackbar action | Light tick | `CLOCK_TICK` |
| Copy OTP | Optional light | `CONTEXT_CLICK` (off by default) |

## Wear OS

- Use `HapticFeedbackConstants` on watch for sync complete and errors
- No haptic on countdown ticks

## Settings (Planned)

Settings → Accessibility → Haptic feedback (default on for confirm/reject only)

## References

- [69-motion-system.md](69-motion-system.md)
- [72-sound-guidelines.md](72-sound-guidelines.md)
