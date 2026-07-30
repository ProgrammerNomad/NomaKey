> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 67 - Definition of Done

A feature is **complete** only when ALL apply:

## Checklist

- [ ] UI implemented (phone)
- [ ] Dark mode verified
- [ ] Accessibility checked (TalkBack, large font)
- [ ] Unit tests for business logic
- [ ] UI tests for critical paths (where feasible)
- [ ] **Wear support** if feature affects accounts - or documented N/A
- [ ] **Documentation updated** (DDD - relevant doc in `docs/`)
- [ ] Strings externalized for localization
- [ ] Performance acceptable (no jank on target devices)
- [ ] No known crashes in feature flow
- [ ] Lint/detekt clean
- [ ] [54-testing-checklist](54-testing-checklist.md) completed

## Exceptions

Document in PR why wear or tests deferred - requires follow-up issue.
