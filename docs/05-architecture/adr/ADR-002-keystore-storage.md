# ADR-002: Android Keystore + EncryptedSharedPreferences

**Status:** Accepted  
**Date:** 2026-01-15

## Context

Account secrets must be encrypted at rest. V1 needs simple, auditable storage without Room migration overhead.

## Decision

Use **Android Keystore** for key material and **EncryptedSharedPreferences** (AndroidX Security Crypto) for account JSON storage V1.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Room + SQLCipher | Deferred to V2; migration complexity for V1 |
| Plain SharedPreferences | Unacceptable security |
| File-based AES with hardcoded key | Key extraction risk |

## Consequences

### Positive
- Hardware-backed keys when available
- Minimal code surface: `KeystoreManager.kt`, `SecretEncryption.kt`

### Negative
- Scale limits for 1000+ accounts - Room planned ([46-migration.md](../../04-security/46-migration.md))

## Related

- [43-crypto.md](../../04-security/43-crypto.md)
- [15-storage.md](../15-storage.md)
