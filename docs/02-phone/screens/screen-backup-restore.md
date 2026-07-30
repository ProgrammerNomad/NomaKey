> Status: Reviewed

---

# Screen - Backup & Restore

## Purpose

Backup status, guide to system settings, restore detection.

**Feature doc:** [12-backup-system.md](../../04-security/12-backup-system.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Backup & restore           │
│ Google Backup: Enabled ✓     │
│ Last backup: ~2 days ago     │
│ [Open backup settings]       │
│ ─────────────────────────    │
│ Manual export/import         │
│ [Export] [Import file]       │
│ ─────────────────────────    │
│ Restore failed?              │
│ [Troubleshooting]            │
└──────────────────────────────┘
```

## Components

- [NomaBadge](../../01-design/components/NomaBadge.md)
- [NomaPrimaryButton](../../01-design/components/NomaPrimaryButton.md)

## States

| State | UI |
|-------|-----|
| Backup on | Green status |
| Backup off | Warning + CTA |
| Restore detected | Welcome back message |

## Illustration

[ill_restore_failed](../../01-design/70-illustrations.md) on error path

## Implementation

**Implemented** - `BackupRestoreScreen.kt`.
