> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 64 - Diagnostics (User-Facing)

Support users filing bug reports. Dev tools: [64-developer-mode](../06-development/64-developer-mode.md).

## Diagnostics Screen

Settings → About → Diagnostics (or long-press version)

## Information Shown

| Field | Purpose |
|-------|---------|
| App version + build | Repro steps |
| Android version / API | Compatibility |
| Device model | Layout issues |
| Encryption status | Keystore OK? |
| Account count | Data state |
| Backup status | Recovery issues |
| Watch connected | Sync issues |
| Last sync time | Sync debug |
| Storage used | Capacity |
| Compose runtime | UI debug |

## Actions

- Copy diagnostics to clipboard (no secrets)
- Open GitHub issue template - **Planned**

**Status: Planned**
