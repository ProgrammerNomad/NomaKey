> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 13 - Watch Sync

## Philosophy

One-time encrypted transfer; watch operates **independently** afterward.

## Sync Methods

| Method | Status |
|--------|--------|
| Wear Data Layer (MessageClient) | **Partial** |
| Manual re-sync from phone | **Partial** |
| Nearby Transfer | **Planned** |

## Triggers

- Account added/updated/deleted on phone
- User taps "Sync now" in Settings
- Watch requests sync on launch if stale - **Planned**

## Encryption

Payload encrypted before transfer; watch stores in local EncryptedSharedPreferences.

Code: `WatchSyncManager.kt` (phone), `WatchSyncService.kt` (watch)

## States

| State | Meaning |
|-------|---------|
| Idle | No pending sync |
| Queued | Phone offline from watch |
| Syncing | Transfer in progress |
| Success | Accounts updated |
| Failed | Retry available |

## Battery

Batch sync; debounce rapid account changes. See [41-watch-battery](41-watch-battery.md).

## Lost Device

See [42-watch-recovery](42-watch-recovery.md).
