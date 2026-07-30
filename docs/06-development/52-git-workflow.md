> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 52 - Git Workflow

## Branches

| Branch | Purpose |
|--------|---------|
| `main` | Production-ready |
| `feature/*` | New features |
| `fix/*` | Bug fixes |
| `release/*` | Release prep |

## Commits

Conventional style preferred: `feat:`, `fix:`, `docs:`, `test:`

## Versioning

Semantic versioning: MAJOR.MINOR.PATCH

## Tags

`v1.0.0` on release commits. Follow [CHANGELOG-FORMAT.md](../CHANGELOG-FORMAT.md).

## PR Requirements

- CI green
- Doc updates (DDD)
- [54-testing-checklist](54-testing-checklist.md) for UI changes
