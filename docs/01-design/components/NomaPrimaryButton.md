> Status: Reviewed
> Implementation: Implemented
> Target: `phone/.../ui/components/NomaPrimaryButton.kt`

---

# NomaPrimaryButton

Primary call-to-action. Wraps Material 3 `Button` with Noma tokens.

## API Sketch

```kotlin
@Composable
fun NomaPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    icon: ImageVector? = null
)
```

## Variants

| Variant | Composable | Use |
|---------|------------|-----|
| Primary | `NomaPrimaryButton` | Save, Continue, Sync |
| Outlined | `NomaOutlinedButton` | Cancel, Secondary |
| Danger | `NomaDangerButton` | Delete, Wipe |

## Visual States

| State | Appearance |
|-------|------------|
| Default | NomaPrimary fill, onPrimary text |
| Pressed | 8% overlay, scale 0.98 |
| Disabled | 38% opacity |
| Loading | CircularProgressIndicator replaces icon; text optional |

## Accessibility

- Min height 48dp
- `contentDescription` only if icon-only
- Loading: announce "Loading"

## Motion

Press: scale [MotionFast](69-motion-system.md). Loading crossfade MotionFast.

## Do's

- One primary button per screen footer
- Use for destructive confirm only with Danger variant

## Don'ts

- Raw `Button()` in feature screens (ADR-007)
- Two primary buttons competing for attention
