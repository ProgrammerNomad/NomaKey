> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 05 - Design System

Visual language for NomaKey. Material 3 base with Noma signature accent.

## Typography

| Token | Use | Material role |
|-------|-----|---------------|
| OTP Display | 32sp mono | `displayMedium` |
| Account Title | 16sp medium | `titleMedium` |
| Issuer | 14sp regular | `bodyMedium` |
| Caption | 12sp | `labelSmall` |

Code: `phone/.../theme/Type.kt`

## Spacing

| Token | Value |
|-------|-------|
| xs | 4dp |
| sm | 8dp |
| md | 16dp |
| lg | 24dp |
| xl | 32dp |

## Colors

| Token | Purpose |
|-------|---------|
| NomaPrimary | Signature accent (not Material You alone) |
| NomaSurface | Cards, sheets |
| NomaError | Destructive actions |
| OTP countdown urgent | <5s remaining |

Code: `phone/.../theme/Color.kt`, `Theme.kt`

## Buttons

| Component | Use |
|-----------|-----|
| NomaPrimaryButton | Primary CTA |
| NomaOutlinedButton | Secondary |
| NomaDangerButton | Delete, wipe |

## Dialogs & Sheets

- Confirm delete: AlertDialog
- Add account: full-screen or bottom sheet
- Export options: ModalBottomSheet (Planned)

## Dark Mode

Required for every screen. Test before PR merge.

## References

- [59-brand-guidelines](59-brand-guidelines.md)
- [06-components](06-components.md)
