> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 48 - State Management

## Pattern

```text
UI → ViewModel → [UseCase] → Repository → Crypto → Storage
```

UseCase layer - **Planned**.

## ViewModels

| ViewModel | Screen | Status |
|-----------|--------|--------|
| AccountListViewModel | Home | **Implemented** |
| AddAccountViewModel | Add | **Implemented** |
| SettingsViewModel | Settings | **Implemented** |

## State holders

- `StateFlow` for UI state
- `collectAsStateWithLifecycle()` in Compose

## Offline

All reads/writes local; no network state needed.

## Cache

OTP codes computed on demand, not stored.

## Error State

`UiState` sealed class: Loading, Success, Error - **Partial**.
