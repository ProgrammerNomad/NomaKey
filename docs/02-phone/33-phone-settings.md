> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 33 - Phone Settings

**Screen spec:** [screens/screen-settings.md](screens/screen-settings.md) · [screens/screen-about-diagnostics.md](screens/screen-about-diagnostics.md) · [screens/screen-backup-restore.md](screens/screen-backup-restore.md)

## Sections

### Security
| Option | Status |
|--------|--------|
| App lock (biometric/PIN) | **Partial** (`AppLockManager`) |
| Auto-lock timeout | **Planned** |
| Block screenshots | **Implemented** (`ScreenshotBlocker`) |
| Clipboard auto-clear | **Partial** (`ClipboardHelper`) |

### Appearance
| Option | Status |
|--------|--------|
| Theme (system/light/dark) | **Planned** |
| Dynamic color | **Planned** |

### Watch & Devices
| Option | Status |
|--------|--------|
| Sync now | **Partial** |
| Last sync time | **Partial** |
| Your Devices dashboard | **Planned** - [68-device-awareness](../00-product/68-device-awareness.md) |

### Backup & Export
| Option | Status |
|--------|--------|
| Backup status | **Partial** (`BackupManager`) |
| Export accounts | **Partial** |
| Open system backup settings | **Planned** |

### Import
Link to import flow - **Partial**

### Notifications
Per [17-notifications](17-notifications.md) - **Planned**

### About
Version, license, GitHub link - **Partial**

### Developer
Hidden entry (7 taps on version) - **Planned** - [64-developer-mode](../06-development/64-developer-mode.md)

Code: `SettingsScreen.kt`, `SettingsViewModel.kt`
