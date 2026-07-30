> Status: Planned
> Target: `phone/.../ui/components/NomaSecurityBanner.md`

---

# NomaSecurityBanner

Dismissible home/settings banner for actionable security issues.

## API Sketch

```kotlin
@Composable
fun NomaSecurityBanner(
    message: String,
    actionLabel: String,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
    severity: BannerSeverity,
    modifier: Modifier = Modifier
)
```

## Variants

| Severity | Example | Action |
|----------|---------|--------|
| Warning | Backup disabled | Open settings |
| Error | Time incorrect | Date & time |
| Info | Root detected | Learn more |

## Accessibility

- Role: alert for Error; status for Info
- Dismiss: "Dismiss backup warning"

## Motion

Slide down enter, slide up exit [MotionMedium](../69-motion-system.md).

## Do's

- Max one banner visible at a time (priority queue)

## Don'ts

- Block OTP interaction with modal overlay
