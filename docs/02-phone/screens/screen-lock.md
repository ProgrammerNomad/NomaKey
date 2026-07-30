> Status: Implemented
> Route: `lock`
> Code: `LockScreen.kt`

---

# Screen - Lock

## Purpose

Gate app access - biometric or device PIN.

**Security doc:** [14-security.md](../../04-security/14-security.md)

## Wireframe

```text
┌──────────────────────────────┐
│                              │
│         [NomaKey logo]       │
│                              │
│     Unlock to continue       │
│     [Fingerprint icon]       │
│                              │
│     Use PIN instead          │
└──────────────────────────────┘
```

## Components

- BiometricPrompt (system)
- PIN fallback (Planned)

## States

| State | UI |
|-------|-----|
| Default | Biometric prompt |
| Failed | Retry + PIN option |
| Success | Navigate to home |

## Accessibility

- "Unlock NomaKey" heading
- PIN entry fully labeled

## Haptics

Biometric fail: [REJECT](../../01-design/71-haptics.md)

## Analytics

None.

## Wear Impact

N/A - separate watch app lock (Planned)

## Implementation

**Implemented** - `LockScreen.kt`.
