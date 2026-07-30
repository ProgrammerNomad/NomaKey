> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 19 - Compose Design System

## Rule

Feature screens use **Noma*** composables - never raw Material `Button()` / `Card()` in feature code.

## Theme

```kotlin
NomaKeyTheme {
    // Material 3 color scheme + Noma tokens
}
```

Code: `phone/.../theme/Theme.kt`, `Color.kt`, `Type.kt` - **Implemented**

## Noma Components (Target)

| Component | Replaces | Status |
|-----------|----------|--------|
| NomaPrimaryButton | Button | **Planned** |
| NomaOutlinedButton | OutlinedButton | **Planned** |
| NomaDangerButton | Button (error) | **Planned** |
| NomaCard | Card | **Planned** |
| NomaOTPCard | Custom layout | **Partial** |
| NomaSearchBar | SearchBar | **Planned** |

Location: `phone/.../ui/components/` (future `common-ui` module)

## Migration Path

1. Create wrappers in `ui/components/`
2. Replace Material in screens one-by-one
3. Extract to `:common-ui` for watch reuse

See [05-design-system](../01-design/05-design-system.md), ADR-007 in [30-decision-log](../05-architecture/30-decision-log.md).
