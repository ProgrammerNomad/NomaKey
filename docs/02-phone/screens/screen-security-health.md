> Status: Reviewed

---

# Screen - Security Health

## Purpose

5-star dashboard with actionable recommendations.

**Feature doc:** [18-security-health.md](../18-security-health.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← Security health            │
│      ★★★★☆ Good              │
│ ✓ App lock enabled           │
│ ✓ Time synchronized          │
│ ⚠ Backup disabled  [Fix]     │
│ ✓ Watch synced               │
│ ○ Create export file [Do it] │
└──────────────────────────────┘
```

## Components

- Checklist rows with [NomaBadge](../../01-design/components/NomaBadge.md)
- [ill_security_excellent](../../01-design/70-illustrations.md) at 5 stars

## States

Rating computed from weighted checks (see doc 18).

## Implementation

**Implemented** - `SecurityHealthScreen.kt` + `SecurityHealthViewModel.kt`.
