> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 32 - Phone Account Details

## Layout

```text
┌──────────────────────────────┐
│ ← GitHub                     │
│   user@github.com            │
│                              │
│      123 456                 │
│      ████████░░  23s         │
│                              │
│ Algorithm: SHA1 · 6 digits   │
│ Period: 30s                  │
│ Type: TOTP                   │
│                              │
│ Watch: Synced ✓              │
│ Backup: Included ✓           │
│ Created: Jan 15, 2026        │
│                              │
│ [Copy] [Edit] [Delete]       │
└──────────────────────────────┘
```

## Fields

| Field | Editable | Status |
|-------|----------|--------|
| OTP + countdown | No (generated) | **Implemented** |
| Issuer | Yes | **Planned** |
| Account name | Yes | **Planned** |
| Secret | Reveal + biometric | **Planned** |
| Algorithm/digits/period | Advanced edit | **Planned** |
| Watch sync status | Read-only | **Planned** |
| Backup status | Read-only | **Planned** |

## Actions

- Copy OTP - **Partial**
- Delete with confirm - **Implemented**
- HOTP: increment counter - **Partial**

Code: `AccountDetailScreen.kt` - **Partial**
