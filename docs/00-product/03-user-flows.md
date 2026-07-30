> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 03 - User Flows

Every interaction path: entry → validation → success → failure → recovery.

## First Launch

```mermaid
flowchart TD
    Install[Install] --> Lock{App lock?}
    Lock -->|Yes| Biometric[Biometric/PIN]
    Lock -->|No| Home[Empty Home]
    Biometric --> Home
    Home --> Add[Add Account]
    Add --> Scan[Scan QR]
    Scan --> Saved[Account Saved]
    Saved --> Sync{Watch paired?}
    Sync -->|Yes| WatchSync[Offer Watch Sync]
    Sync -->|No| Done[Done]
    WatchSync --> Done
```

| Step | Status |
|------|--------|
| Onboarding wizard | **Planned** - [34-phone-onboarding](../02-phone/34-phone-onboarding.md) |
| Permission prompts | **Partial** |

## Add Account (QR)

Home → FAB → Scanner → Parse otpauth → Duplicate check → Preview → Save → Watch sync prompt → Success snackbar

**Failure:** Invalid QR → error + retry; Camera denied → manual entry fallback ([35-phone-permissions](../02-phone/35-phone-permissions.md))

## Manual Entry

Home → FAB → Manual tab → Validate fields → Save → Done

## Delete Account

Detail → Delete → Confirm dialog → Deleted → Undo snackbar (**Planned**)

## Export

Settings → Export → Biometric (**Planned**) → JSON file → Share sheet

## Import

Add/Settings → Import → Parse → Preview conflicts → Import → Summary

## Phone → Watch Sync

Account added/changed → `WatchSyncManager.pushAccounts()` → Wear receives → `WatchSyncService` decrypts → Local storage

## Watch Lost / Phone Lost

See [42-watch-recovery](../03-wear/42-watch-recovery.md), [12-backup-system](../04-security/12-backup-system.md)

## Time Incorrect

`TimeDriftChecker` → Banner → Open Date & Time settings → Clear banner. See [66-time-integrity](../04-security/66-time-integrity.md).

## Biometric Failed

Retry → Device credential → Cancel → remain locked
