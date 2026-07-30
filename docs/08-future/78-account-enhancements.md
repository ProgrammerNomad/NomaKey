> Status: Draft
> Implementation: Planned (V2+)

---

# 78 - Account Enhancements (V2+)

Extended account model beyond OTP - Identity Security Hub evolution.

## Account Model (Future)

```text
GitHub (Account)
├── TOTP credential
├── Recovery codes (encrypted)
├── Notes (encrypted)
├── Tags: work, dev
├── Folder: Development
├── Accent color: blue
├── Pinned: yes
├── Custom icon override
├── Last used: timestamp
└── Devices: phone, watch
```

Maps to future [`Account.kt`](../../core/src/main/java/com/nomakey/authenticator/core/model/Account.kt) schema + Room migration ([46-migration.md](../04-security/46-migration.md)).

## Features

| Feature | Description | Priority |
|---------|-------------|----------|
| **Tags** | Work, Personal, Banking, Servers, Family | V2 |
| **Folders / collections** | Group accounts; one folder per account | V2 |
| **Accent color** | Blue, green, purple chip on card | V2 |
| **Pinned** | Always top of home | V2 |
| **Recently used** | Local-only sort boost | V2 |
| **Smart ordering** | Frequency-based order (local) | V2 |
| **Notes** | Encrypted free text (recovery email, tenant) | V2 |
| **Recovery codes** | Encrypted list per account | V2 |
| **Custom icons** | User override issuer icon | V3 |

## Recovery Codes

```text
GitHub
├── OTP: TOTP
├── Recovery codes: 8 remaining
│   [View] (biometric)
└── Notes: Company tenant ID
```

Stored encrypted; never synced to watch by default (user opt-in).

## Home Impact

- Filter by tag/folder
- Pin section above fold
- Color strip on [NomaOTPCard](../01-design/components/NomaOTPCard.md)

## Search

Extend [NomaSearchBar](../01-design/components/NomaSearchBar.md): tag, folder, pinned filters.

## Security

Notes and recovery codes: same encryption as secrets ([43-crypto.md](../04-security/43-crypto.md)).

## Out of V1 Scope

Document only - no V1 implementation per roadmap decision.

## References

- [ADR-006](../05-architecture/adr/ADR-006-account-centric-model.md)
- [08-account-management.md](../02-phone/08-account-management.md)
