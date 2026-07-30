> Status: Reviewed
> Route: `add_account` (manual tab)

---

# Screen - Manual Entry

## Purpose

Add account without QR - issuer, name, secret, advanced options.

## Wireframe

```text
┌──────────────────────────────┐
│ ← Add account    [Scan QR]   │
│ Issuer      [GitHub      ]   │
│ Account     [user@email  ]   │
│ Secret      [**********  ]   │
│ > Advanced options           │
│   Type TOTP  Digits 6        │
│   Period 30  SHA1            │
│ [Save account]               │
└──────────────────────────────┘
```

## Components

- Outlined text fields (wrapped in Noma theme)
- [NomaPrimaryButton](../../01-design/components/NomaPrimaryButton.md)

## States

| State | UI |
|-------|-----|
| Default | Empty form |
| Validation error | Field-level errors |
| Saving | Button loading |

## Accessibility

- Label every field; secret field password visibility toggle

## Animations

Keyboard-aware scroll; error shake [MotionFast](../../01-design/69-motion-system.md)

## Analytics

None.

## Wear Impact

Save → sync.

## Implementation

**Implemented** - `AddAccountScreen.kt` manual tab.
