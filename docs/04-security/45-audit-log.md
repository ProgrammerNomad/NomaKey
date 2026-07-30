> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 45 - Audit Log

## Purpose

Local troubleshooting log - **not** user surveillance.

## Events Logged

| Event | Fields |
|-------|--------|
| Import | count, source, timestamp |
| Export | count, method, timestamp |
| Delete | account id hash, timestamp |
| Sync | direction, count, result |
| Backup | status check result |
| Restore | detected on launch |

## Never Logged

- OTP values
- Raw secrets
- Clipboard contents

## Storage

Ring buffer, max 500 entries, encrypted prefs or separate file - **Planned**.

## Access

Developer mode only - [64-developer-mode](../06-development/64-developer-mode.md).

**Status: Planned**
