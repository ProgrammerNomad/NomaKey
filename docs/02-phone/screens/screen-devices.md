> Status: Reviewed

---

# Screen - Your Devices

## Purpose

Flagship device awareness - phone + watch health.

**Product doc:** [68-device-awareness.md](../../00-product/68-device-awareness.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Your devices               │
│ Overall: ★★★★★ Excellent     │
│ ┌──────────────────────────┐ │
│ │ 📱 Pixel 9 Pro           │ │
│ │ Primary · Healthy        │ │
│ │ Backup enabled           │ │
│ └──────────────────────────┘ │
│ ┌──────────────────────────┐ │
│ │ ⌚ Galaxy Watch 7        │ │
│ │ Synced · 42 accounts     │ │
│ │ Last sync: 2 min ago       │ │
│ └──────────────────────────┘ │
│ [Sync watch now]             │
└──────────────────────────────┘
```

## Components

- [NomaCard](../../01-design/components/NomaCard.md)
- [NomaBadge](../../01-design/components/NomaBadge.md)

## States

| State | UI |
|-------|-----|
| All healthy | Excellent rating |
| Watch stale | Amber watch card |
| No watch | Empty watch card + CTA |
| Critical | Red overall + actions |

## Implementation

**Implemented** - `DevicesScreen.kt`.
