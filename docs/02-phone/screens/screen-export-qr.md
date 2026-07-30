> Status: Reviewed

---

# Screen - Export QR

## Purpose

Display otpauth QR for transfer; auto-expire.

## Wireframe

```text
┌──────────────────────────────┐
│ ← Export QR                  │
│ ┌──────────────────────────┐ │
│ │      [ QR CODE ]         │ │
│ └──────────────────────────┘ │
│ Expires in 1:47              │
│ ⚠ Anyone with this QR can    │
│   access your accounts       │
│ [Done]                       │
└──────────────────────────────┘
```

## States

| State | UI |
|-------|-----|
| Active | QR visible + countdown |
| Expired | QR cleared, regenerate option |
| Multi-part | "QR 1 of 3" (Planned) |

## Security

Auto-destroy 2 minutes; FLAG_SECURE screen.

## Motion

Expiry fade out [MotionMedium](../../01-design/69-motion-system.md)

## Implementation

**Implemented** - `ExportQrScreen.kt` (FLAG_SECURE, auto-clear).
