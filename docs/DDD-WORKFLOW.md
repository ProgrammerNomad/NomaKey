# Documentation-Driven Development (DDD)

## Rule

**No feature is coded until its documentation exists and is reviewed.**

Linked from [CONTRIBUTING.md](../CONTRIBUTING.md).

## Workflow

```mermaid
flowchart LR
    Idea[Idea] --> Doc[Documentation]
    Doc --> UX[UX Review]
    UX --> Arch[Architecture Review]
    Arch --> Tasks[Task Breakdown]
    Tasks --> Impl[Implementation]
    Impl --> Test[Testing]
    Test --> Release[Release]
```

## Phase Gate: Documentation → Compose → Test

Implement UI directly from docs (no Figma required). After doc v4 screen/component specs exist:

```mermaid
flowchart LR
    DocsV4[docs_v4_specs] --> Compose[Jetpack_Compose_Implementation]
    Compose --> Test[Tests_and_a11y]
```

### Compose Implementation Checklist

- [ ] Uses Noma* components from `ui/components/` (ADR-007)
- [ ] Matches screen spec in `02-phone/screens/`
- [ ] Dark mode + TalkBack verified
- [ ] Wear parity if account-affecting
- [ ] Doc status updated after merge

Changelog conventions: [CHANGELOG-FORMAT.md](CHANGELOG-FORMAT.md). Git workflow: [52-git-workflow](06-development/52-git-workflow.md).

## When a Doc Must Exist

- **Before PR** for any new feature, screen, or protocol change
- **Before schema migration** - update [15-storage](05-architecture/15-storage.md) and [46-migration](04-security/46-migration.md)
- **Before watch-affecting change** - update or add `03-wear/` section

## Status Labels

| Label | Meaning |
|-------|---------|
| Draft | Written, not reviewed |
| Reviewed | Approved for implementation |
| Implemented | Matches code |
| Partial | Some sections implemented |

Mark sections **Implemented / Partial / Planned** inside each doc.

## Review Checklist

- [ ] UX matches [02-design-principles](01-design/02-design-principles.md)
- [ ] Security reviewed against [44-threat-model](04-security/44-threat-model.md)
- [ ] Wear parity documented (or explicit N/A)
- [ ] Account-centric model preserved ([15-storage](05-architecture/15-storage.md))
- [ ] Noma components, not raw Material ([19-compose-design-system](02-phone/19-compose-design-system.md))

## Recommended Time Investment

| Activity | % |
|----------|---|
| Architecture + documentation | **40%** |
| UX + design | **30%** |
| Implementation | **20%** |
| Testing, polish, release | **10%** |

OTP algorithm is small; **recovery, trust, and daily UX** are what users remember.

## Accessibility in the Dev Loop

Every new screen - **before PR merge**:

- TalkBack walkthrough
- Large font (200%)
- Dark mode
- Landscape (phone)
- Round + square watch (if wear)

See [54-testing-checklist](06-development/54-testing-checklist.md).

## Definition of Done

Features complete only per [67-definition-of-done](06-development/67-definition-of-done.md).
