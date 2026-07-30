# ADR-008: Identity Security Hub Extensibility

**Status:** Accepted  
**Date:** 2026-01-15

## Context

V1 ships as an authenticator, but product vision is an **Identity Security Hub** (passkeys, security keys, recovery codes). Architecture must not lock to OTP forever.

## Decision

Package remains `com.nomakey.authenticator`; product name **NomaKey** grows via account types, modules, and docs - not a rebrand or fork.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Separate passkey app | Splits user trust and backup story |
| OTP-only forever | Limits differentiation vs Aegis/Google |

## Consequences

### Positive
- Roadmap in [28-roadmap.md](../../08-future/28-roadmap.md)
- Feature flags for experiments ([63-feature-flags.md](../63-feature-flags.md))

### Negative
- Schema and UI must plan for multi-credential accounts early

## Related

- [01-project-overview.md](../../00-product/01-project-overview.md)
- [28-roadmap.md](../../08-future/28-roadmap.md)
