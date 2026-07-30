> Status: Reviewed

---

# Screen - Export Selection

## Purpose

Choose accounts and export format.

**Feature doc:** [11-export-system.md](../11-export-system.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Export accounts            │
│ Format: [Encrypted JSON v]   │
│ ☑ Select all (42)            │
│ ☑ GitHub  ☑ Google ...       │
│ ⚠ Requires biometric         │
│ [Export]                     │
└──────────────────────────────┘
```

## States

| State | UI |
|-------|-----|
| Default | Selection list |
| Auth required | Biometric prompt |
| Exporting | Progress |

## Security

Biometric gate before export (Planned).

## Analytics

None.

## Implementation

**Partial** - full export without selection UI
