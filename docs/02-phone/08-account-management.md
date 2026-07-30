> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 08 - Account Management

Account-centric CRUD - OTP is one capability of an Account.

## Account Model

```text
Account (GitHub)
├── TOTP/HOTP credential
├── Issuer + account name
├── Tags, group, icon
├── Devices (phone, watch) - Planned
├── Last used - Planned
└── Security status - Planned
```

Code: `core/.../model/Account.kt` - **Partial** (no recovery codes yet).

## Operations

| Operation | Flow | Status |
|-----------|------|--------|
| Create | QR / manual / import | **Partial** |
| Read | List + detail | **Implemented** |
| Update | Rename, tags | **Planned** |
| Delete | Confirm + undo | **Partial** (no undo) |
| Duplicate detect | On import/add | **Planned** |
| Batch delete | Multi-select | **Planned** |
| Copy OTP | Tap / button | **Partial** |
| Reveal secret | Detail + biometric | **Planned** |

## Undo

5-second snackbar for delete, rename, unfavorite - **Planned**. See [62-design-decisions](../01-design/62-design-decisions.md).

## Watch Impact

Add/update/delete triggers `WatchSyncManager.pushAccounts()`. **Partial.**
