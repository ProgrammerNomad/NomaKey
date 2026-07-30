> Status: Reviewed
> Route: `settings`
> Code: `SettingsScreen.kt`

---

# Screen - Settings

## Purpose

Security, appearance, watch, backup, import, about.

**Feature doc:** [33-phone-settings.md](../33-phone-settings.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Settings                   │
│ Security                     │
│   App lock          [on]     │
│   Block screenshots [on]     │
│ Watch & devices      >       │
│ Backup & export      >       │
│ Import accounts      >       │
│ Notifications        >       │
│ About                >       │
└──────────────────────────────┘
```

## Components

- Preference rows (Noma-styled ListItem)
- Switches

## States

Standard list; sub-screens for each section.

## Accessibility

Grouped headings: "Security", "Data"

## Implementation

**Implemented** - `SettingsScreen.kt` hub with sub-screen navigation.
