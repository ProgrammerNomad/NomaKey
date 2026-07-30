> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 12 - Backup System

## Philosophy

Android Auto Backup only - no custom NomaKey cloud. See ADR-003.

## What Gets Backed Up

- EncryptedSharedPreferences (accounts JSON)
- User preferences (non-secret)
- Excluded: runtime caches, logs

Code: `BackupManager.kt`, `backup_rules.xml` - **Partial**

## Dashboard (Planned)

Settings shows: Backup enabled/disabled, last backup estimate, link to system settings.

## Verify Backup

Guide user to check Google Backup status - **Planned**.

## Restore Flow

1. Install NomaKey on new device
2. Sign in to same Google account
3. Restore from backup during setup
4. Open NomaKey - accounts appear

## Failures

| Issue | Guidance |
|-------|----------|
| Backup disabled | Enable in system settings |
| Wrong Google account | Switch account |
| Backup stale | Export manual backup |
