> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 43 - Cryptography

## Algorithms

| Use | Algorithm | Status |
|-----|-----------|--------|
| OTP | HMAC-SHA1/256/512 | **Implemented** |
| Storage | AES-256-GCM via EncryptedSharedPreferences | **Implemented** |
| Keys | Android Keystore | **Implemented** |
| Random | SecureRandom | **Implemented** |

## Key Storage

`KeystoreManager.kt` - hardware-backed when available.

## Secret Serialization

Accounts stored as JSON in encrypted prefs via `SecretEncryption.kt`.

Schema version field for migrations - **Partial**.

## Nonce / IV

Managed by EncryptedSharedPreferences (AndroidX Security).

## Key Rotation

Document procedure in [46-migration](46-migration.md) - **Planned**.

## What We Don't Do

- Custom crypto primitives
- Hard-coded keys
- Plaintext secrets on disk
