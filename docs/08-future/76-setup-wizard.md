> Status: Draft
> Implementation: Planned (V2+)

---

# 76 - Setup Wizard (V2+)

Guided post-install checklist - stronger than onboarding alone.

## Purpose

Many users install successfully but skip backup, skip app lock, never sync watch. Setup wizard drives **security-ready** state.

## Flow

```mermaid
flowchart TD
    Start[First launch or Settings] --> Bio[Biometric lock]
    Bio --> Backup[Enable backup]
    Backup --> Time[Verify time]
    Time --> Watch{Watch paired?}
    Watch -->|Yes| Sync[Sync watch]
    Watch -->|No| Skip[Skip watch]
    Sync --> Rate[Security rating]
    Skip --> Rate
    Rate --> Done[Ready to use]
```

## Checklist UI

```text
Setup NomaKey

✓ Biometric enabled
✓ Backup enabled
○ Watch connected
✓ Time correct
○ Security excellent

[Continue setup]  [Skip for now]

Ready to use - ★★★★☆
```

## Steps

| Step | Action | Links |
|------|--------|-------|
| Biometric | Enable app lock | [screen-lock.md](../02-phone/screens/screen-lock.md) |
| Backup | Deep link system backup | [12-backup-system.md](../04-security/12-backup-system.md) |
| Time | Verify auto-time | [66-time-integrity.md](../04-security/66-time-integrity.md) |
| Watch | Pair + sync | [screen-devices.md](../02-phone/screens/screen-devices.md) |
| Export (optional) | Create recovery export | [11-export-system.md](../02-phone/11-export-system.md) |

## Rules

- Skippable at any step; resume from Settings
- Never block app access indefinitely
- Re-show if critical gap detected (backup off >30 days) - gentle prompt only

## Distinction from Onboarding

| Doc | Focus |
|-----|-------|
| [34-phone-onboarding.md](../02-phone/34-phone-onboarding.md) | Product story, permissions |
| **76-setup-wizard** | Actionable security checklist |

## Implementation

**Planned V2+** - not V1 scope.
