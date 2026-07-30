> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 17 - Notifications

## Policy: Never OTP Spam

NomaKey **never** displays OTP codes in notifications. Notification surface is an attack vector.

## Allowed Notifications

| Type | Purpose | Status |
|------|---------|--------|
| Backup reminder | Backup disabled >7 days | **Planned** |
| Watch sync failed | Retry prompt | **Planned** |
| Import complete | Summary (no secrets) | **Planned** |
| Security alert | Root detected, time drift | **Partial** |

## Channels

- `security` - high importance
- `sync` - default
- `general` - low

## Wear

Minimal notifications; prefer in-app sync UI ([39-wear-sync-ui](../03-wear/39-wear-sync-ui.md)).
