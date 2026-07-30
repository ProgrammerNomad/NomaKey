> Status: Planned
> Target: `phone/.../ui/components/NomaSearchBar.kt`

---

# NomaSearchBar

Filter accounts on home. Debounced input.

## API Sketch

```kotlin
@Composable
fun NomaSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onFilterClick: (() -> Unit)? = null,
    placeholder: String = "Search accounts",
    modifier: Modifier = Modifier
)
```

## Visual States

| State | Appearance |
|-------|------------|
| Empty | Placeholder visible |
| Active | Clear (X) button shown |
| Filters active | Filter chip badge on icon |

## Smart Filters (Planned)

Tag, favorite, watch-only, backup-missing - via filter sheet.

## Accessibility

- `search` role
- Announce result count: "12 accounts found"

## Motion

Expand from icon in app bar (MotionMedium) on large lists.

## Do's

- Debounce 300ms before filter

## Don'ts

- Search secret values or OTP digits
