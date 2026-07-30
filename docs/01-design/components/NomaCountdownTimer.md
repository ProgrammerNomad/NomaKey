> Status: Partial
> Target: `phone/.../ui/components/NomaCountdownTimer.md`

---

# NomaCountdownTimer

Linear or circular TOTP period indicator.

## API Sketch

```kotlin
@Composable
fun NomaCountdownTimer(
    secondsRemaining: Int,
    period: Int = 30,
    style: TimerStyle = TimerStyle.Linear,
    modifier: Modifier = Modifier
)
```

## Styles

| Style | Use |
|-------|-----|
| Linear | Phone OTP card bottom bar |
| Circular | Watch, complications |

## Visual States

| State | Appearance |
|-------|------------|
| Normal | Primary color progress |
| Urgent (<5s) | Error/amber color |
| Reduce motion | Numeric seconds only, no animation |

## Accessibility

- "23 seconds remaining" - update max 1/min unless focused

## Motion

Linear: `LinearProgressIndicator` animated progress. See [69-motion-system.md](../69-motion-system.md).

## Do's

- Sync with system clock, not frame count drift

## Don'ts

- Sub-second updates (battery waste)
