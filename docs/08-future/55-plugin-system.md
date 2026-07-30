> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 55 - Plugin System

## Vision

Import/export plugins for enterprise and community formats.

## Architecture

```text
Plugin interface → Register at startup → UI lists available importers
```

## Examples

- 1Password OTP export
- Bitwarden JSON
- Custom enterprise CSV

## Security

Plugins run in-app sandbox; no network without user consent.

**Status: Planned** - post V1.
