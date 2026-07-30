> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 51 - Coding Guidelines

## Naming

- Kotlin idioms: camelCase functions, PascalCase types
- ViewModels: `FeatureViewModel`
- Screens: `FeatureScreen`

## Compose

- Stateless composables where possible
- State hoisted to ViewModel
- Preview functions for components

## Files

- One public screen per file
- Group by feature, not layer (in phone module)

## KDoc

Public APIs in `:core` require KDoc.

## Lint

- Android Lint + detekt in CI
- Fix warnings before merge

## Security

- Never log secrets
- No hardcoded keys
- Use `EncryptedSharedPreferences` for sensitive data
