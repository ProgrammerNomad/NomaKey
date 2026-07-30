> Status: Partial
> Implementation: Partial (inline in AccountListScreen)
> Target: `phone/.../ui/components/NomaOTPCard.kt`

---

# NomaOTPCard

Primary home screen element - issuer, OTP, countdown.

## API Sketch

```kotlin
@Composable
fun NomaOTPCard(
    account: Account,
    otp: String,
    secondsRemaining: Int,
    onCopy: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
)
```

## Layout

```text
┌─────────────────────────────┐
│ [Avatar] Issuer             │
│          account@email.com  │
│          123 456            │
│          ████████░░  23s    │
└─────────────────────────────┘
```

## Visual States

| State | Appearance |
|-------|------------|
| Default | Full OTP visible |
| Urgent (<5s) | Countdown bar turns amber/red |
| Copied | Brief "Copied" overlay 1s |
| Disabled | Grayed (HOTP exhausted) |

## Accessibility

- OTP: `123 456` spaced for TalkBack
- "GitHub, user@email.com, code 1 2 3 4 5 6, 23 seconds remaining"
- Copy action: "Copy verification code"

## Motion

OTP digit crossfade [MotionFast](../69-motion-system.md). Countdown linear.

## Haptics

Copy: optional [CONTEXT_CLICK](../71-haptics.md) - off by default.

## Do's

- Tap anywhere on card to copy (primary action)

## Don'ts

- Hide OTP behind reveal tap on home (detail screen only for secret)
