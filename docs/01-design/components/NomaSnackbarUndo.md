> Status: Planned
> Target: `phone/.../ui/components/NomaSnackbarUndo.md`

---

# NomaSnackbarUndo

Material snackbar wrapper with standardized Undo action.

## API Sketch

```kotlin
@Composable
fun NomaSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier
)

// Show via:
// snackbarHostState.showSnackbar(
//   message = "Account deleted",
//   actionLabel = "Undo",
//   duration = SnackbarDuration.Short // 5s effective for undo
// )
```

## Undo Actions

| Action | Undo behavior |
|--------|---------------|
| Delete account | Restore from buffer |
| Unfavorite | Restore flag |
| Rename | Restore old name |
| Import batch | Rollback transaction |

## Accessibility

- Announce message + "Undo available"
- Undo: "Undo delete"

## Motion

Slide up [MotionFast](../69-motion-system.md).

## Haptics

Undo tap: [CLOCK_TICK](../71-haptics.md).

## Do's

- 5 second window per [62-design-decisions.md](../62-design-decisions.md)

## Don'ts

- Undo for export (irreversible once shared)
