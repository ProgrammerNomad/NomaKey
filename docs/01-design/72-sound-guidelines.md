> Status: Reviewed
> Implementation: Planned (disabled by default)
> Last aligned with code: v1.0.0

---

# 72 - Sound Guidelines

**Silent by default.** NomaKey is an authenticator - unexpected sounds in quiet environments are unacceptable.

## Default

No sound effects. OTP generation, copy, navigation: silent.

## Optional (User Setting)

Settings → Sound → Confirmation sounds (off by default)

| Event | Sound | When enabled |
|-------|-------|--------------|
| Account added | Soft chime (≤200ms) | Optional |
| Export complete | Soft chime | Optional |
| Error | Low tone | Optional |

## Never Play Sound For

- OTP digit refresh / countdown
- Background sync
- Notifications containing codes
- Lock screen unlock

## Volume

Respect system media/notification volume; use `USAGE_ASSISTANCE_SONIFICATION` not alarm stream.

## Wear

No sound on watch except optional sync complete (off by default).

## References

- [71-haptics.md](71-haptics.md)
- [17-notifications.md](../02-phone/17-notifications.md)
