> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 02 - Design Principles

Behavioral design bible for phone and watch.

## Core Principles

1. **Security without friction** - Protect by default; don't punish normal use
2. **Offline always works** - No network-dependent UI states
3. **Account-centric** - User thinks in services (GitHub), not algorithms
4. **Undo everywhere** - Delete, import, rename recoverable via snackbar
5. **Watch parity** - If it affects accounts, consider watch impact
6. **No dark patterns** - No upsells, no fear-based nags

## UX Rules

| Rule | Rationale |
|------|-----------|
| OTP visible on home | Primary action is copy/use code |
| Countdown below OTP | Scan pattern: code first, timer second |
| Biometric before export | Sensitive action gate |
| Bottom sheets for add flow | Context preserved on home |
| Cards not dense lists | Touch targets; visual hierarchy |

## Noma Component Rule

Feature screens use `NomaPrimaryButton`, `NomaCard`, `NomaOTPCard` - **never** raw Material `Button()`/`Card()`. See [19-compose-design-system](../02-phone/19-compose-design-system.md).

## Accessibility

- 48dp minimum touch targets
- TalkBack labels on every interactive element
- Support 200% font scale
- Reduced motion respected

## Error Philosophy

- Explain what happened
- Offer one clear next action
- Never blame the user

## References

- [62-design-decisions](62-design-decisions.md)
- [05-design-system](05-design-system.md)
