# ADR-006: Account-Centric Domain Model

**Status:** Accepted  
**Date:** 2026-01-15

## Context

Users think in services (GitHub, Google), not OTP algorithms. Identity Security Hub roadmap requires extending beyond TOTP without schema rewrite.

## Decision

**Account** is the primary domain entity. OTP/HOTP is one credential type on an account. Future: recovery codes, passkeys, notes attach to Account.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| OTP-entry-centric model | Blocks passkeys/recovery codes |
| Separate apps per credential type | Fragments UX |

## Consequences

### Positive
- Unified home screen and watch sync
- Schema extensibility in [15-storage.md](../15-storage.md)

### Negative
- Room migration must preserve account IDs

## Related

- [08-account-management.md](../../02-phone/08-account-management.md)
- [78-account-enhancements.md](../../08-future/78-account-enhancements.md)
