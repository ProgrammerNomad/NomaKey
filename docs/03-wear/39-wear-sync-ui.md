> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 39 - Wear Sync UI

## States

```mermaid
stateDiagram-v2
    [*] --> Waiting
    Waiting --> Receiving: Phone sends
    Receiving --> Decrypting
    Decrypting --> Imported
    Imported --> Done
    Decrypting --> Error
    Error --> Waiting: Retry
```

## Screen Copy

| State | User sees |
|-------|-----------|
| Waiting | "Waiting for phone..." |
| Receiving | "Receiving accounts..." |
| Decrypting | "Securing accounts..." |
| Imported | "42 accounts ready" |
| Error | "Sync failed - tap to retry" |

## Triggers

- Auto on first launch if empty
- Manual from phone Settings

**Status: Planned** - sync happens in background today.
