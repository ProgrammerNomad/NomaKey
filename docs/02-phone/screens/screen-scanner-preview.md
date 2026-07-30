> Status: Reviewed
> Route: between scan and save

---

# Screen - Scanner Preview

## Purpose

Confirm parsed account before save; handle duplicates.

## Wireframe

```text
┌──────────────────────────────┐
│ ← Confirm account            │
│ ┌──────────────────────────┐ │
│ │ (o) GitHub               │ │
│ │     user@github.com      │ │
│ │     TOTP · 6 digits · 30s│ │
│ └──────────────────────────┘ │
│ ⚠ Similar account exists     │
│ [Replace] [Keep both]        │
│                              │
│ [Cancel]  [Save account]     │
└──────────────────────────────┘
```

## Components

- [NomaAccountAvatar](../../01-design/components/NomaAccountAvatar.md)
- [NomaPrimaryButton](../../01-design/components/NomaPrimaryButton.md)
- Duplicate warning banner

## States

| State | UI |
|-------|-----|
| Default | Single new account |
| Duplicate | Conflict options |
| Invalid | Error message, back to scanner |
| Saving | Loading on primary button |

## Accessibility

- Read full account details before save button

## Animations

Sheet slide up [MotionMedium](../../01-design/69-motion-system.md)

## Analytics

None.

## Wear Impact

Save triggers sync prompt.

## Implementation

**Planned** - currently saves directly after scan
