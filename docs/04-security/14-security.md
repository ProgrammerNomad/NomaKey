> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 14 - Security Overview

## Layers

| Layer | Mechanism | Status |
|-------|-----------|--------|
| Storage | EncryptedSharedPreferences + Keystore | **Implemented** |
| App access | Biometric / PIN lock | **Partial** |
| Clipboard | Auto-clear 30s | **Partial** |
| Screenshots | FLAG_SECURE on sensitive screens | **Implemented** |
| Root | Detection + warning | **Implemented** |
| Logging | No secret logging | **Implemented** |
| Network | No network for OTP | **Implemented** |

## Authentication

- `BiometricAuth.kt` - **Partial**
- `AppLockManager.kt` - **Partial**
- Lock screen: `LockScreen.kt` - **Implemented**

## Clipboard

`ClipboardHelper.kt` - clear after timeout; API 26+ compatible.

## Threat Detail

See [44-threat-model](44-threat-model.md) and [43-crypto](43-crypto.md).
