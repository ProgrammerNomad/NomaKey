# ADR-003: Google Auto Backup (No Custom Cloud)

**Status:** Accepted  
**Date:** 2026-01-15

## Context

Users lose phones. Recovery must not depend on NomaKey-operated servers. Trust model rejects proprietary cloud sync.

## Decision

Rely exclusively on **Android Auto Backup** (Google Backup) for device migration recovery. No NomaKey cloud.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Custom encrypted cloud | Attack surface; privacy; operational cost |
| Authy-style multi-device cloud | Vendor lock-in; contradicts mission |
| Export-only (no backup) | Too fragile for normal users |

## Consequences

### Positive
- OS-managed encryption tied to Google account
- No server infrastructure
- Code: `BackupManager.kt`, backup rules XML

### Negative
- User must enable Google Backup
- No cross-platform (iOS) sync

## Related

- [12-backup-system.md](../../04-security/12-backup-system.md)
- [60-faq.md](../../00-product/60-faq.md)
