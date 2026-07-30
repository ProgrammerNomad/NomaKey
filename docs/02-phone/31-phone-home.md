> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 31 - Phone Home (Engineering Deep Dive)

Exhaustive phone home spec. Product summary: [07-home-screen](07-home-screen.md). **Screen spec:** [screens/screen-home.md](screens/screen-home.md).

## Scrolling

- `LazyColumn` with stable keys (`account.id`)
- Virtual scroll for 500+ accounts - **Partial**
- Content padding bottom for FAB clearance

## Search

| Filter | Status |
|--------|--------|
| Issuer text | **Partial** |
| Account name | **Partial** |
| Tags | **Planned** |
| Favorites only | **Planned** |
| Watch-only accounts | **Planned** |
| Backup-missing | **Planned** |

## Swipe Actions (Planned)

- Swipe right: copy OTP
- Swipe left: delete (with undo)

## Refresh

OTP codes refresh every second via `LaunchedEffect` + timer. Pull-to-refresh for sync - **Planned**.

## Animation

- Countdown bar smooth linear animation
- Card enter: fade + slide - **Planned**
- Reduced motion: instant updates only

## Landscape / Tablet

| Layout | Behavior |
|--------|----------|
| Phone landscape | 2-column grid - **Planned** |
| Tablet | Master-detail: list + detail pane - **Planned** |
| Foldable | Adaptive width breakpoints - **Planned** |

## Accessibility

- OTP announced as grouped digits
- Countdown: "23 seconds remaining"
- FAB: "Add account"

Code: `AccountListScreen.kt`, `AccountListViewModel.kt` - **Partial**
