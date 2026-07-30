# ADR-005: No Custom Cloud / No Analytics SDKs

**Status:** Accepted  
**Date:** 2026-01-15

## Context

Authenticator apps handle the user's most sensitive credentials. Third-party analytics and custom sync servers increase trust risk and attack surface.

## Decision

**Zero telemetry.** No Firebase Analytics, Crashlytics (with PII), Mixpanel, or similar. No NomaKey-operated sync or account servers.

## Alternatives Considered

| Alternative | Why rejected |
|-------------|--------------|
| Opt-in analytics | Still embeds SDK; privacy policy burden |
| Anonymous crash reports | Acceptable only if fully local or OSS-reviewed - deferred |

## Consequences

### Positive
- Clear privacy story for Play Store Data Safety
- Smaller APK; no network dependency

### Negative
- Crash diagnosis relies on user reports and local logs ([64-diagnostics.md](../../02-phone/64-diagnostics.md))

## Related

- [14-security.md](../../04-security/14-security.md)
- [44-threat-model.md](../../04-security/44-threat-model.md)
