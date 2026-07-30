> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 15 - Storage Schema

## Account-Centric Model

```text
Account
├── id: String (UUID)
├── issuer: String
├── accountName: String
├── secret: String (Base32)
├── otpType: TOTP | HOTP
├── digits, period, counter, algorithm
├── createdAt: Long
├── group, tags, iconKey
├── [future] recoveryCodes
├── [future] notes
├── [future] lastUsedAt
└── [future] deviceIds[]
```

Code: `Account.kt` - **Partial**

## Current Storage

EncryptedSharedPreferences via `SecretEncryption` - **Implemented**

## Future Storage (Room)

| Entity | Fields |
|--------|--------|
| accounts | Account columns |
| tags | id, name |
| favorites | accountId, sortOrder |
| devices | id, type, lastSync |
| settings | key-value |
| audit | event log |

## Settings Keys

Document in code as constants; no secrets in settings.

## Identity Security Hub

Extend `Account` with `credentialType` enum: OTP, PASSKEY, RECOVERY - **Planned**.
