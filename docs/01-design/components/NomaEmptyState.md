> Status: Planned
> Target: `phone/.../ui/components/NomaEmptyState.md`

---

# NomaEmptyState

Illustration + message + CTA when no content.

## API Sketch

```kotlin
@Composable
fun NomaEmptyState(
    illustration: @Composable () -> Unit,
    title: String,
    description: String,
    action: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier
)
```

## Illustrations

Use assets from [70-illustrations.md](../70-illustrations.md).

## Examples

| Screen | Title | CTA |
|--------|-------|-----|
| Home | No accounts yet | Add account |
| Devices | No watch connected | Learn about watch |
| Import | No file selected | Choose file |

## Accessibility

- Illustration decorative (`null` description)
- Title as heading

## Motion

Illustration fade-in MotionSlow on first display.

## Do's

- Always offer one clear next action

## Don'ts

- Empty state without CTA on primary flows
