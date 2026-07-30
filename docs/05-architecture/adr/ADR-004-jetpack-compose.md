# ADR-004: Jetpack Compose

**Status:** Accepted  
**Date:** 2026-01-15

## Context

NomaKey targets Material 3 UI on phone and Wear OS with shared design language and rapid iteration.

## Decision

Use **Jetpack Compose** for all phone and watch UI. No XML layouts for feature screens.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| XML + Views | Slower iteration; dual UI stacks for wear |
| Flutter | Breaks native Keystore/Wear integration story |

## Consequences

### Positive
- Shared patterns between `:phone` and `:watch`
- Preview-driven development
- Compose Navigation for phone

### Negative
- Wear Compose still maturing; test on round/square hardware

## Related

- [19-compose-design-system.md](../../02-phone/19-compose-design-system.md)
- [20-compose-navigation.md](../../02-phone/20-compose-navigation.md)
