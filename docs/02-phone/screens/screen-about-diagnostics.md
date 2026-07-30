> Status: Reviewed

---

# Screen - About & Diagnostics

## Purpose

Version, license, copy diagnostics for support.

**Docs:** [64-diagnostics.md](../64-diagnostics.md)

## Wireframe

```text
┌──────────────────────────────┐
│ ← About                      │
│ NomaKey v1.0.0 (42)          │
│ MIT License · GitHub         │
│ [Copy diagnostics]           │
│ ─────────────────────────    │
│ App 1.0.0 · Android 15       │
│ Accounts: 42 · Encrypted OK  │
│ Backup: Enabled              │
│ Watch: Connected             │
└──────────────────────────────┘
```

## Components

- [NomaOutlinedButton](../../01-design/components/NomaPrimaryButton.md)
- 7-tap → developer mode (Planned)

## States

Diagnostics load async; no secrets in clipboard output.

## Implementation

**Implemented** - `AboutDiagnosticsScreen.kt`.
