> Status: Partial
> Target: `phone/.../ui/icons/` + [AccountIconResolver.kt](../../phone/src/main/java/com/nomakey/authenticator/ui/icons/AccountIconResolver.kt)

---

# NomaAccountAvatar

Issuer icon or letter fallback.

## API Sketch

```kotlin
@Composable
fun NomaAccountAvatar(
    issuer: String,
    iconKey: String? = null,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier
)
```

## Logic

1. `iconKey` → drawable if set
2. Else map `issuer` via icon pack ([65-issuer-icon-pack.md](../65-issuer-icon-pack.md))
3. Fallback: first letter, hue from issuer hash

## Sizes

| Context | Size |
|---------|------|
| Phone card | 40dp |
| Phone detail | 56dp |
| Watch | 32dp |

## Accessibility

- `contentDescription = "$issuer icon"` or null if decorative beside text label

## Do's

- Circle clip always

## Don'ts

- Load remote URLs (offline-first)
