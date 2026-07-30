> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 63 - Feature Flags

## Purpose

Solo-dev friendly toggles for experimental features.

## Flag Storage

`FeatureFlags` object reading from EncryptedSharedPreferences + BuildConfig overrides.

## Flags (Examples)

| Flag | Default (Release) | Default (Debug) |
|------|-------------------|-----------------|
| passkeys | off | off |
| nearby_transfer | off | on |
| watch_tiles | off | on |
| security_health_v2 | off | on |
| developer_mode | off | on |

## UI (Settings → Experimental)

```
Experimental
☐ Passkeys (future)
☐ Nearby Transfer
☐ Watch Tiles
☐ Security Health V2
```

## Rules

- Ship only when flag removed or default on
- Document each flag in PR
- No flags for security bypass

**Status: Planned**
