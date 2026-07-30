> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 07 - Home Screen

Product-level home specification. Engineering detail: [31-phone-home](31-phone-home.md). **Screen spec:** [screens/screen-home.md](screens/screen-home.md).

## Purpose

Primary surface: view OTPs, search accounts, add new, see security status.

## Layout

```text
┌──────────────────────────────┐
│ NomaKey          [Search][⚙] │
│ [Security banner - optional] │
│ ┌──────────────────────────┐ │
│ │ GitHub    123 456   23s  │ │
│ └──────────────────────────┘ │
│ ┌──────────────────────────┐ │
│ │ Google    789 012   15s  │ │
│ └──────────────────────────┘ │
│                         [+]  │
└──────────────────────────────┘
```

## Behaviors

| Action | Result | Status |
|--------|--------|--------|
| Tap card | Copy OTP to clipboard | **Partial** |
| Tap card body | Navigate to detail | **Implemented** |
| FAB | Add account | **Implemented** |
| Search | Filter by issuer/name | **Partial** |
| Pull refresh | Regenerate OTP display | **Planned** |

## Empty State

Illustration + "Add your first account" CTA. **Partial.**

## Security Banner

Shows backup disabled, time drift, or root detected. **Partial** (`TimeDriftChecker`).

## Scale (500+ accounts)

LazyColumn, indexed search, grouping - **Planned**. See [31-phone-home](31-phone-home.md).

## Wear Impact

Home changes do not mirror watch; sync pushes account data only. See [36-wear-home](../03-wear/36-wear-home.md).
