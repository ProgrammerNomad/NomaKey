> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 16 - Phone-Watch Protocol

## Transport

Wear OS Data Layer - `MessageClient` + path constants in `SyncConstants.kt`.

## Message Types

| Path / Type | Direction | Payload |
|-------------|-----------|---------|
| `/nomakey/accounts` | Phone → Watch | Encrypted account JSON |
| `/nomakey/sync_request` | Watch → Phone | Empty / timestamp |
| `/nomakey/ack` | Watch → Phone | Sync result - **Planned** |

## Packet Format

```json
{
  "schemaVersion": 1,
  "timestamp": 1234567890,
  "payload": "<encrypted base64>",
  "checksum": "..."
}
```

**Partial** - current impl uses simplified JSON.

## Retry Policy

- Exponential backoff: 1s, 2s, 4s, max 3 retries
- Offline queue on phone - **Planned**

## Conflict Resolution

Phone is source of truth. Watch merges by account ID.

## Versioning

Schema version in payload; incompatible → force app update message.
