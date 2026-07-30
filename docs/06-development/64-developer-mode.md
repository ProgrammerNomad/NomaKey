> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 64 - Developer Mode

Hidden screen for developers. User diagnostics: [64-diagnostics](../02-phone/64-diagnostics.md).

## Entry

7 taps on version in Settings → About.

## Tools

| Tool | Purpose |
|------|---------|
| DB viewer | List accounts (masked secrets) |
| Export logs | Audit log dump |
| Test OTP | Generate for sample secret |
| Time offset | Simulate drift |
| Sync debug | Force push/pull |
| Encryption test | Round-trip encrypt |
| Benchmark | Import 1000 accounts |

## Safety

- Debug builds only OR flag-gated
- Never expose full secrets without confirm
- Not shipped prominently in release

**Status: Planned**
