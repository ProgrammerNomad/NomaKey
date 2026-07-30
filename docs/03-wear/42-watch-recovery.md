> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 42 - Watch Recovery

## Scenarios

| Scenario | Recovery |
|----------|----------|
| Factory reset watch | Re-pair → sync from phone |
| New watch | Install app → sync from phone |
| Lost watch | Revoke: re-sync phone (secrets unchanged) |
| Broken watch | Replace → sync from phone |
| Phone lost, watch OK | **Watch still works** until secret rotation |
| Both lost | Google Backup restore phone → sync watch |

## Phone Lost - Watch Still Works

Critical UX message: watch remains independent authenticator.

## Re-Sync After Watch Replace

1. Install NomaKey on new watch
2. Open app → "Sync from phone"
3. Confirm on phone (biometric - **Planned**)
4. Encrypted transfer completes

## No Watch-Only Backup (V1)

Watch backup via phone sync only. Document limitation in [29-known-limitations](../08-future/29-known-limitations.md).
