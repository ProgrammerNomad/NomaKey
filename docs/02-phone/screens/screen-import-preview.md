> Status: Reviewed

---

# Screen - Import Preview

## Purpose

Review accounts before import; resolve conflicts.

**Feature doc:** [10-import-system.md](../10-import-system.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Import preview             │
│ 12 accounts · 2 conflicts    │
│ ☑ GitHub                     │
│ ☑ Google                     │
│ ⚠ AWS (duplicate) [Skip v]   │
│ ...                          │
│ [Cancel]  [Import 10]        │
└──────────────────────────────┘
```

## Components

- Checkbox list
- [NomaBadge](../../01-design/components/NomaBadge.md) for conflicts

## States

| State | UI |
|-------|-----|
| Default | Selectable list |
| Parsing | Loading |
| All skipped | Disabled import button |

## Accessibility

- Conflict explanation per row

## Analytics

None.

## Wear Impact

Import completes → sync offer.

## Implementation

**Implemented** - `ImportPreviewScreen.kt`.
