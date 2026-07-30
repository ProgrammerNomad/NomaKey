> Status: Reviewed
> Route: `add_account`

---

# Screen - Add Account (Container)

## Purpose

Container for QR scan + manual entry tabs or toggle.

## Wireframe

```text
┌──────────────────────────────┐
│ ← Add account                │
│ [ Scan QR | Manual entry ]   │
│ ┌──────────────────────────┐ │
│ │   (active tab content)   │ │
│ └──────────────────────────┘ │
└──────────────────────────────┘
```

## Child Screens

- [screen-scanner.md](screen-scanner.md)
- [screen-manual-entry.md](screen-manual-entry.md)
- [screen-scanner-preview.md](screen-scanner-preview.md)

## States

Tab selection persists during session.

## Accessibility

Tab roles; selected state announced

## Implementation

**Implemented** - `AddAccountScreen.kt` (Scan/Manual tabs).
