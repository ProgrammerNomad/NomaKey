> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 65 - Issuer Icon Pack

## Purpose

Visual recognition for 500+ accounts. Vector assets, auto-mapping, fallback avatar.

## Asset Format

- Vector Drawable XML in `phone/src/main/res/drawable/`
- Naming: `ic_issuer_github.xml`, `ic_issuer_google.xml`

## Auto-Mapping

```kotlin
// AccountIconResolver.kt
issuer.lowercase() → icon resource or letter avatar
```

**Status: Partial** - `AccountIconResolver.kt` exists; full pack Planned.

## Fallback

First letter of issuer on colored circle. Consistent hue from issuer hash.

## Initial Pack (Target)

GitHub, Google, Microsoft, Amazon, Facebook, Twitter/X, Dropbox, Stripe, AWS, Azure, Docker, Reddit, Discord, Slack

## Watch

Same icons at 32dp; simplified paths for round clips.

## Adding Icons

1. Add vector XML
2. Register in `AccountIconResolver`
3. Update this doc
