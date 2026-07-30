> Status: Reviewed
> Implementation: Planned
> Target: `phone/.../ui/components/NomaCard.kt`

---

# NomaCard

Surface container for account rows and settings groups.

## API Sketch

```kotlin
@Composable
fun NomaCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
)
```

## Tokens

| Property | Value |
|----------|-------|
| Corner radius | 12dp |
| Elevation | 1dp (0 in dark) |
| Padding | 16dp |
| Border | None (1dp outline in high contrast mode) |

## Visual States

| State | Appearance |
|-------|------------|
| Default | NomaSurface |
| Pressed | Ripple + elevation 2dp |
| Selected | Primary container tint 8% |

## Accessibility

- Clickable cards: role Button, merge descendants false for OTP text
- Group related settings with semantic heading

## Motion

Elevation animate MotionFast on press.

## Do's

- Use for OTP cards via [NomaOTPCard](NomaOTPCard.md) specialization

## Don'ts

- Nesting cards more than one level deep
