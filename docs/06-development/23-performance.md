> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 23 - Performance Budgets

| Metric | Target | Status |
|--------|--------|--------|
| Cold start | <300ms | **Not measured** |
| OTP generation | <1ms | **Met** (local HMAC) |
| Import 1000 accounts | <5s | **Not measured** |
| Home scroll (500 items) | 60fps | **Planned** |
| APK size (phone) | <15MB | **TBD** |
| Memory (500 accounts) | <80MB | **TBD** |
| Watch battery | <2%/day | **TBD** |

## Strategies

- LazyColumn + keys
- Avoid recompute OTP for off-screen items
- Debounce search input
- ProGuard/R8 shrink release builds
