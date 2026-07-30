> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 46 - Migration Strategy

## Schema Versions

| Version | Storage | Notes |
|---------|---------|-------|
| 1 | EncryptedSharedPreferences JSON | **Current** |
| 2 | Room + SQLCipher | **Planned** |
| 3 | Account types (passkeys) | **Planned** |

## Encryption Migration

If Keystore key rotation required:
1. Read with old key
2. Re-encrypt with new key
3. Atomic write
4. Verify count

## Protocol Migration

Watch sync includes `schemaVersion`; reject incompatible with user message.

## Backup Migration

Export format version in JSON (`SecretEncryption.SCHEMA_VERSION`).

## Rules (DDD)

No schema change without updating this doc and [15-storage](../05-architecture/15-storage.md).
