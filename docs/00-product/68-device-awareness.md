> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 68 - Device Awareness (Flagship)

## Purpose

Make the phone ↔ watch relationship **visible and trustworthy**. Flagship differentiator vs Google Authenticator and Authy.

## Your Devices Screen

```text
Your Devices

📱 Pixel 9 Pro
   Primary · Healthy · Backup enabled

⌚ Galaxy Watch 7
   Synced · 42 accounts · Last sync: 2 min ago

Overall Status: ★★★★★ Excellent
```

## Questions Answered

| Question | Source |
|----------|--------|
| Is my watch up to date? | Last sync, account count |
| Is anything missing? | Sync diff queue |
| Is backup healthy? | [12-backup-system](../04-security/12-backup-system.md) |
| Am I protected if I lose phone? | Backup + export status |

## Entry Points

- Home security banner - **Planned**
- Settings → Devices - **Planned**
- [18-security-health](../02-phone/18-security-health.md)
- **Screen spec:** [screens/screen-devices.md](../02-phone/screens/screen-devices.md)

## Data Sources

| Field | Source |
|-------|--------|
| Phone health | App lock, backup, time, DB |
| Watch health | Wear Data Layer, sync prefs |
| Overall rating | Weighted health score |

## States

| Status | Meaning |
|--------|---------|
| Excellent | All checks pass |
| Good | Minor recommendations |
| Needs Attention | Action required |
| Critical | Backup off + no export |

## Implementation

**Status: Planned.** Partial data in `SettingsViewModel` (backup/sync messages).

## References

- [13-watch-sync](../03-wear/13-watch-sync.md)
- [33-phone-settings](../02-phone/33-phone-settings.md)
