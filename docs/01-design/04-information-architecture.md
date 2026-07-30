> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 04 - Information Architecture

## App Hierarchy

```text
NomaKey
├── Home (Account List)
│   ├── Search / Filters
│   ├── Account Detail
│   └── FAB → Add Account
│       ├── QR Scan
│       └── Manual Entry
├── Settings
│   ├── Security (lock, biometric)
│   ├── Appearance
│   ├── Watch & Devices
│   ├── Backup & Export
│   ├── Import
│   ├── Notifications
│   ├── Diagnostics
│   └── About
└── Lock (gate)
```

## Navigation Tree (Phone)

| Route | Screen | Status |
|-------|--------|--------|
| `account_list` | Home | Implemented |
| `add_account` | Add | Implemented |
| `account_detail/{id}` | Detail | Implemented |
| `settings` | Settings | Implemented |
| `lock` | Lock | Implemented |

Code: `phone/.../navigation/Routes.kt`, `NomaKeyNavHost.kt`

## Deep Links (Planned)

| URI | Action |
|-----|--------|
| `nomakey://import?data=...` | Import otpauth |
| `nomakey://account/{id}` | Open account |

## Global Components

- Top app bar with search
- FAB (add account)
- Security banner (backup/time)
- Snackbar host (undo, errors)

## Tablet / Adaptive (Planned)

Master-detail: list + detail side-by-side. See [31-phone-home](../02-phone/31-phone-home.md).

## Wear IA

Completely separate - see [37-wear-navigation](../03-wear/37-wear-navigation.md).
