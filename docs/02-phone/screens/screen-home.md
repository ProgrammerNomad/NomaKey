> Status: Reviewed
> Route: `account_list`
> Code: `AccountListScreen.kt`

---

# Screen - Home

## Purpose

Primary surface: view live OTPs, search, add accounts, security banner.

**Feature docs:** [07-home-screen.md](../07-home-screen.md) · [31-phone-home.md](../31-phone-home.md)

## Wireframe

```text
┌──────────────────────────────┐
│ NomaKey          [Search][⚙] │
│ [! Backup disabled    Fix >] │
│ ┌──────────────────────────┐ │
│ │ (o) GitHub               │ │
│ │     user@github.com      │ │
│ │     123 456              │ │
│ │     ████████░░  23s      │ │
│ └──────────────────────────┘ │
│ ┌──────────────────────────┐ │
│ │ (o) Google    789 012    │ │
│ └──────────────────────────┘ │
│                         [+]  │
└──────────────────────────────┘
```

## Components

- [NomaOTPCard](../../01-design/components/NomaOTPCard.md)
- [NomaSearchBar](../../01-design/components/NomaSearchBar.md)
- [NomaSecurityBanner](../../01-design/components/NomaSecurityBanner.md)
- [NomaEmptyState](../../01-design/components/NomaEmptyState.md)
- FAB → Add

## States

| State | UI |
|-------|-----|
| Default | Account list with live OTP |
| Empty | Illustration + "Add account" |
| Loading | Skeleton cards (Planned) |
| Error | Snackbar "Could not load accounts" |

## Accessibility

- Focus order: banner → search → first card → FAB
- List position: "Account 2 of 15"

## Animations

[69-motion-system.md](../../01-design/69-motion-system.md): OTP crossfade, pull-to-refresh (Planned)

## Analytics

None - zero telemetry (ADR-005).

## Deep Links

`nomakey://home` (Planned)

## Wear Impact

Account changes trigger watch sync ([13-watch-sync.md](../../03-wear/13-watch-sync.md)).

## Implementation

**Implemented** - `AccountListScreen.kt` with Noma components, security banner, undo snackbar, swipe-delete.
