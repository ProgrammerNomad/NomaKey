# ADR-007: Noma Wrapper Components

**Status:** Accepted  
**Date:** 2026-01-15

## Context

Raw Material `Button()` / `Card()` in feature screens causes visual drift and makes global design updates expensive.

## Decision

Feature screens use **Noma*** composables (`NomaPrimaryButton`, `NomaOTPCard`, etc.) defined once in `ui/components/` (future `:common-ui`). No ad-hoc Material in feature code.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Material directly everywhere | Inconsistent; hard to rebrand |
| Custom View system | Conflicts with Compose ADR |

## Consequences

### Positive
- Single place for a11y, motion, tokens
- Specs in [01-design/components/](../../01-design/components/)

### Negative
- Upfront wrapper implementation before full migration

## Related

- [06-components.md](../../01-design/06-components.md)
- [69-motion-system.md](../../01-design/69-motion-system.md)
