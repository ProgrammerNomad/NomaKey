> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 37 - Wear Navigation

Completely different from phone - optimized for small round screens.

## Navigation Model

```text
Home (OTP swipe) ←→ Sync screen
       ↓ long press
    Quick menu (favorite, settings)
```

## No Shared Nav Graph with Phone

Watch has own Activity and navigation - not `NomaKeyNavHost`.

## Back Behavior

- Back from sync → home
- Back from home → exit app (no stack)

## Future Screens

- Settings (minimal)
- Sync progress ([39-wear-sync-ui](39-wear-sync-ui.md))
- Complication config ([40-watch-complications](40-watch-complications.md))

**Status: Draft** - single screen today.
