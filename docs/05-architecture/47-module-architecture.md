> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 47 - Module Architecture

## Current Modules

```text
:core          ← shared domain, crypto, OTP
:phone         ← Android phone app (depends :core)
:watch         ← Wear OS app (depends :core)
```

`settings.gradle.kts` - **Implemented**

## Dependency Rules

- `:core` has no Android UI dependencies
- `:phone` and `:watch` do not depend on each other
- Shared UI → future `:common-ui`

## Future Extractions

| Module | Contents |
|--------|----------|
| `:common-ui` | Noma* composables |
| `:scanner` | QR/camera |
| `:backup` | Export/import |
| `:sync` | Wear Data Layer |

## Package Structure

```text
com.nomakey.authenticator
├── core.model
├── core.crypto
├── core.otp
├── core.sync
├── ui (phone)
├── watch (wear)
└── security
```
