> Status: Reviewed
> Implementation: Planned
> Complements: [37-wear-navigation.md](37-wear-navigation.md) (behavior)

---

# 74 - Wear Motion

Motion on watch - battery-conscious, reduce-motion aware.

## Account Swipe

| Property | Value |
|----------|-------|
| Gesture | Horizontal swipe |
| Animation | Horizontal pager snap |
| Duration | MotionMedium (250ms) |
| Reduce motion | Instant page change |

## Sync Progress

| Phase | Animation |
|-------|-----------|
| Waiting | Pulsing dots (1Hz) |
| Receiving | Linear progress |
| Done | Scale checkmark MotionEmphasis |

See [39-wear-sync-ui.md](39-wear-sync-ui.md).

## OTP Tick

- Crossfade digits MotionFast when period rolls
- **No** flip animation

## Complication / Tile Updates

- Update on period boundary only when visible
- See [41-watch-battery.md](41-watch-battery.md) for cadence

## Haptics

Sync complete: [CONFIRM](../01-design/71-haptics.md). No haptic per second.

## Shared Tokens

Durations from [69-motion-system.md](../01-design/69-motion-system.md).

## References

- [73-wear-theme.md](73-wear-theme.md)
