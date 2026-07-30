> Status: Planned
> Target: `phone/.../ui/components/NomaBadge.md`

---

# NomaBadge

Small status chip for sync, backup, security.

## API Sketch

```kotlin
@Composable
fun NomaBadge(
    text: String,
    variant: NomaBadgeVariant, // Success, Warning, Error, Neutral
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
)
```

## Variants

| Variant | Color | Example |
|---------|-------|---------|
| Success | Green | Synced |
| Warning | Amber | Backup off |
| Error | Red | Time drift |
| Neutral | Gray | 42 accounts |

## Accessibility

- Include variant in contentDescription: "Warning: Backup disabled"

## Do's

- Use on Devices screen and security health

## Don'ts

- More than 2 badges per card ( clutter)
