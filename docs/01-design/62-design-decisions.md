> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 62 - Design Decisions (UX Log)

Separate from architecture ADRs ([30-decision-log](../05-architecture/30-decision-log.md)).

## DD-001: Cards vs List

**Decision:** Cards on home for OTP visibility.  
**Rationale:** Primary action is reading/copying code; cards show OTP inline.

## DD-002: Countdown Below OTP

**Decision:** Timer under code, not beside.  
**Rationale:** F-pattern scanning; code is primary.

## DD-003: Bottom Sheet vs Dialog for Add

**Decision:** Full-screen add flow (current); bottom sheet for quick add (future).  
**Rationale:** Manual entry needs keyboard space.

## DD-004: Biometric Before Export

**Decision:** Require biometric/PIN before export.  
**Rationale:** Export exposes all secrets.

## DD-005: Home Security Badges

**Decision:** Subtle banner, not modal.  
**Rationale:** Inform without blocking OTP access.

## DD-006: Undo Snackbar

**Decision:** 5-second undo for delete, unfavorite, rename.  
**Rationale:** Prevent accidental loss. **Planned.**

## DD-007: No OTP Notifications

**Decision:** Never push OTP codes.  
**Rationale:** Notification surface is attack vector. See [17-notifications](../02-phone/17-notifications.md).

## DD-008: Watch Swipe Navigation

**Decision:** Horizontal swipe between accounts (not phone-style list).  
**Rationale:** Small screen ergonomics.
