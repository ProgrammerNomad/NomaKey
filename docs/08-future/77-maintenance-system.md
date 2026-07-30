> Status: Draft
> Implementation: Planned (V2+)

---

# 77 - Maintenance System (V2+)

Periodic security health verification - not nagging, but ensuring the authenticator works when needed.

## Purpose

Every ~6 months (configurable), offer a **Security Check** that verifies backup, sync, time, encryption, and database integrity.

## Trigger

| Trigger | Behavior |
|---------|----------|
| 6 months since last check | Gentle notification (optional) |
| User-initiated | Settings → Run security check |
| After OS major upgrade | Suggest check once |

## Check Flow

```text
Security Check

✓ Backup working
✓ Watch synchronized
✓ Time synchronized
✓ Database verified
✓ Encryption healthy

Everything looks good.

Last checked: today
[Done]
```

## Checks

| Check | Method |
|-------|--------|
| Backup | `BackupManager` + system status |
| Watch sync | Last sync <7 days, account count match |
| Time | [TimeDriftChecker](../phone/src/main/java/com/nomakey/authenticator/util/TimeDriftChecker.kt) |
| Database | Account count, parse integrity |
| Encryption | Keystore round-trip self-test |

## UX Principles

- **Not** daily nagging
- Dismissible; snooze 3 months
- Links to fix flows ([18-security-health.md](../02-phone/18-security-health.md), [68-device-awareness.md](../00-product/68-device-awareness.md))
- No OTP codes in notification

## Data

Store `last_maintenance_check` timestamp locally only.

## Implementation

**Planned V2+**
