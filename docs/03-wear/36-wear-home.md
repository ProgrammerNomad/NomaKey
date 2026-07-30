> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 36 - Wear Home

## Layout (Round)

```text
        ┌─────────┐
       │  GitHub  │
       │ 123 456  │
       │  ▓▓▓░ 23s│
        └─────────┘
     ← swipe → next account
```

## Behaviors

| Gesture | Action | Status |
|---------|--------|--------|
| Swipe horizontal | Next/prev account | **Partial** |
| Tap | Copy OTP | **Planned** |
| Long press | Account menu | **Planned** |
| Crown scroll | Scroll list variant | **Planned** |

## Timer

Update OTP display every 1s; skip redraw if code unchanged - **Partial**.

## Empty State

"Sync from phone" CTA - **Partial**

## Shapes

| Shape | Layout |
|-------|--------|
| Round | Centered OTP, curved text |
| Square | Standard padding |
| Landscape | Larger OTP font - **Planned** |

Code: `WatchOtpScreen.kt` - **Partial**
