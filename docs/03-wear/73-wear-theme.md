> Status: Reviewed
> Implementation: Planned
> Complements: [38-wear-components.md](38-wear-components.md) (behavior)

---

# 73 - Wear Theme (Design Tokens)

Wear-specific design language - not a copy of phone Material scale.

## Typography

| Token | Round watch | Square watch |
|-------|-------------|--------------|
| OTPDisplay | 28sp mono | 32sp mono |
| IssuerLabel | 14sp medium, max 1 line | 16sp |
| Caption | 11sp | 12sp |

Truncate issuer with ellipsis; never wrap OTP digits.

## Colors

| Token | Use |
|-------|-----|
| WearPrimary | Countdown ring, accents |
| WearSurface | Card background |
| WearOnSurface | OTP digits (max contrast) |
| WearUrgent | <5s countdown |

Match NomaPrimary hue from phone [05-design-system.md](../01-design/05-design-system.md) but optimize for OLED (true black background on AOD).

## Safe Zones

| Shape | Inset |
|-------|-------|
| Round | 12% radius inset from bezel |
| Square | 8dp from edges |
| Chin devices | Extra 8dp bottom |

## Crown

- Scroll maps to account list mode (Planned)
- Do not place primary actions in crown dead zone

## AOD (Always-On Display)

- Static OTP only when complication active - **Planned**
- Reduced luminance; no animation on AOD

## Density

Prefer single-account focus (swipe) over dense lists on round screens.

## References

- [36-wear-home.md](36-wear-home.md)
- [41-watch-battery.md](41-watch-battery.md)
