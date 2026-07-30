> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 10 - Import System

User-facing import specification. Architecture: [66-import-engine](../05-architecture/66-import-engine.md).

## Sources

| Source | Format | Status |
|--------|--------|--------|
| QR scan | otpauth URI | **Implemented** |
| Google Authenticator | Migration URI | **Partial** |
| Aegis | JSON file | **Partial** |
| File picker | `.json`, `.txt` | **Partial** |
| Clipboard | otpauth string | **Planned** |

Code: `AuthenticatorImportParser.kt`

## Flow

Select source → parse → validate each account → conflict resolution → preview → import → summary

## Conflict Resolution

| Conflict | Options |
|----------|---------|
| Duplicate issuer+name | Skip / Replace / Keep both |
| Invalid secret | Skip with warning |
| Unsupported algo | Skip with warning |

**Status: Planned** for full conflict UI.

## Post-Import

- Trigger watch sync
- Show count imported/skipped
- Undo entire import - **Planned**
