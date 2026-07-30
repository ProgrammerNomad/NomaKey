> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 41 - Watch Battery

## Timer Policy

| Scenario | Update rate |
|----------|-------------|
| App foreground | 1 Hz |
| App background | Stop timer |
| Complication active | 1 Hz for favorite only |
| AOD | 1/15 Hz - **Planned** |

## Redraw Rules

- Skip recomposition if OTP string unchanged
- Use `derivedStateOf` for countdown
- No wake locks

## Sync Schedule

- On-demand only (no periodic background sync)
- Debounce 5s for batch account changes on phone

## Target

<2% battery per day with 10 accounts, 30min daily use.
