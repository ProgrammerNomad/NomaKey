> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 20 - Compose Navigation

## Nav Graph

```text
lock → account_list ↔ add_account
              ↓
        account_detail/{id}
              ↓
           settings
```

## Routes

| Constant | Pattern | Status |
|----------|---------|--------|
| LOCK | `lock` | **Implemented** |
| ACCOUNT_LIST | `account_list` | **Implemented** |
| ADD_ACCOUNT | `add_account` | **Implemented** |
| ACCOUNT_DETAIL | `account_detail/{accountId}` | **Implemented** |
| SETTINGS | `settings` | **Implemented** |

Code: `Routes.kt`, `NomaKeyNavHost.kt`

## App Lock Gate

If locked, start destination = LOCK; success → ACCOUNT_LIST.

## Deep Links (Planned)

- `nomakey://import?data=...`
- `nomakey://account/{id}`

## Predictive Back

Support Android 13+ predictive back gestures - **Planned**.

## Type Safety

Consider sealed class destinations with kotlinx.serialization - **Planned**.
