> Status: Reviewed
> Route: part of `add_account`
> Code: `QrScanner.kt`

---

# Screen - Scanner

## Purpose

Capture otpauth / migration QR via camera.

**Feature doc:** [09-qr-scanner.md](../09-qr-scanner.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Scan QR code               │
│ ┌──────────────────────────┐ │
│ │    [ camera preview ]    │ │
│ │      ┌─────────┐         │ │
│ │      │  frame  │         │ │
│ │      └─────────┘         │ │
│ └──────────────────────────┘ │
│ Point at QR on screen        │
│ [Enter manually instead]     │
└──────────────────────────────┘
```

## Components

- Camera preview (CameraX)
- Scan frame overlay
- [NomaOutlinedButton](../../01-design/components/NomaPrimaryButton.md) - manual fallback

## States

| State | UI |
|-------|-----|
| Default | Live preview |
| Scanning | Decode in progress |
| Success | Navigate to preview |
| Permission denied | Rationale + manual link |
| Error | "Unrecognized code" + retry |

## Accessibility

- Announce "Camera active for scanning"
- Manual entry always available without camera

## Animations

Success flash frame; transition to preview [MotionFast](../../01-design/69-motion-system.md)

## Haptics

QR success: [CONFIRM](../../01-design/71-haptics.md)

## Analytics

None.

## Deep Links

N/A

## Wear Impact

N/A - phone only

## Implementation

**Implemented** - `AddAccountScreen.kt` + `QrScanner.kt`.
