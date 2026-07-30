> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 34 - Phone Onboarding

## Flow

```mermaid
flowchart LR
    W[Welcome] --> O[Offline First]
    O --> Watch[Watch Ready]
    Watch --> Perm[Permissions]
    Perm --> Done[Add First Account]
```

## Screens

| Step | Message | Status |
|------|---------|--------|
| Welcome | "Secure 2FA on your terms" | **Planned** |
| Offline First | No cloud, no account needed | **Planned** |
| Watch Ready | Phone + watch work independently | **Planned** |
| Permissions | Camera for QR (optional skip) | **Planned** |
| Done | FAB highlight → add account | **Planned** |

## Rules

- Show once (`onboarding_completed` pref)
- Skippable at any step
- Re-show from Settings - **Planned**

**Overall: Planned** - app launches directly to home today.
