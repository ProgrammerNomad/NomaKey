> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 66 - Import Engine (Architecture)

Separate from user-facing [10-import-system](../02-phone/10-import-system.md).

## Pipeline

```text
Importer → Parser → Validator → ConflictResolver → Storage
```

## Components

| Component | Role | Code |
|-----------|------|------|
| Importer | File/QR/clipboard intake | **Partial** |
| Parser | Format-specific parse | `AuthenticatorImportParser` |
| Validator | `AccountValidation` | **Implemented** |
| ConflictResolver | Duplicate logic | **Planned** |
| Storage | Repository save | **Implemented** |

## Adding a Format

1. Implement `ImportParser` interface
2. Register in parser registry
3. Add tests
4. Update doc 10

## No UI in Engine

Parsers return `ImportResult` sealed class; UI handles display.
