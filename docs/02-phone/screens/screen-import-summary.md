> Status: Reviewed

---

# Screen - Import Summary

## Purpose

Post-import results and next steps.

## Wireframe

```text
┌──────────────────────────────┐
│      [ill_import_done]       │
│   Import complete            │
│   10 added · 2 skipped       │
│   Sync to watch?             │
│ [Sync now]  [Done]           │
└──────────────────────────────┘
```

## Components

- [NomaEmptyState](../../01-design/components/NomaEmptyState.md) variant (success)
- [NomaPrimaryButton](../../01-design/components/NomaPrimaryButton.md)

## States

Success only; errors stay on preview screen.

## Haptics

Import complete: [CONFIRM](../../01-design/71-haptics.md)

## Illustration

[ill_import_done](../../01-design/70-illustrations.md)

## Implementation

**Implemented** - `ImportSummaryScreen.kt`.
