> Status: Draft
> Implementation: Planned (V2+)

---

# 75 - Widgets

Future surfaces beyond in-app UI.

## Android Home Screen Widget

| Property | Value |
|----------|-------|
| Sizes | 2×2 (single OTP), 4×2 (favorite + 2) |
| Update | Every TOTP period; `AlarmManager` exact - battery aware |
| Tap | Open app to account |
| Secrets | Decrypt on demand; clear from memory after render |

**Status: Planned**

## Wear Tile

| Property | Value |
|----------|-------|
| Content | Scrollable favorite accounts |
| Update | On visibility + period boundary |
| Launch | Tap → full app |

Cross-link [40-watch-complications.md](../03-wear/40-watch-complications.md).

## Watch Complication

| Type | Short text OTP + countdown arc |
| Tap | Open app |

Documented in [40-watch-complications.md](../03-wear/40-watch-complications.md).

## Lock Screen Widget (Future Android)

- Glance API when platform supports authenticator widgets
- Require biometric to reveal - **spec TBD**

## Security Constraints

- Widget process must not log secrets
- No network from widget provider
- User must opt-in per widget instance
- FLAG_SECURE equivalent where platform allows

## Architecture

Future `:widget` module or `phone/widget/` package; shared `:core` OTP generation only.

## References

- [44-threat-model.md](../04-security/44-threat-model.md)
- [28-roadmap.md](28-roadmap.md)
