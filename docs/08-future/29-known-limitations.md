> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 29 - Known Limitations

Intentional exclusions - prevents scope creep.

| Limitation | Reason |
|------------|--------|
| No cloud sync | Trust model |
| No SMS OTP | Insecure channel |
| No iOS V1 | Resource focus |
| No watch-only backup | Sync from phone |
| No browser extension V1 | Separate product surface |
| No push-based MFA | Requires server |
| No account recovery without backup/export | User responsibility |
| EncryptedSharedPreferences scale | Room planned for 1000+ |

Document new limitations here before closing as "won't fix".
