> Status: Reviewed
> Implementation: Planned
> Last aligned with code: v1.0.0

---

# 69 - Motion System

Unified motion language for phone and wear. All durations respect **Reduce motion** (instant or fade-only).

## Duration Tokens

| Token | Duration | Use |
|-------|----------|-----|
| `MotionInstant` | 0ms | Reduce motion fallback |
| `MotionFast` | 150ms | Button press, chip toggle |
| `MotionMedium` | 250ms | Card expand, sheet slide |
| `MotionSlow` | 400ms | Screen transition |
| `MotionEmphasis` | 600ms | Success checkmark |

Easing: `FastOutSlowInEasing` default; `LinearEasing` for countdown progress.

## Screen Transitions

| Route | Animation | Duration |
|-------|-----------|----------|
| Home → Detail | Shared axis (horizontal) | MotionSlow |
| Home → Add | Fade + slide up | MotionMedium |
| Detail → Home | Pop exit | MotionMedium |
| Settings | Fade through | MotionFast |

Predictive back: follow system gesture; no custom override blocking.

## Bottom Sheet

- Enter: slide up + scrim fade (MotionMedium)
- Exit: slide down (MotionFast)
- Drag dismiss: velocity-aware snap

## Card Expansion

- OTP card tap → detail: shared element on issuer icon (Planned)
- Height animate with `animateContentSize()` (MotionMedium)

## OTP Refresh

- Digit change: crossfade (MotionFast) - not flip animation (distracting)
- Countdown bar: linear sweep, 1Hz update
- Urgent (<5s): color pulse once per second (MotionFast); disabled if reduce motion

## FAB

- Show/hide on scroll: scale + fade (MotionFast)
- Morph to extended FAB on empty state (Planned)

## Progress Ring

- Circular determinate: sweep 0→360 over `period` seconds
- Indeterminate loading: Material 3 circular indicator

## Loading

- Full screen: centered circular progress, no blocking OTP list if partial data
- Skeleton placeholders for account cards (Planned)

## Success

- Checkmark scale-in (MotionEmphasis) after import/export complete
- Snackbar slide up (MotionFast)

## Error

- Horizontal shake: 3 cycles, 4dp amplitude (MotionFast)
- Error banner slide down (MotionMedium)

## Pull-to-Refresh

- Material 3 pull refresh indicator
- Only on home when sync available (Planned)

## Wear

See [74-wear-motion.md](../03-wear/74-wear-motion.md).

## References

- [05-design-system.md](05-design-system.md)
- [67-definition-of-done.md](../06-development/67-definition-of-done.md)
