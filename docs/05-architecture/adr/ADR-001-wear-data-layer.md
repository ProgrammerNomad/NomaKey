# ADR-001: Wear Data Layer for Sync

**Status:** Accepted  
**Date:** 2026-01-15

## Context

NomaKey requires one-time encrypted transfer of account data from phone to watch. The watch must operate independently afterward. We need a reliable transport when devices are paired via Wear OS.

## Decision

Use **Wear OS Data Layer** (`MessageClient` / `DataClient`) for phone→watch account sync.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Custom Bluetooth LE | High complexity; battery impact; reinvent pairing |
| WiFi Direct | Requires user setup; inconsistent on watches |
| Cloud relay | Violates offline-first and no-custom-cloud principles |

## Consequences

### Positive
- Leverages Google Play services pairing
- Documented Wear OS API
- Code: `WatchSyncManager.kt`, `WatchSyncService.kt`, `SyncConstants.kt`

### Negative
- Requires Play services on both devices
- Sync only when Wear connection available

## Related

- [13-watch-sync.md](../../03-wear/13-watch-sync.md)
- [16-phone-watch-protocol.md](../../03-wear/16-phone-watch-protocol.md)
