# Architecture Decision Records (ADR)

One decision per file. Use [ADR-TEMPLATE.md](ADR-TEMPLATE.md) for new entries.

## Index

| ADR | Title | Status |
|-----|-------|--------|
| [ADR-001](ADR-001-wear-data-layer.md) | Wear Data Layer for sync | Accepted |
| [ADR-002](ADR-002-keystore-storage.md) | Keystore + EncryptedSharedPreferences | Accepted |
| [ADR-003](ADR-003-google-auto-backup.md) | Google Auto Backup (no custom cloud) | Accepted |
| [ADR-004](ADR-004-jetpack-compose.md) | Jetpack Compose | Accepted |
| [ADR-005](ADR-005-no-analytics.md) | No custom cloud / no analytics | Accepted |
| [ADR-006](ADR-006-account-centric-model.md) | Account-centric domain model | Accepted |
| [ADR-007](ADR-007-noma-components.md) | Noma wrapper components | Accepted |
| [ADR-008](ADR-008-identity-security-hub.md) | Identity Security Hub extensibility | Accepted |

## How to Write an ADR

1. Copy `ADR-TEMPLATE.md` → `ADR-NNN-short-title.md`
2. Fill Context, Decision, Alternatives, Consequences
3. Add row to this index
4. Link from [30-decision-log.md](../30-decision-log.md)
5. Log in root [CHANGELOG.md](../../../CHANGELOG.md) under Documentation

UX decisions belong in [62-design-decisions.md](../../01-design/62-design-decisions.md), not here.
