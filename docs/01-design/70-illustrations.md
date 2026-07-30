> Status: Reviewed
> Implementation: Planned
> Last aligned with code: v1.0.0

---

# 70 - Illustration Guidelines

Consistent illustration style for empty states, onboarding, and security messaging.

## Style

| Property | Value |
|----------|-------|
| Type | Line + flat fill (not photorealistic) |
| Stroke | 2dp equivalent at mdpi |
| Palette | NomaPrimary + neutral grays + semantic green/amber/red |
| Characters | Optional; prefer object metaphors (key, shield, watch) |
| Dark mode | Inverted fills; reduce saturation 10% |

## Size Slots

| Context | Size | Component |
|---------|------|-----------|
| Empty state (phone) | 200×200dp | [NomaEmptyState](components/NomaEmptyState.md) |
| Empty state (watch) | 80×80dp | Wear empty |
| Banner inline | 48×48dp | Security banner |
| Onboarding | 240×240dp | Full-bleed hero |

## Catalog

| Illustration | Use | Screen |
|--------------|-----|--------|
| `ill_empty_home` | No accounts yet | [screen-home](../02-phone/screens/screen-home.md) |
| `ill_no_watch` | Watch not paired | [screen-devices](../02-phone/screens/screen-devices.md) |
| `ill_backup_off` | Backup disabled | Security banner, settings |
| `ill_import_done` | Import success | [screen-import-summary](../02-phone/screens/screen-import-summary.md) |
| `ill_security_excellent` | 5-star health | [screen-security-health](../02-phone/screens/screen-security-health.md) |
| `ill_restore_failed` | Backup restore error | [screen-backup-restore](../02-phone/screens/screen-backup-restore.md) |
| `ill_scan_qr` | Scanner hint overlay | [screen-scanner](../02-phone/screens/screen-scanner.md) |

## Asset Format

- Vector Drawable (SVG → Android Vector)
- Naming: `ill_<name>.xml` in `res/drawable/`
- No raster except marketing Play Store assets

## Do's

- Same corner radius language as cards (12dp)
- Accessible: decorative (`contentDescription = null`) unless conveying state

## Don'ts

- No stock photo aesthetic
- No fear imagery (locks breaking, hackers)
- No brand logos inside illustrations

## References

- [59-brand-guidelines.md](59-brand-guidelines.md)
- [NomaEmptyState](components/NomaEmptyState.md)
