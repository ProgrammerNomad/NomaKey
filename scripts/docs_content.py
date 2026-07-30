"""Remaining NomaKey documentation content (58 docs; first 12 live in generate_docs.py)."""

REMAINING_DOCS = {

# ===========================================================================
# 02-phone
# ===========================================================================

"02-phone/07-home-screen.md": """# 07 - Home Screen

Primary surface: browse accounts, copy OTP, search, add accounts.

## Layout

```text
┌─────────────────────────────────┐
│ NomaKey          [search] [⚙]   │
│ ⚠ Backup disabled - Fix          │  ← NomaSecurityBanner (Planned)
├─────────────────────────────────┤
│ ┌─────────────────────────────┐ │
│ │ [G] GitHub                  │ │
│ │     dev@nomakey.com         │ │
│ │     482 193    ████░ 18s    │ │
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │ [A] AWS                     │ │
│ │     root                    │ │
│ │     901 442    ██░░  4s     │ │
│ └─────────────────────────────┘ │
│                          [+]    │
└─────────────────────────────────┘
```

## Behavior

| Action | Result | Status |
|--------|--------|--------|
| Tap card | Copy OTP to clipboard | **Implemented** - `ClipboardHelper` |
| Tap issuer row | Open account detail | **Implemented** |
| FAB | Navigate to add account | **Implemented** |
| Search | Filter by issuer/name | **Partial** - basic filter |
| Pull refresh | Regenerate visible OTPs | **Planned** |
| Long-press | Quick actions menu | **Planned** |

## ViewModel

`AccountListViewModel` loads accounts from `SecretEncryption.getAllAccounts()`, generates TOTP via `TotpGenerator`, ticks countdown every second.

## Empty State

First launch shows illustration + "Add your first account" CTA. See [34-phone-onboarding](34-phone-onboarding.md).

## Security Banner

When backup disabled or time drift detected, show dismissible banner linking to Settings. Sources: `TimeDriftChecker`, backup prefs.

**Status: Planned** - partial messaging in `SettingsViewModel`.

## Performance

- List virtualization via `LazyColumn`
- OTP regeneration only for visible items
- Target: 60fps scroll with 200+ accounts

## Cross-References

- Screen spec: [31-phone-home](31-phone-home.md)
- Components: [06-components](../01-design/06-components.md)
- Navigation: [20-compose-navigation](20-compose-navigation.md)
- Code: `phone/.../ui/screens/AccountListScreen.kt`
""",

"02-phone/08-account-management.md": """# 08 - Account Management

CRUD lifecycle for OTP accounts from creation through deletion.

## Account Model

```kotlin
// core/.../model/Account.kt
data class Account(
    val id: String,
    val issuer: String,
    val accountName: String,
    val secret: String,      // Base32
    val otpType: OtpType,    // TOTP | HOTP
    val digits: Int = 6,
    val period: Int = 30,
    val counter: Long = 0,
    val algorithm: Algorithm = Algorithm.SHA1,
    val group: String? = null,
    val tags: List<String> = emptyList(),
    val iconKey: String? = null
)
```

## Create

| Entry | Flow | Status |
|-------|------|--------|
| QR scan | Parse otpauth → preview → save | **Partial** - [09-qr-scanner](09-qr-scanner.md) |
| Manual | Form validation → save | **Implemented** - `AddAccountScreen` |
| Import | Batch create | **Partial** - [10-import-system](10-import-system.md) |

Validation rules in `AccountValidation.kt`.

## Read

- List: home screen
- Detail: [32-phone-account-details](32-phone-account-details.md)
- Search/filter on home

## Update

| Field | Editable | Status |
|-------|----------|--------|
| Issuer | Yes | **Partial** |
| Account name | Yes | **Partial** |
| Secret | No (security) | By design |
| Tags/group | Yes | **Planned** |
| Icon override | Yes | **Planned** - `AccountIconResolver` |

## Delete

Detail → Delete → Confirm dialog → `SecretEncryption.deleteAccount()` → watch sync push.

**Undo snackbar: Planned** (DD-006 in [62-design-decisions](../01-design/62-design-decisions.md)).

## Duplicate Detection

On save, check issuer + accountName combination. Warn user; allow override.

**Status: Partial** - basic check in `AddAccountViewModel`.

## Watch Impact

Every mutation triggers `WatchSyncManager.sendAccount()` or `sendAllAccounts()`. See [13-watch-sync](../03-wear/13-watch-sync.md).

## Repository Layer

Long-term: all persistence through `AccountRepository`. See [50-repository-pattern](../05-architecture/50-repository-pattern.md).

**Current:** `SecretEncryption` called directly from ViewModels - **Partial** migration.
""",

"02-phone/09-qr-scanner.md": """# 09 - QR Scanner

Camera-based otpauth URI capture for fast account onboarding.

## Supported URIs

```text
otpauth://totp/Issuer:account?secret=BASE32&issuer=Issuer&algorithm=SHA1&digits=6&period=30
otpauth://hotp/Issuer:account?secret=BASE32&counter=0
```

Parsed by `OtpAuthParser` in `:core`; phone module wraps camera UI.

## Flow

```mermaid
flowchart LR
    A[FAB] --> B[Scanner]
    B --> C{Valid URI?}
    C -->|Yes| D[Preview]
    C -->|No| E[Error + Retry]
    D --> F[Save]
    F --> G[Watch Sync]
```

## Implementation

| Component | File | Status |
|-----------|------|--------|
| Camera preview | `phone/.../qr/QrScanner.kt` | **Partial** |
| ML Kit decode | CameraX + Barcode Scanning | **Implemented** |
| URI parse | `core/.../otp/OtpAuthParser.kt` | **Implemented** |
| Permission gate | Camera runtime permission | **Partial** - [35-phone-permissions](35-phone-permissions.md) |

## Error Handling

| Error | User Message | Recovery |
|-------|--------------|----------|
| Invalid QR | "Not a valid authenticator code" | Retry scan |
| Camera denied | "Camera access needed" | Open settings / manual entry |
| Duplicate account | "Account already exists" | View existing or override |
| Unsupported algo | "Algorithm not supported" | Manual entry with note |

## Security

- No network upload of scanned content
- Preview shows issuer/name only - secret masked
- Screenshot blocking on preview screen - `ScreenshotBlocker`

## Google Authenticator Migration QR

Multi-account migration URIs (`otpauth-migration://`) routed to [10-import-system](10-import-system.md) via `AuthenticatorImportParser`.

## Future

- Gallery import from saved QR image - **Planned**
- Batch scan mode - **Planned**
- Torch toggle - **Partial**
""",

"02-phone/10-import-system.md": """# 10 - Import System

Bulk account ingestion from other authenticators and otpauth sources.

## Supported Formats

| Format | Parser | Status |
|--------|--------|--------|
| otpauth URI (single) | `OtpAuthParser` | **Implemented** |
| Google Auth migration | `AuthenticatorImportParser` | **Partial** |
| Aegis JSON | `AuthenticatorImportParser` | **Partial** |
| NomaKey export JSON | `SecretEncryption.deserializeAccounts` | **Implemented** |
| Plain CSV | - | **Planned** |

Code: `phone/.../import/AuthenticatorImportParser.kt`

## Import Flow

1. User selects file or pastes URI
2. Parser extracts `List<Account>`
3. Conflict resolution UI (skip / replace / keep both)
4. Batch save via `SecretEncryption.saveAccount()`
5. `WatchSyncManager.sendAllAccounts()`
6. Summary snackbar with count

**Status: Partial** - parser exists; full UI flow incomplete.

## Conflict Rules

| Scenario | Default | Override |
|----------|---------|----------|
| Same id | Skip | Replace |
| Same issuer+name, different secret | Warn | Replace |
| New account | Import | - |

## Schema Version

Imports must match `SecretEncryption.CURRENT_SCHEMA_VERSION`. Migrations handled by [46-migration](../04-security/46-migration.md).

## Engine Architecture

See [66-import-engine](../05-architecture/66-import-engine.md) for modular parser registry design.

## Security

- File picker only - no cloud fetch
- Validate Base32 secrets before save
- Cap batch size at 500 accounts (Planned)
- Biometric gate for import from untrusted source - **Planned**

## Testing

Unit tests for parsers in `core/src/test/.../OtpAuthParserTest.kt`. Import integration tests **Planned**.

## Cross-References

- Export counterpart: [11-export-system](11-export-system.md)
- User flow: [03-user-flows](../00-product/03-user-flows.md)
""",

"02-phone/11-export-system.md": """# 11 - Export System

User-initiated encrypted backup file for manual recovery and device migration.

## Export Format

Versioned JSON produced by `SecretEncryption.exportAccountsJson()`:

```json
{
  "schemaVersion": 1,
  "accounts": [
    {
      "id": "uuid",
      "issuer": "GitHub",
      "accountName": "dev@nomakey.com",
      "secret": "BASE32SECRET",
      "otpType": "TOTP",
      "digits": 6,
      "period": 30,
      "algorithm": "SHA1"
    }
  ]
}
```

## Flow

Settings → Export → Biometric auth → Generate JSON → Android share sheet → user saves to Drive/USB.

| Step | Status |
|------|--------|
| JSON generation | **Implemented** |
| Biometric gate | **Planned** - DD-004 |
| Share sheet | **Partial** |
| Optional password wrap | **Planned** |

## Security Requirements

1. **Biometric/PIN required** before export (design decision DD-004)
2. Clipboard must NOT receive export payload
3. Warn user: "Anyone with this file can generate your codes"
4. Screenshot blocking during export preview

## vs Android Backup

| | Export | Android Backup |
|---|--------|----------------|
| Trigger | Manual | Automatic (OS) |
| Format | JSON file | Encrypted blob |
| Cross-app | Yes | NomaKey only |
| See | [12-backup-system](../04-security/12-backup-system.md) | |

## Import Round-Trip

Export → Import on new device must preserve all fields. Regression test in [54-testing-checklist](../06-development/54-testing-checklist.md).

## Implementation

`BackupManager.kt` handles export orchestration on phone module.

**Status: Partial** - core serialization done; UX flow incomplete.
""",

"02-phone/17-notifications.md": """# 17 - Notifications

Notification policy for NomaKey - minimal surface by design.

## Core Rule

**Never display OTP codes in notifications.** OTP in notification shade is an attack vector (shoulder surfing, notification listeners).

Design decision DD-007 in [62-design-decisions](../01-design/62-design-decisions.md).

## Allowed Notifications

| Type | Purpose | Status |
|------|---------|--------|
| Backup reminder | "Enable backup for recovery" | **Planned** |
| Watch sync failure | "Watch sync failed - tap to retry" | **Planned** |
| Time drift alert | "Device time may be incorrect" | **Planned** |
| Security health | Actionable recommendations | **Planned** |
| App update | Play Store channel only | **Planned** |

## Disallowed

- OTP codes
- Account secrets or partial secrets
- Export file contents
- Analytics/engagement nags

## Channels (Android 8+)

| Channel ID | Name | Importance |
|------------|------|------------|
| `security` | Security Alerts | HIGH |
| `sync` | Watch Sync | DEFAULT |
| `general` | General | LOW |

## Implementation

No `NotificationManager` usage in V1 codebase yet.

**Status: Draft** - policy defined; implementation Planned for V1.1.

## User Control

Settings → Notifications → toggle per channel. Respects system DND.

See [33-phone-settings](33-phone-settings.md).

## Wear OS

Watch notifications limited to sync status - no OTP. See [39-wear-sync-ui](../03-wear/39-wear-sync-ui.md).
""",

"02-phone/18-security-health.md": """# 18 - Security Health Dashboard

Actionable security posture view - flagship differentiator (Planned V1.1).

## Purpose

Answer: "Am I doing the right things to stay secure?"

Complements [68-device-awareness](../00-product/68-device-awareness.md) with account-level checks.

## Health Checks

| Check | Source | Weight |
|-------|--------|--------|
| App lock enabled | `AppLockManager` | High |
| Biometric configured | `BiometricAuth` | Medium |
| Backup enabled | Android Backup API | High |
| Recent export exists | Export prefs | Medium |
| Device time accurate | `TimeDriftChecker` | High |
| Root detected | `RootDetector` | Medium |
| Watch synced recently | `WatchSyncManager` | Low |
| Weak/reused issuers | Heuristic | **Planned** |

## Score Model

```text
Overall: ★★★★☆ Good (82/100)

✓ App lock enabled
✓ Time sync OK
⚠ Backup disabled - Fix
⚠ No export in 90 days - Export now
```

## Entry Points

- Home security banner (top)
- Settings → Security Health
- [33-phone-settings](33-phone-settings.md) summary row

## Implementation

**Status: Draft / Planned.**

Partial data already available:
- `TimeDriftChecker` - time drift
- `RootDetector` - root status
- `WatchSyncManager.getLastSyncMessage()` - sync status
- Settings backup messaging in `SettingsViewModel`

## UI Components

Reuse `NomaSecurityBanner`, `NomaCard` from [19-compose-design-system](19-compose-design-system.md).

## Non-Goals (V1)

- Account breach lookup (HIBP-style)
- Password strength (not a password manager)
""",

"02-phone/19-compose-design-system.md": """# 19 - Compose Design System (Phone)

Jetpack Compose implementation of Noma visual language on phone module.

## Theme Stack

```text
NomaKeyTheme
├── Color.kt      - NomaPrimary, surfaces, OTP urgent
├── Type.kt       - OTP mono, titles, captions
└── Theme.kt      - Material 3 colorScheme + shapes
```

Package: `com.nomakey.authenticator.ui.theme`

## Noma Wrappers (Target)

| Component | Replaces | Status |
|-----------|----------|--------|
| `NomaPrimaryButton` | `Button` | **Planned** |
| `NomaOutlinedButton` | `OutlinedButton` | **Planned** |
| `NomaDangerButton` | Destructive actions | **Planned** |
| `NomaCard` | `Card` | **Planned** |
| `NomaOTPCard` | Account list item | **Partial** - inline in `AccountListScreen` |
| `NomaSearchBar` | Search field | **Planned** |
| `NomaSecurityBanner` | Custom banner | **Planned** |

Rule from [02-design-principles](../01-design/02-design-principles.md): feature screens use Noma components, not raw Material.

## Current State

Screens use Material 3 directly with theme tokens applied.

**Status: Partial** - theme exists; component library migration in progress.

## Preview Support

Every Noma component must have `@Preview` for light/dark/large font.

## Spacing & Layout

Follow tokens from [05-design-system](../01-design/05-design-system.md):
- Screen padding: 16dp
- Card gap: 8dp
- FAB margin: 16dp

## Migration Plan

1. Extract OTP card from `AccountListScreen` → `NomaOTPCard`
2. Wrap buttons in Settings/Add flows
3. Add lint rule (Detekt/custom) blocking raw Material in `ui/screens/`

## References

- Catalog: [06-components](../01-design/06-components.md)
- Wear equivalent: [38-wear-components](../03-wear/38-wear-components.md)
""",

"02-phone/20-compose-navigation.md": """# 20 - Compose Navigation

Type-safe navigation graph for the phone app.

## Routes

```kotlin
// phone/.../navigation/Routes.kt
object Routes {
    const val LOCK = "lock"
    const val ACCOUNT_LIST = "account_list"
    const val ADD_ACCOUNT = "add_account"
    const val ACCOUNT_DETAIL = "account_detail/{accountId}"
    const val SETTINGS = "settings"

    fun accountDetail(accountId: String) = "account_detail/$accountId"
}
```

## NavHost

`NomaKeyNavHost.kt` wires routes to composables:

| Route | Screen | Status |
|-------|--------|--------|
| `lock` | `LockScreen` | **Implemented** |
| `account_list` | `AccountListScreen` | **Implemented** |
| `add_account` | `AddAccountScreen` | **Implemented** |
| `account_detail/{id}` | `AccountDetailScreen` | **Implemented** |
| `settings` | `SettingsScreen` | **Implemented** |

## Start Destination Logic

```text
App launch → AppLockManager.isLocked?
  ├─ Yes → LOCK
  └─ No  → ACCOUNT_LIST
```

Handled in `MainActivity` + `NomaKeyNavHost`.

## Navigation Patterns

- **Single top** for home/settings to prevent stack buildup
- **Pop up to** home when adding account completes
- No nested graphs yet - flat structure sufficient for V1

## Deep Links (Planned)

| URI | Route |
|-----|-------|
| `nomakey://import?data=...` | Import handler |
| `nomakey://account/{id}` | `account_detail/{id}` |

Register in `AndroidManifest.xml` when implemented.

## App Lock Integration

When app backgrounds, `AppLockManager` sets locked flag. On resume, navigate to LOCK.

**Status: Implemented** - core graph complete; deep links Planned.

## Cross-References

- IA: [04-information-architecture](../01-design/04-information-architecture.md)
- Wear nav: [37-wear-navigation](../03-wear/37-wear-navigation.md)
""",

"02-phone/31-phone-home.md": """# 31 - Phone Home Screen (Spec)

Detailed screen specification for the account list home.

## Wireframe

```text
┌──────────────────────────────────────┐
│ ☰  NomaKey              🔍  ⚙       │
├──────────────────────────────────────┤
│ [Security Banner - dismissible]      │
├──────────────────────────────────────┤
│ ┌──────────────────────────────────┐│
│ │ (G) GitHub · dev@nomakey.com      ││
│ │       482 193                     ││
│ │       ████████░░░░  18s           ││
│ └──────────────────────────────────┘│
│ ┌──────────────────────────────────┐│
│ │ (A) AWS · root                    ││
│ │       901 442                     ││
│ │       ██░░░░░░░░░░   4s  ⚠       ││
│ └──────────────────────────────────┘│
│                                      │
│                               (+)    │
└──────────────────────────────────────┘
```

## Interactions

| Gesture | Action | Status |
|---------|--------|--------|
| Tap OTP area | Copy code | **Implemented** |
| Tap card body | Open detail | **Implemented** |
| Tap search | Expand search bar | **Partial** |
| Tap settings | Navigate to settings | **Implemented** |
| FAB | Add account | **Implemented** |
| Swipe card | Delete (with undo) | **Planned** |

## States

| State | UI |
|-------|-----|
| Loading | Shimmer placeholders |
| Empty | `NomaEmptyState` + CTA |
| Populated | Account cards |
| Search active | Filtered list |
| Time drift | Banner + urgent countdown styling |
| Locked | Redirect to lock screen |

## Tablet / Adaptive (Planned)

Master-detail: list pane (40%) + detail pane (60%) on width ≥ 840dp.

## Code

- Screen: `phone/.../ui/screens/AccountListScreen.kt`
- ViewModel: `AccountListViewModel.kt`
- Icons: `AccountIconResolver.kt`

## Related

- Feature overview: [07-home-screen](07-home-screen.md)
- Components: [06-components](../01-design/06-components.md)
""",

"02-phone/32-phone-account-details.md": """# 32 - Phone Account Details

Single-account deep view: metadata, OTP, actions.

## Layout

```text
┌─────────────────────────────────┐
│ ←  GitHub                       │
├─────────────────────────────────┤
│         (G)                     │
│      GitHub                     │
│   dev@nomakey.com               │
│                                 │
│      482 193                    │
│      ████████░░  18s            │
│                                 │
│  [Copy Code]  [Share]           │
├─────────────────────────────────┤
│ Type:     TOTP                  │
│ Digits:   6                     │
│ Period:   30s                   │
│ Algorithm: SHA1                 │
│ Added:    Jan 15, 2026          │
├─────────────────────────────────┤
│ [Edit]  [Delete]                │
└─────────────────────────────────┘
```

## Actions

| Action | Behavior | Status |
|--------|----------|--------|
| Copy OTP | Clipboard + auto-clear timer | **Implemented** |
| Copy secret | Hidden behind biometric | **Planned** |
| Edit metadata | Inline or form | **Partial** |
| Delete | Confirm dialog | **Implemented** |
| Sync to watch | Manual push button | **Partial** |

## HOTP Accounts

Show counter value + "Next Code" button instead of countdown.

Uses `HotpGenerator` with incrementing counter stored in `Account.counter`.

## Code

- Screen: `phone/.../ui/screens/AccountDetailScreen.kt`
- Route: `Routes.accountDetail(id)`

## Security

- Screenshot blocking enabled on this screen
- Secret never shown in plain text without biometric gate

## Watch Note

Show sync status badge: "Synced to watch" / "Not synced". Data from `WatchSyncManager`.

See [13-watch-sync](../03-wear/13-watch-sync.md).
""",

"02-phone/33-phone-settings.md": """# 33 - Phone Settings

Central configuration hub for security, appearance, sync, and about.

## Sections

```text
Settings
├── Security
│   ├── App lock (toggle)
│   ├── Biometric unlock
│   └── Screenshot blocking
├── Appearance
│   ├── Theme (System/Light/Dark)
│   └── Dynamic color
├── Watch & Devices
│   ├── Sync all accounts
│   └── Last sync status
├── Backup & Export
│   ├── Android Backup status
│   └── Export accounts
├── Import
│   └── Import from file
├── Notifications (Planned)
├── Diagnostics (Planned)
└── About
    ├── Version
    ├── Open source licenses
    └── Privacy policy
```

## Implementation

| Section | Status |
|---------|--------|
| Security (lock/biometric) | **Partial** - `AppLockManager`, `BiometricAuth` |
| Appearance | **Partial** - theme toggle |
| Watch sync | **Partial** - `WatchSyncManager.getLastSyncMessage()` |
| Backup | **Partial** - `BackupManager` |
| Import/Export | **Partial** |
| Diagnostics | **Planned** - [64-diagnostics](64-diagnostics.md) |

## ViewModel

`SettingsViewModel.kt` aggregates status messages for backup, sync, and security state.

## Future: Device Awareness

"Watch & Devices" expands to full [68-device-awareness](../00-product/68-device-awareness.md) screen.

## Developer Mode

Hidden entry: tap version 7 times → [64-developer-mode](../06-development/64-developer-mode.md).

## Code

- Screen: `phone/.../ui/screens/SettingsScreen.kt`
- Route: `Routes.SETTINGS`
""",

"02-phone/34-phone-onboarding.md": """# 34 - Phone Onboarding

First-run experience guiding users from install to first OTP.

## Goals

1. Explain what NomaKey does (offline TOTP)
2. Prompt app lock setup (recommended, skippable)
3. Guide first account add (QR preferred)
4. Offer watch sync if Wear device paired

## Flow

```mermaid
flowchart TD
    A[Welcome] --> B[Privacy Promise]
    B --> C{Enable app lock?}
    C -->|Yes| D[Biometric Setup]
    C -->|Skip| E[Add First Account]
    D --> E
    E --> F{Watch paired?}
    F -->|Yes| G[Sync to Watch]
    F -->|No| H[Done → Home]
    G --> H
```

## Screens

| Step | Content | Status |
|------|---------|--------|
| Welcome | Logo + tagline | **Planned** |
| Privacy | No cloud, no telemetry | **Planned** |
| App lock | Biometric/PIN setup | **Partial** - lock exists, no wizard |
| First account | Embedded QR scanner | **Planned** |
| Watch offer | One-tap sync | **Planned** |
| Complete | Confetti + home | **Planned** |

## Skip Behavior

Every step skippable except implicit consent (Play Store install). Never block OTP access behind onboarding.

## Persistence

`SharedPreferences` key `onboarding_complete`. Check in `MainActivity` before showing wizard.

**Status: Draft** - no dedicated onboarding composables yet.

## References

- Permissions: [35-phone-permissions](35-phone-permissions.md)
- User flows: [03-user-flows](../00-product/03-user-flows.md)
- Design: [02-design-principles](../01-design/02-design-principles.md)
""",

"02-phone/35-phone-permissions.md": """# 35 - Phone Permissions

Runtime permission strategy - request only when needed, explain why.

## Required Permissions

| Permission | When Requested | Rationale |
|------------|----------------|-----------|
| `CAMERA` | First QR scan | Scan otpauth QR codes |
| `USE_BIOMETRIC` | App lock setup | Secure unlock |
| `USE_FINGERPRINT` | Legacy biometric | API < 28 fallback |
| `INTERNET` | Never required | Offline-first; Wear sync uses Google Play Services |

## Not Required

- Location, contacts, phone state, SMS, storage (SAF for import)

## Request Pattern

```text
User taps "Scan QR"
  → Check camera permission
    → Granted: open scanner
    → Denied: show rationale dialog
      → "Open Settings" or "Enter manually"
```

**Status: Partial** - camera permission handled in scanner; rationale UI incomplete.

## Manifest Declarations

`phone/src/main/AndroidManifest.xml`:
- `CAMERA` - QR scanning
- Biometric permissions - app lock

## Wear Permissions

Separate manifest in `:watch` module. See [35-phone-permissions](35-phone-permissions.md) vs watch manifest.

## Best Practices

1. Never request camera on app launch
2. Show inline rationale, not generic system dialog alone
3. Always offer manual entry fallback
4. Respect "Don't ask again" - deep link to app settings

## Testing

Manual test matrix in [54-testing-checklist](../06-development/54-testing-checklist.md).
""",

"02-phone/64-diagnostics.md": """# 64 - Diagnostics (Phone)

Internal diagnostics screen for troubleshooting sync, crypto, and device state.

## Access

Settings → About → tap "Diagnostics" (hidden behind developer mode or long-press version).

See [64-developer-mode](../06-development/64-developer-mode.md).

## Diagnostic Panel

```text
Diagnostics
─────────────────────────
App version:     1.0.0 (42)
Schema version:  1
Account count:   47
Keystore:        OK
Time drift:      +0s (OK)
Root detected:   No
Watch last sync: 2 min ago (47 accounts)
Backup rules:    Enabled
─────────────────────────
[Copy Debug Info]  [Clear Cache]
```

## Data Sources

| Field | Source |
|-------|--------|
| Schema version | `SecretEncryption.CURRENT_SCHEMA_VERSION` |
| Account count | `getAllAccounts().size` |
| Keystore health | `KeystoreManager` self-test |
| Time drift | `TimeDriftChecker` |
| Root | `RootDetector` |
| Watch sync | `WatchSyncManager.getLastSyncMessage()` |
| Backup | `BackupManager` status |

## Privacy

Debug bundle contains NO secrets. Account names may be included - user must confirm before share.

## Export Debug Log

Copy to clipboard as plain text for support forums / GitHub issues.

**Status: Draft** - data sources exist; dedicated UI Planned.

## Cross-References

- Time integrity: [66-time-integrity](../04-security/66-time-integrity.md)
- Device awareness: [68-device-awareness](../00-product/68-device-awareness.md)
""",

# ===========================================================================
# 03-wear
# ===========================================================================

"03-wear/13-watch-sync.md": """# 13 - Watch Sync

One-time encrypted account transfer from phone to Wear OS via Google Wear Data Layer.

## Architecture

```text
Phone                          Watch
──────                         ─────
WatchSyncManager               WatchSyncService
    │ putDataItem                  │ onDataChanged
    │ /nomakey/sync                │ decrypt + store
    └──────────────────────────────┘
              Wear Data Layer
```

## Sync Path

`SyncConstants.SYNC_PATH` = `/nomakey/sync`

Payload: JSON with `schemaVersion` + encrypted accounts array.

## Phone Side

```kotlin
// phone/.../watchsync/WatchSyncManager.kt
class WatchSyncManager(context, secretEncryption) {
    fun sendAccount(account: Account): Result<Unit>
    fun sendAllAccounts(): Result<Unit>
    fun getLastSyncMessage(): String
}
```

Triggers:
- After account add/edit/delete
- Manual "Sync all" in Settings
- Post-onboarding offer

**Status: Partial** - push works; auto-sync on every change incomplete.

## Watch Side

`watch/.../sync/WatchSyncService.kt` listens for data changes, deserializes, stores locally.

After sync, watch generates OTPs **independently** - no phone needed.

## Encryption

Payload travels over Google's Wear channel. Secrets included in JSON - rely on:
1. Google Play Services transport encryption
2. Watch-side Keystore storage post-receive

See [16-phone-watch-protocol](16-phone-watch-protocol.md) for protocol details.

## Conflict Resolution

Phone is source of truth. Watch never pushes changes back.

**Planned:** Sync diff view in [39-wear-sync-ui](39-wear-sync-ui.md).

## Recovery

Watch lost → re-sync from phone. See [42-watch-recovery](42-watch-recovery.md).
""",

"03-wear/16-phone-watch-protocol.md": """# 16 - Phone-Watch Protocol

Wire format and lifecycle for account synchronization.

## Data Item

| Field | Type | Description |
|-------|------|-------------|
| Path | String | `/nomakey/sync` |
| `payload` | String | JSON account bundle |
| `timestamp` | Long | Unix ms of sync |

## Payload Schema

```json
{
  "schemaVersion": 1,
  "accounts": [
    {
      "id": "uuid-v4",
      "issuer": "GitHub",
      "accountName": "user@email.com",
      "secret": "JBSWY3DPEHPK3PXP",
      "otpType": "TOTP",
      "digits": 6,
      "period": 30,
      "counter": 0,
      "algorithm": "SHA1"
    }
  ]
}
```

Built by `WatchSyncManager.buildPayload()`.

## Sync Lifecycle

```mermaid
sequenceDiagram
    participant P as Phone
    participant DL as Data Layer
    participant W as Watch
    P->>DL: putDataItem (urgent)
    DL->>W: onDataChanged
    W->>W: Parse JSON
    W->>W: SecretEncryption.saveAccount (batch)
    W->>W: Update local prefs
```

## Versioning

`schemaVersion` must match on both sides. Mismatch → reject + log. Handled by [46-migration](../04-security/46-migration.md).

## Transport

- `setUrgent()` for immediate delivery when watch reachable
- No retry queue on phone yet - **Planned**
- Watch stores last sync timestamp in local prefs

## Security Considerations

| Risk | Mitigation |
|------|------------|
| Payload interception | Google transport + minimal exposure window |
| Stale sync | Timestamp comparison |
| Partial sync | Atomic batch write on watch |

## Constants

`core/.../sync/SyncConstants.kt` - shared path and keys.
""",

"03-wear/21-wear-os.md": """# 21 - Wear OS Product

Wear OS as an **independent authenticator** - not a remote display.

## Philosophy

After one-time sync, the watch:
- Stores secrets in local Keystore
- Generates TOTP/HOTP locally
- Works offline without phone nearby
- Never calls NomaKey servers (there are none)

## Target Devices

| Category | Examples | Min API |
|----------|----------|---------|
| Modern Wear | Pixel Watch, Galaxy Watch 6+ | Wear OS 4+ |
| Legacy | Wear OS 3 devices | API 30+ |

## App Structure

```text
:watch module
├── MainActivity.kt
├── ui/WatchOtpScreen.kt
└── sync/WatchSyncService.kt
```

Package: `com.nomakey.authenticator.watch`

## Core UX

Horizontal swipe between accounts → large OTP display → tap to show/hide → auto-dim.

See [36-wear-home](36-wear-home.md).

## Complications (Planned)

Quick OTP glance from watch face. [40-watch-complications](40-watch-complications.md).

## Battery Budget

Target <2% daily with active use. Strategies in [41-watch-battery](41-watch-battery.md).

## Independence Test

Put phone in airplane mode → walk away → OTP still generates correctly.

**Status: Reviewed** - architecture validated; UI polish ongoing.
""",

"03-wear/36-wear-home.md": """# 36 - Wear Home Screen

Primary watch UX: swipeable OTP cards optimized for round displays.

## Layout (Round)

```text
        ┌─────────┐
       ╱  GitHub   ╲
      │  dev@mail  │
      │            │
      │  482 193   │
      │  ████ 18s  │
       ╲  ● ○ ○   ╱
        └─────────┘
```

## Interactions

| Gesture | Action | Status |
|---------|--------|--------|
| Swipe left/right | Next/prev account | **Partial** |
| Tap OTP | Toggle visibility | **Partial** |
| Crown scroll | Navigate accounts | **Planned** |
| Long press | Pin favorite | **Planned** |

## Implementation

`watch/.../ui/WatchOtpScreen.kt` - main composable.

Uses `:core` generators (`TotpGenerator`, `HotpGenerator`) - same code as phone.

## States

| State | Display |
|-------|---------|
| No accounts | "Sync from phone" message |
| Syncing | Progress indicator |
| Ready | OTP + countdown |
| Time drift | Warning icon |
| Ambient | Simplified OTP only |

## Ambient Mode

Reduce refresh rate; show static OTP without animation. Required for Always-On Display compliance.

**Status: Partial**.

## Code References

- Entry: `watch/.../MainActivity.kt`
- OTP logic: `:core` module
- Navigation: [37-wear-navigation](37-wear-navigation.md)
""",

"03-wear/37-wear-navigation.md": """# 37 - Wear Navigation

Navigation patterns for the watch form factor.

## Current Structure

Single-activity with swipe-based account navigation inside `WatchOtpScreen`.

No Navigation Compose graph yet - flat for V1.

## Planned Routes

| Route | Screen | Purpose |
|-------|--------|---------|
| `otp/{index}` | OTP display | Default |
| `sync` | Sync status | Manual re-sync |
| `settings` | Watch settings | Theme, lock |
| `about` | Version info | - |

## Navigation Methods

| Input | Action |
|-------|--------|
| Horizontal swipe | Change account |
| Button (if present) | Open sync/settings |
| Back gesture | Exit app (standard Wear) |

## vs Phone Navigation

Phone uses Navigation Compose with `NomaKeyNavHost`. Watch intentionally simpler - see [20-compose-navigation](../02-phone/20-compose-navigation.md).

## Wear Scaffold

Use `Scaffold` with `TimeText` and `Vignette` for round clip compliance.

**Status: Draft** - swipe navigation partial; dedicated routes Planned.

## Testing

Test on round (Pixel Watch) and square (some legacy) emulators.
""",

"03-wear/38-wear-components.md": """# 38 - Wear Components

Compose components optimized for small round screens.

## Component Catalog

| Component | Purpose | Status |
|-----------|---------|--------|
| `WearOtpDisplay` | Large monospace OTP | **Partial** |
| `WearCountdownRing` | Circular timer | **Planned** |
| `WearAccountPager` | Swipe container | **Partial** |
| `WearSyncIndicator` | Sync status chip | **Planned** |
| `WearConfirmDialog` | Delete/wipe confirm | **Planned** |

## Design Constraints

- Minimum touch target: 48dp (same as phone)
- OTP font: 28-36sp monospace depending on digit count
- Max 2 lines of metadata (issuer + account)
- High contrast for outdoor readability

## Round Layout

Use `Box` with `Modifier.clip(CircleShape)` awareness. Keep critical content in central 80% safe zone.

## Theme

Wear module may share `:core` tokens; watch-specific `Color.kt` for ambient/high-brightness modes.

## Relationship to Phone Components

Conceptual parity with [06-components](../01-design/06-components.md) but separate implementations - do NOT share composables across modules (different form factors).

Shared logic lives in `:core`.

## References

- Phone Compose system: [19-compose-design-system](../02-phone/19-compose-design-system.md)
- Design system: [05-design-system](../01-design/05-design-system.md)
""",

"03-wear/39-wear-sync-ui.md": """# 39 - Wear Sync UI

User-facing sync status and manual re-sync on the watch.

## Sync States

| State | UI | Trigger |
|-------|-----|---------|
| Never synced | "Open NomaKey on phone to sync" | First launch |
| Syncing | Spinner + "Receiving accounts..." | Data Layer event |
| Synced | Green check + account count | Success |
| Failed | Red icon + "Tap to retry" | Parse/keystore error |
| Stale | Yellow + "Last sync: 30d ago" | Timestamp check |

## Manual Re-Sync

User taps "Sync" → watch sends message to phone requesting push → phone `WatchSyncManager.sendAllAccounts()`.

**Status: Draft** - message request Planned; watch currently passive receiver only.

## Phone Settings Integration

Phone Settings shows: `WatchSyncManager.getLastSyncMessage()`.

Watch should mirror: "47 accounts · synced 2 min ago".

## Empty State Flow

```text
No accounts on watch
  → Show sync prompt
  → User opens phone app
  → Phone pushes accounts
  → Watch receives → transition to OTP view
```

## Error Recovery

| Error | Action |
|-------|--------|
| Schema mismatch | "Update both apps" message |
| Keystore failure | "Restart watch" + log |
| Phone unreachable | "Keep phone nearby" |

See [13-watch-sync](13-watch-sync.md), [42-watch-recovery](42-watch-recovery.md).
""",

"03-wear/40-watch-complications.md": """# 40 - Watch Complications

Watch face shortcuts showing OTP or account count without opening the app.

## Types

| Complication | Data | Priority |
|--------------|------|----------|
| Short text | Current OTP (masked) | High - privacy concern |
| Long text | Issuer + OTP | Medium |
| Small image | Issuer icon | Low |
| Count | Total accounts | Low |

## Privacy Rule

Default complication shows **issuer name only**, not OTP. User must opt-in to show codes on watch face (with warning).

Aligns with [17-notifications](../02-phone/17-notifications.md) policy.

## Provider

`ComplicationDataSourceService` in `:watch` module.

**Status: Draft / Planned** - no implementation in V1.

## Update Frequency

TOTP changes every 30s - complication updates on period boundary, not every second (battery).

## Favorite Account

User pins one account for complication display. Stored in watch prefs.

## Testing

Test with Pixel Watch face editor; verify ambient mode behavior.

## References

- Battery impact: [41-watch-battery](41-watch-battery.md)
- Wear home: [36-wear-home](36-wear-home.md)
""",

"03-wear/41-watch-battery.md": """# 41 - Watch Battery

Battery optimization strategies for continuous OTP generation on Wear OS.

## Budget

| Scenario | Target |
|----------|--------|
| Idle (no interaction) | <0.5%/day |
| Active (10 lookups/day) | <2%/day |
| AOD with complication | <3%/day |

## Strategies

| Technique | Impact | Status |
|-----------|--------|--------|
| Stop countdown in ambient | High | **Planned** |
| Update OTP only on period boundary | High | **Partial** |
| No background sync polling | High | **Implemented** |
| Lazy account load | Medium | **Implemented** |
| Avoid wake locks | High | **Implemented** |

## Countdown Timer

Phone ticks every second. Watch should:
- Tick every second only in interactive mode
- Show static seconds in ambient
- Pause when screen off > 5 min

## Sync Battery

Use `setUrgent()` sparingly - only user-initiated or account change, not periodic.

## Measurement

Profile with Android Studio Energy Profiler on physical device.

Document results in [23-performance](../06-development/23-performance.md).

**Status: Draft** - strategies defined; profiling Planned.
""",

"03-wear/42-watch-recovery.md": """# 42 - Watch Recovery

Recovery scenarios when watch is lost, reset, or replaced.

## Scenarios

| Event | Recovery Path |
|-------|---------------|
| Watch lost/stolen | Revoke trust (Planned); accounts safe on phone |
| Watch factory reset | Re-sync from phone |
| New watch paired | Full sync from phone |
| Phone lost, watch OK | Watch still works temporarily; export from phone needed long-term |
| Both lost | Google Backup on new phone → re-sync to new watch |

## Phone as Source of Truth

Watch never modifies accounts. Recovery always starts from phone:

Settings → Sync all accounts → new watch receives payload.

## Wipe Watch Remotely

**Planned:** Phone Settings → "Remove accounts from watch" sends empty payload.

Currently: factory reset watch manually.

## User Guidance

FAQ entry in [60-faq](../00-product/60-faq.md):
> "Your watch stores a copy of your accounts. If you lose it, your accounts remain safe on your phone. Get a new watch and sync again."

## Security Note

Stolen watch with weak PIN/biometric could expose OTPs. Recommend watch screen lock.

**Status: Reviewed** - recovery paths documented; remote wipe Planned.
""",

# ===========================================================================
# 04-security
# ===========================================================================

"04-security/12-backup-system.md": """# 12 - Backup System

Android Auto Backup integration for disaster recovery without custom cloud.

## Strategy

Leverage OS-managed encrypted backup tied to user's Google account. No NomaKey servers.

## Implementation

`phone/.../backup/BackupManager.kt` configures:

```xml
<!-- AndroidManifest.xml -->
android:fullBackupContent="@xml/backup_rules"
android:dataExtractionRules="@xml/data_extraction_rules"
```

## What Gets Backed Up

| Data | Included | Encrypted |
|------|----------|-----------|
| Account JSON blob | Yes | Yes (Keystore key in backup) |
| App preferences | Yes | Yes |
| Watch sync prefs | Yes | Yes |
| Clipboard | No | - |

## Restore Flow

New device → sign in Google account → install NomaKey → Android restores encrypted prefs → app reads accounts on first launch.

## User Messaging

Settings shows backup status:
- "Backup enabled via Google" ✓
- "Backup disabled - enable in system settings" ⚠

`SettingsViewModel` surfaces this message.

**Status: Partial** - rules configured; status UI incomplete.

## vs Manual Export

| | Auto Backup | Manual Export |
|---|-------------|---------------|
| Effort | Zero | User action |
| Control | OS-managed | User-owned file |
| Cross-platform | Android only | Any device with file |

See [11-export-system](../02-phone/11-export-system.md).

## Testing

Disable/enable backup in emulator → uninstall → reinstall → verify accounts restored.
""",

"04-security/14-security.md": """# 14 - Security Overview

Security architecture summary for NomaKey V1.

## Threat Model

Full analysis: [44-threat-model](44-threat-model.md)

## Layers

```text
┌─────────────────────────────────┐
│ App Lock (Biometric/PIN)        │
├─────────────────────────────────┤
│ Screenshot Blocking             │
├─────────────────────────────────┤
│ Clipboard Auto-Clear            │
├─────────────────────────────────┤
│ Android Keystore Encryption     │
├─────────────────────────────────┤
│ Root Detection (informational)  │
├─────────────────────────────────┤
│ Time Integrity Check            │
└─────────────────────────────────┘
```

## Key Components

| Component | File | Status |
|-----------|------|--------|
| Secret storage | `SecretEncryption.kt` | **Implemented** |
| Keystore | `KeystoreManager.kt` | **Implemented** |
| App lock | `AppLockManager.kt` | **Partial** |
| Biometric | `BiometricAuth.kt` | **Partial** |
| Screenshot block | `ScreenshotBlocker.kt` | **Implemented** |
| Clipboard | `ClipboardHelper.kt` | **Implemented** |
| Root detect | `RootDetector.kt` | **Partial** |
| Time drift | `TimeDriftChecker.kt` | **Partial** |

## Principles

1. Secrets never leave device unencrypted (except user export)
2. No network transmission of secrets
3. No telemetry or analytics SDKs
4. Defense in depth - no single point of failure
5. Fail secure - lock on background

## Crypto Details

See [43-crypto](43-crypto.md).

## Audit

Security events logged locally - [45-audit-log](45-audit-log.md).

## Reporting Vulnerabilities

See root `SECURITY.md` for responsible disclosure.
""",

"04-security/43-crypto.md": """# 43 - Cryptography

Cryptographic design and implementation for secret storage and OTP generation.

## Storage Encryption

```text
Account secrets (Base32 strings)
    → JSON serialization
    → EncryptedSharedPreferences (via Keystore)
    → Android Keystore master key (hardware-backed when available)
```

## Key Classes

| Class | Role |
|-------|------|
| `KeystoreManager` | Master key generation & storage |
| `KeystoreStorage` | Interface for encrypted prefs |
| `SecretEncryption` | Account CRUD + serialization |

Code: `core/.../crypto/`

## OTP Generation

| Algorithm | Standard | Implementation |
|-----------|----------|----------------|
| TOTP | RFC 6238 | `TotpGenerator.kt` |
| HOTP | RFC 4226 | `HotpGenerator.kt` |
| HMAC | SHA-1/256/512 | Via `Algorithm.getHmacAlgorithm()` |
| Base32 decode | RFC 4648 | `Base32.kt` |

## Schema Version

`SecretEncryption.CURRENT_SCHEMA_VERSION` - increment on format changes.

Migration path: [46-migration](46-migration.md).

## Key Properties

- Master key non-exportable from Keystore
- No custom crypto primitives - use Android/Java standard libraries
- Secrets stored as encrypted JSON blob, not per-field encryption (V1)

## Export Crypto

V1 export is plaintext JSON (user responsible for file security).

**Planned:** Password-based encryption for export files (PBKDF2 + AES-256-GCM).

## Testing

- `SecretEncryptionTest.kt` - unit tests
- `KeystoreManagerInstrumentedTest.kt` - device Keystore tests

**Status: Implemented** - core crypto complete.
""",

"04-security/44-threat-model.md": """# 44 - Threat Model

STRIDE-based threat analysis for NomaKey V1.

## Assets

| Asset | Sensitivity |
|-------|-------------|
| OTP secrets (Base32 keys) | Critical |
| Account metadata | Medium |
| Export files | Critical |
| Sync payloads | High |

## Threat Actors

| Actor | Capability | Motivation |
|-------|------------|------------|
| Malware on device | App-level access | Steal secrets |
| Physical attacker | Brief device access | Copy OTP |
| Network attacker | MITM | N/A - offline app |
| Google/compromised backup | Cloud access | Restore secrets |
| Malicious QR | Social engineering | Inject fake account |

## STRIDE Analysis

| Threat | Category | Mitigation | Status |
|--------|----------|------------|--------|
| Secret exfil via network | Spoofing/Tampering | No network calls | **Implemented** |
| Backup interception | Info Disclosure | OS encryption | **Implemented** |
| Screenshot capture | Info Disclosure | `ScreenshotBlocker` | **Implemented** |
| Clipboard sniffing | Info Disclosure | Auto-clear timer | **Implemented** |
| Root access to prefs | Elevation | Keystore + root warning | **Partial** |
| Fake QR injection | Tampering | Parser validation | **Implemented** |
| Watch payload sniff | Info Disclosure | Google transport | **Accepted risk** |
| Time manipulation | Tampering | `TimeDriftChecker` | **Partial** |

## Out of Scope (V1)

- Nation-state adversaries
- Hardware fault attacks
- Side-channel on OTP generation

## Residual Risks

1. Unencrypted export files if user saves insecurely
2. Wear Data Layer transport relies on Google security
3. Rooted devices can potentially extract Keystore material

## Review Cadence

Re-evaluate before each major release and after architecture changes.
""",

"04-security/45-audit-log.md": """# 45 - Audit Log

Local security event log for user transparency and debugging.

## Events

| Event | Data Logged |
|-------|-------------|
| App unlocked | Timestamp, method (biometric/PIN) |
| App locked | Timestamp, reason (background/timeout) |
| Account added | Timestamp, issuer (not secret) |
| Account deleted | Timestamp, issuer, account id |
| Export initiated | Timestamp |
| Import completed | Timestamp, count |
| Watch sync | Timestamp, account count |
| Biometric failure | Timestamp, attempt count |
| Root detected | Timestamp |
| Time drift detected | Timestamp, offset seconds |

## Storage

Append-only log in encrypted prefs or separate encrypted file.

Max 1000 entries; rotate oldest.

**Status: Draft** - spec defined; no `AuditLogger` class yet.

## User Access

Settings → Security → "View activity log" (Planned).

Export log as CSV for personal records - no secrets in log.

## Privacy

- No network transmission
- No third-party analytics
- User can clear log

## Implementation Plan

```kotlin
// Planned: core/.../audit/AuditLogger.kt
object AuditLogger {
    fun log(event: AuditEvent)
    fun getRecent(limit: Int): List<AuditEntry>
    fun clear()
}
```

## Cross-References

- Security overview: [14-security](14-security.md)
- Diagnostics: [64-diagnostics](../02-phone/64-diagnostics.md)
""",

"04-security/46-migration.md": """# 46 - Migration

Schema migration for account storage format changes across app versions.

## Version Tracking

`SecretEncryption.CURRENT_SCHEMA_VERSION` embedded in every JSON blob:

- Phone storage
- Export files
- Watch sync payloads

## Migration Rules

```text
App upgrade detected
  → Read stored schemaVersion
  → If < CURRENT: run migration chain
  → Write upgraded blob
  → Increment stored version
```

## Migration Chain (Example)

| From | To | Changes |
|------|-----|---------|
| 0 | 1 | Initial structured JSON |
| 1 | 2 | Add `iconKey` field (Planned) |
| 2 | 3 | Add `tags` array (Planned) |

## Implementation

**Status: Partial** - version field exists; migration runners Planned.

```kotlin
// Planned pattern in SecretEncryption.kt
private fun migrateIfNeeded(json: String): String {
    var data = json
    val version = parseVersion(data)
    if (version < 2) data = migrateV1toV2(data)
    return data
}
```

## Watch Compatibility

Phone and watch must agree on schema version. Mismatch → force re-sync after app update.

## Testing

- Unit test each migration step with fixture JSON
- Instrumented test: install old version → add accounts → upgrade → verify

## Import Engine

Cross-format migration handled separately - [66-import-engine](../05-architecture/66-import-engine.md).
""",

"04-security/66-time-integrity.md": """# 66 - Time Integrity

TOTP depends on accurate device time. Detect and warn on clock drift.

## Problem

TOTP codes derive from `System.currentTimeMillis() / period`. Device clock off by >30s → invalid codes at services.

## Implementation

```kotlin
// phone/.../util/TimeDriftChecker.kt
class TimeDriftChecker {
    fun checkDrift(): DriftResult
    fun isTimeValid(): Boolean
}
```

## Detection Methods

| Method | Status |
|--------|--------|
| Compare to NTP (one-shot on launch) | **Partial** |
| Detect manual time zone changes | **Planned** |
| Compare OTP against known test vector | **Planned** |

## User Experience

```text
Home banner: "⚠ Your device time may be incorrect. OTP codes may not work."
  → Tap opens Android Date & Time settings
  → Banner clears when drift < threshold
```

Threshold: ±30 seconds (configurable).

## Watch

Same check on watch module. Show warning icon on OTP screen.

**Status: Partial** - checker exists; NTP validation incomplete.

## No Auto-Correct

Never change system time programmatically. User must fix in OS settings.

## Cross-References

- Security health: [18-security-health](../02-phone/18-security-health.md)
- Diagnostics: [64-diagnostics](../02-phone/64-diagnostics.md)
- User flow: [03-user-flows](../00-product/03-user-flows.md)
""",

# ===========================================================================
# 05-architecture
# ===========================================================================

"05-architecture/15-storage.md": """# 15 - Storage Architecture

Persistent data layer design for accounts and preferences.

## Storage Tiers

```text
┌─────────────────────────────────┐
│ SecretEncryption (accounts)     │  ← Encrypted JSON blob
├─────────────────────────────────┤
│ EncryptedSharedPreferences      │  ← Keystore-backed
├─────────────────────────────────┤
│ Standard SharedPreferences      │  ← Non-sensitive prefs
├─────────────────────────────────┤
│ Android Auto Backup             │  ← OS-managed snapshot
└─────────────────────────────────┘
```

## Account Storage

All accounts stored as single JSON array under key `accounts` in encrypted prefs.

Operations via `SecretEncryption`:
- `saveAccount()` - upsert
- `getAllAccounts()` - read all
- `deleteAccount()` - remove by id
- `exportAccountsJson()` - serialize for export

## Non-Sensitive Prefs

| Pref | Location | Content |
|------|----------|---------|
| Theme mode | Standard prefs | light/dark/system |
| Onboarding complete | Standard prefs | boolean |
| Last sync time | `watch_sync_prefs` | timestamp |
| App lock enabled | Standard prefs | boolean |

## Future: Room Database

For V2+ with audit logs, tags, and search indexing:

**Planned** migration from JSON blob to Room with encrypted fields.

## Backup Integration

See [12-backup-system](../04-security/12-backup-system.md).

## Repository Pattern

ViewModels should access storage via `AccountRepository` - [50-repository-pattern](50-repository-pattern.md).

**Current:** Direct `SecretEncryption` calls - **Partial** migration.
""",

"05-architecture/30-decision-log.md": """# 30 - Architecture Decision Log (ADRs)

Recorded architectural decisions for NomaKey.

## ADR-001: Multi-Module Gradle Structure

**Status:** Accepted  
**Decision:** Three modules - `:core`, `:phone`, `:watch`.  
**Rationale:** Share OTP/crypto logic; independent app binaries.  
**Consequences:** `:core` must have no Android UI dependencies.

## ADR-002: JSON Blob Storage (V1)

**Status:** Accepted  
**Decision:** Store all accounts as encrypted JSON array, not SQLite.  
**Rationale:** Simplicity for V1; few queries needed.  
**Consequences:** Full read/write on every mutation; migrate to Room later.

## ADR-003: No Custom Backend

**Status:** Accepted  
**Decision:** Zero NomaKey servers; offline-first.  
**Rationale:** Privacy, security, cost.  
**Consequences:** No multi-device cloud sync; rely on export/backup.

## ADR-004: Wear Data Layer Sync

**Status:** Accepted  
**Decision:** Google Wear Data Layer for phone→watch sync.  
**Rationale:** Standard API; no custom pairing protocol.  
**Consequences:** Requires Google Play Services; phone is source of truth.

## ADR-005: Jetpack Compose UI

**Status:** Accepted  
**Decision:** Compose for both phone and watch UI.  
**Rationale:** Modern toolkit; shared patterns.  
**Consequences:** No XML layouts; team must know Compose.

## ADR-006: MIT License

**Status:** Accepted  
**Decision:** Open source under MIT.  
**Rationale:** Trust, community, auditability.  
**Consequences:** Forks allowed; no copyleft obligations.

## ADR-007: Documentation-Driven Development

**Status:** Accepted  
**Decision:** 68-doc suite drives implementation priorities.  
**Rationale:** Consistency across phone/watch/security.  
**Consequences:** Docs must stay aligned with code ([DDD-WORKFLOW](../DDD-WORKFLOW.md)).

## ADR-008: Identity Security Hub Vision

**Status:** Proposed  
**Decision:** V1 = authenticator; architecture supports passkeys/keys later.  
**Rationale:** Brand positioning beyond TOTP.  
**Consequences:** Model/API design must not paint into TOTP-only corner.

## Process

New ADRs added here with next sequential number. UX decisions go to [62-design-decisions](../01-design/62-design-decisions.md).
""",

"05-architecture/47-module-architecture.md": """# 47 - Module Architecture

Gradle module structure and dependency rules.

## Module Graph

```text
┌─────────┐     ┌─────────┐
│  :phone │     │  :watch │
│  (app)  │     │  (app)  │
└────┬────┘     └────┬────┘
     │               │
     └───────┬───────┘
             │
        ┌────▼────┐
        │  :core  │
        │ (lib)   │
        └─────────┘
```

## :core Module

Shared business logic - no UI, minimal Android API surface.

| Package | Contents |
|---------|----------|
| `core.model` | `Account`, `OtpType`, `Algorithm` |
| `core.crypto` | `SecretEncryption`, `KeystoreManager` |
| `core.otp` | `TotpGenerator`, `HotpGenerator`, `OtpAuthParser` |
| `core.sync` | `SyncConstants` |
| `core.data` | `AccountRepository` |

## :phone Module

Android phone application.

| Package | Contents |
|---------|----------|
| `ui.screens` | Compose screens |
| `ui.navigation` | `Routes`, `NomaKeyNavHost` |
| `ui.viewmodel` | ViewModels |
| `watchsync` | `WatchSyncManager` |
| `backup` | `BackupManager` |
| `import` | `AuthenticatorImportParser` |
| `security` | App lock, biometric, clipboard |
| `qr` | `QrScanner` |

## :watch Module

Wear OS application.

| Package | Contents |
|---------|----------|
| `watch.ui` | `WatchOtpScreen` |
| `watch.sync` | `WatchSyncService` |

## Dependency Rules

1. `:core` depends on nothing app-specific
2. `:phone` and `:watch` depend on `:core` only (not each other)
3. No circular dependencies
4. Tests colocated: `core/src/test`, `phone/src/androidTest`

## Package Root

`com.nomakey.authenticator`

**Status: Implemented**
""",

"05-architecture/48-state-management.md": """# 48 - State Management

UI state patterns using ViewModels and Compose state.

## Pattern

```text
Screen (Composable)
    ↕ collect state
ViewModel (StateFlow / mutableStateOf)
    ↕ calls
Repository / SecretEncryption
```

## ViewModels

| ViewModel | Screen | Key State |
|-----------|--------|-----------|
| `AccountListViewModel` | Home | accounts, search query, OTP codes |
| `AddAccountViewModel` | Add account | form fields, validation errors |
| `SettingsViewModel` | Settings | backup/sync/security messages |
| ViewModelFactory | - | Manual DI for ViewModels |

Code: `phone/.../ui/viewmodel/`

## State Exposure

```kotlin
// Pattern: StateFlow for Compose collection
class AccountListViewModel(...) : ViewModel() {
    private val _uiState = MutableStateFlow(AccountListUiState())
    val uiState: StateFlow<AccountListUiState> = _uiState.asStateFlow()
}
```

## UI State Data Classes

Each screen has a `*UiState` data class holding all display state. Single source of truth.

**Status: Partial** - ViewModels exist; not all use immutable UiState pattern consistently.

## Side Effects

| Effect | Handling |
|--------|----------|
| Navigation | Callbacks to NavController |
| Snackbar | SnackbarHostState in scaffold |
| Clipboard | `ClipboardHelper` from ViewModel via context |
| Watch sync | ViewModel calls `WatchSyncManager` after save |

## Future

Consider Kotlin Coroutines Flow for account observation when Room arrives.

## Cross-References

- Data flow: [49-data-flow](49-data-flow.md)
- Repository: [50-repository-pattern](50-repository-pattern.md)
""",

"05-architecture/49-data-flow.md": """# 49 - Data Flow

End-to-end data paths for key operations.

## Add Account (QR)

```text
QrScanner → OtpAuthParser.parse(uri)
    → AddAccountViewModel.validate()
    → SecretEncryption.saveAccount(account)
    → WatchSyncManager.sendAccount(account)
    → AccountListViewModel refresh
```

## Display OTP (Home)

```text
AccountListViewModel.init()
    → SecretEncryption.getAllAccounts()
    → TotpGenerator.generate(secret, period, digits, algorithm)
    → UiState update every 1s (countdown tick)
    → AccountListScreen recomposes
```

## Watch Sync

```text
Phone: SecretEncryption.getAllAccounts()
    → WatchSyncManager.buildPayload()
    → Wearable DataClient.putDataItem()

Watch: WatchSyncService.onDataChanged()
    → Parse JSON
    → SecretEncryption.saveAccount() × N
    → WatchOtpScreen refresh
```

## Export

```text
SettingsViewModel.export()
    → BiometricAuth.authenticate() [Planned]
    → SecretEncryption.exportAccountsJson()
    → BackupManager.shareFile()
```

## Import

```text
File picker → AuthenticatorImportParser.parse()
    → Conflict resolution
    → SecretEncryption.saveAccount() × N
    → WatchSyncManager.sendAllAccounts()
```

## Lock Flow

```text
MainActivity.onStop() → AppLockManager.lock()
MainActivity.onStart() → if locked → navigate to LockScreen
LockScreen → BiometricAuth → AppLockManager.unlock() → navigate home
```

## Diagram

See [03-user-flows](../00-product/03-user-flows.md) for user-facing flowcharts.
""",

"05-architecture/50-repository-pattern.md": """# 50 - Repository Pattern

Abstraction layer between UI and data sources.

## Interface

```kotlin
// core/.../data/AccountRepository.kt
interface AccountRepository {
    fun getAllAccounts(): List<Account>
    fun getAccount(id: String): Account?
    fun saveAccount(account: Account)
    fun deleteAccount(id: String)
    fun exportJson(): String
    fun importJson(json: String): ImportResult
}
```

## Implementation

```kotlin
class AccountRepositoryImpl(
    private val secretEncryption: SecretEncryption
) : AccountRepository {
    override fun getAllAccounts() = secretEncryption.getAllAccounts()
    // ...
}
```

**Status: Partial** - interface exists; ViewModels still call `SecretEncryption` directly in places.

## Benefits

| Benefit | Description |
|---------|-------------|
| Testability | Mock repository in ViewModel tests |
| Swappable storage | JSON blob → Room without UI changes |
| Single API | One entry point for all account ops |

## Migration Plan

1. Wire `AccountRepositoryImpl` in `ViewModelFactory`
2. Replace direct `SecretEncryption` calls in each ViewModel
3. Add import/export methods to repository
4. Delete direct crypto access from UI layer

## Testing

```kotlin
class FakeAccountRepository : AccountRepository {
    private val accounts = mutableListOf<Account>()
    // in-memory implementation for unit tests
}
```

## Cross-References

- Storage: [15-storage](15-storage.md)
- State management: [48-state-management](48-state-management.md)
""",

"05-architecture/63-feature-flags.md": """# 63 - Feature Flags

Mechanism for gating incomplete features during development.

## V1 Approach

Simple compile-time or runtime flags - no remote config (offline-first, no server).

## Flag Storage

```kotlin
// Planned: core/.../flags/FeatureFlags.kt
object FeatureFlags {
    var deviceAwarenessEnabled: Boolean = false
    var securityHealthEnabled: Boolean = false
    var onboardingWizardEnabled: Boolean = false
    var complicationsEnabled: Boolean = false
}
```

## Flag Sources (Priority)

1. BuildConfig debug overrides
2. Developer mode toggles ([64-developer-mode](../06-development/64-developer-mode.md))
3. Default (off for unreleased features)

## Usage

```kotlin
if (FeatureFlags.securityHealthEnabled) {
    SecurityHealthBanner()
}
```

**Status: Draft** - no flag system implemented; features hardcoded on/off.

## Rules

- Never flag security features off in release builds
- Remove flags within 2 releases of feature shipping
- Document flag in relevant feature doc

## Future

If enterprise tier ships: local config file import (no remote fetch).

## Cross-References

- Developer mode: [64-developer-mode](../06-development/64-developer-mode.md)
- Roadmap: [28-roadmap](../08-future/28-roadmap.md)
""",

"05-architecture/66-import-engine.md": """# 66 - Import Engine (Architecture)

Pluggable parser architecture for multi-format account import.

## Design

```text
ImportEngine
├── OtpAuthParser        (single URI)
├── GoogleAuthParser     (migration URI)
├── AegisParser          (JSON)
├── NomaKeyParser        (export JSON)
└── [Future] CsvParser
```

## Interface

```kotlin
// Planned: core/.../import/ImportParser.kt
interface ImportParser {
    val formatName: String
    fun canParse(input: String): Boolean
    fun parse(input: String): Result<List<Account>>
}
```

## Registry

```kotlin
object ImportEngine {
    private val parsers = listOf(OtpAuthParser(), ...)

    fun parse(input: String): Result<List<Account>> {
        val parser = parsers.firstOrNull { it.canParse(input) }
            ?: return Result.failure(UnsupportedFormatException())
        return parser.parse(input)
    }
}
```

## Current State

`AuthenticatorImportParser.kt` in phone module handles Google Auth + Aegis ad hoc.

**Status: Partial** - monolithic parser; refactor to registry Planned.

## Conflict Resolution

Engine returns accounts; UI layer handles conflicts before calling `saveAccount()`.

See [10-import-system](../02-phone/10-import-system.md).

## Validation Pipeline

```text
Parse → Validate Base32 → Check algorithm support → Dedupe → Return
```

Uses `AccountValidation.kt` rules.

## Testing

Each parser gets dedicated test file with fixture inputs.
""",
