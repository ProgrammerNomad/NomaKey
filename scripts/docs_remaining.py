# Remaining DOCS entries for generate_docs.py
REMAINING = {}

REMAINING["02-phone/07-home-screen.md"] = """# 07 - Home Screen

Product-level home specification. Engineering detail: [31-phone-home](31-phone-home.md).

## Purpose

Primary surface: view OTPs, search accounts, add new, see security status.

## Layout

```text
┌──────────────────────────────┐
│ NomaKey          [Search][⚙] │
│ [Security banner - optional] │
│ ┌──────────────────────────┐ │
│ │ GitHub    123 456   23s  │ │
│ └──────────────────────────┘ │
│ ┌──────────────────────────┐ │
│ │ Google    789 012   15s  │ │
│ └──────────────────────────┘ │
│                         [+]  │
└──────────────────────────────┘
```

## Behaviors

| Action | Result | Status |
|--------|--------|--------|
| Tap card | Copy OTP to clipboard | **Partial** |
| Tap card body | Navigate to detail | **Implemented** |
| FAB | Add account | **Implemented** |
| Search | Filter by issuer/name | **Partial** |
| Pull refresh | Regenerate OTP display | **Planned** |

## Empty State

Illustration + "Add your first account" CTA. **Partial.**

## Security Banner

Shows backup disabled, time drift, or root detected. **Partial** (`TimeDriftChecker`).

## Scale (500+ accounts)

LazyColumn, indexed search, grouping - **Planned**. See [31-phone-home](31-phone-home.md).

## Wear Impact

Home changes do not mirror watch; sync pushes account data only. See [36-wear-home](../03-wear/36-wear-home.md).
"""

REMAINING["02-phone/08-account-management.md"] = """# 08 - Account Management

Account-centric CRUD - OTP is one capability of an Account.

## Account Model

```text
Account (GitHub)
├── TOTP/HOTP credential
├── Issuer + account name
├── Tags, group, icon
├── Devices (phone, watch) - Planned
├── Last used - Planned
└── Security status - Planned
```

Code: `core/.../model/Account.kt` - **Partial** (no recovery codes yet).

## Operations

| Operation | Flow | Status |
|-----------|------|--------|
| Create | QR / manual / import | **Partial** |
| Read | List + detail | **Implemented** |
| Update | Rename, tags | **Planned** |
| Delete | Confirm + undo | **Partial** (no undo) |
| Duplicate detect | On import/add | **Planned** |
| Batch delete | Multi-select | **Planned** |
| Copy OTP | Tap / button | **Partial** |
| Reveal secret | Detail + biometric | **Planned** |

## Undo

5-second snackbar for delete, rename, unfavorite - **Planned**. See [62-design-decisions](../01-design/62-design-decisions.md).

## Watch Impact

Add/update/delete triggers `WatchSyncManager.pushAccounts()`. **Partial.**
"""

REMAINING["02-phone/09-qr-scanner.md"] = """# 09 - QR Scanner

## Purpose

Primary onboarding path - scan otpauth or migration QR codes.

## Supported Formats

| Format | Example | Status |
|--------|---------|--------|
| otpauth TOTP | `otpauth://totp/...` | **Implemented** |
| otpauth HOTP | `otpauth://hotp/...` | **Implemented** |
| Google migration | `otpauth-migration://...` | **Partial** |

Parser: `OtpAuthParser.kt`, `AuthenticatorImportParser.kt`

## Permissions

Camera required. Denied → manual entry fallback. See [35-phone-permissions](35-phone-permissions.md).

## UI Flow

Scanner preview → detect → parse → validate → preview account → save

## Performance

- Target: decode <200ms after frame capture
- CameraX + ML Kit Barcode Scanning
- Code: `phone/.../qr/QrScanner.kt` - **Partial**

## Error States

| Error | UX |
|-------|-----|
| Invalid QR | "Unrecognized code" + retry |
| Duplicate | Replace / keep both / cancel - **Planned** |
| Camera error | Settings link + manual fallback |

## Security

Do not log scanned secrets. Clear frame buffers promptly.
"""

REMAINING["02-phone/10-import-system.md"] = """# 10 - Import System

User-facing import specification. Architecture: [66-import-engine](../05-architecture/66-import-engine.md).

## Sources

| Source | Format | Status |
|--------|--------|--------|
| QR scan | otpauth URI | **Implemented** |
| Google Authenticator | Migration URI | **Partial** |
| Aegis | JSON file | **Partial** |
| File picker | `.json`, `.txt` | **Partial** |
| Clipboard | otpauth string | **Planned** |

Code: `AuthenticatorImportParser.kt`

## Flow

Select source → parse → validate each account → conflict resolution → preview → import → summary

## Conflict Resolution

| Conflict | Options |
|----------|---------|
| Duplicate issuer+name | Skip / Replace / Keep both |
| Invalid secret | Skip with warning |
| Unsupported algo | Skip with warning |

**Status: Planned** for full conflict UI.

## Post-Import

- Trigger watch sync
- Show count imported/skipped
- Undo entire import - **Planned**
"""

REMAINING["02-phone/11-export-system.md"] = """# 11 - Export System

## Export Types

| Type | Format | Status |
|------|--------|--------|
| Encrypted JSON | `.nmk` / JSON | **Partial** (`BackupManager`) |
| QR export | otpauth QR | **Planned** |
| Plain JSON | User warning | **Partial** |
| Selective export | Pick accounts | **Planned** |

## Security Gates

1. Biometric or device PIN - **Planned**
2. Confirm dialog with warning
3. Auto-clear clipboard after 30s - **Partial** (`ClipboardHelper`)

## QR Split Export

For large exports: multiple QR codes, sequential scan - **Planned**.

## Expiration

On-screen QR auto-destroy after 2 minutes - **Planned**.

## Watch Export

Watch can receive export via sync; watch-initiated export - **Planned**.
"""

REMAINING["02-phone/17-notifications.md"] = """# 17 - Notifications

## Policy: Never OTP Spam

NomaKey **never** displays OTP codes in notifications. Notification surface is an attack vector.

## Allowed Notifications

| Type | Purpose | Status |
|------|---------|--------|
| Backup reminder | Backup disabled >7 days | **Planned** |
| Watch sync failed | Retry prompt | **Planned** |
| Import complete | Summary (no secrets) | **Planned** |
| Security alert | Root detected, time drift | **Partial** |

## Channels

- `security` - high importance
- `sync` - default
- `general` - low

## Wear

Minimal notifications; prefer in-app sync UI ([39-wear-sync-ui](../03-wear/39-wear-sync-ui.md)).
"""

REMAINING["02-phone/18-security-health.md"] = """# 18 - Security Health Dashboard

## Purpose

5-star actionable security dashboard - differentiator vs competitors.

## Rating Model

| Star | Criteria |
|------|----------|
| ★★★★★ | Backup on, app lock on, time OK, export exists, watch synced |
| ★★★★ | Minor gaps (e.g. no export file) |
| ★★★ | Backup off OR time drift |
| ★★ | Root detected OR no app lock |
| ★ | Critical: no backup + no export |

## Checks

| Check | Source | Status |
|-------|--------|--------|
| App lock enabled | `AppLockManager` | **Partial** |
| Backup enabled | `BackupManager` | **Partial** |
| Time integrity | `TimeDriftChecker` | **Partial** |
| Root detection | `RootDetector` | **Implemented** |
| Watch sync current | `WatchSyncManager` | **Partial** |
| Export exists | File prefs | **Planned** |

## Recommendations

Each failed check links to fix flow (Settings, system backup, date/time).

## Device Awareness Link

Aggregates into [68-device-awareness](../00-product/68-device-awareness.md).

**Overall status: Planned** (no dedicated screen yet).
"""

REMAINING["02-phone/19-compose-design-system.md"] = """# 19 - Compose Design System

## Rule

Feature screens use **Noma*** composables - never raw Material `Button()` / `Card()` in feature code.

## Theme

```kotlin
NomaKeyTheme {
    // Material 3 color scheme + Noma tokens
}
```

Code: `phone/.../theme/Theme.kt`, `Color.kt`, `Type.kt` - **Implemented**

## Noma Components (Target)

| Component | Replaces | Status |
|-----------|----------|--------|
| NomaPrimaryButton | Button | **Planned** |
| NomaOutlinedButton | OutlinedButton | **Planned** |
| NomaDangerButton | Button (error) | **Planned** |
| NomaCard | Card | **Planned** |
| NomaOTPCard | Custom layout | **Partial** |
| NomaSearchBar | SearchBar | **Planned** |

Location: `phone/.../ui/components/` (future `common-ui` module)

## Migration Path

1. Create wrappers in `ui/components/`
2. Replace Material in screens one-by-one
3. Extract to `:common-ui` for watch reuse

See [05-design-system](../01-design/05-design-system.md), ADR-007 in [30-decision-log](../05-architecture/30-decision-log.md).
"""

REMAINING["02-phone/20-compose-navigation.md"] = """# 20 - Compose Navigation

## Nav Graph

```text
lock → account_list ↔ add_account
              ↓
        account_detail/{id}
              ↓
           settings
```

## Routes

| Constant | Pattern | Status |
|----------|---------|--------|
| LOCK | `lock` | **Implemented** |
| ACCOUNT_LIST | `account_list` | **Implemented** |
| ADD_ACCOUNT | `add_account` | **Implemented** |
| ACCOUNT_DETAIL | `account_detail/{accountId}` | **Implemented** |
| SETTINGS | `settings` | **Implemented** |

Code: `Routes.kt`, `NomaKeyNavHost.kt`

## App Lock Gate

If locked, start destination = LOCK; success → ACCOUNT_LIST.

## Deep Links (Planned)

- `nomakey://import?data=...`
- `nomakey://account/{id}`

## Predictive Back

Support Android 13+ predictive back gestures - **Planned**.

## Type Safety

Consider sealed class destinations with kotlinx.serialization - **Planned**.
"""

REMAINING["02-phone/31-phone-home.md"] = """# 31 - Phone Home (Engineering Deep Dive)

Exhaustive phone home spec. Product summary: [07-home-screen](07-home-screen.md).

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
"""

REMAINING["02-phone/32-phone-account-details.md"] = """# 32 - Phone Account Details

## Layout

```text
┌──────────────────────────────┐
│ ← GitHub                     │
│   user@github.com            │
│                              │
│      123 456                 │
│      ████████░░  23s         │
│                              │
│ Algorithm: SHA1 · 6 digits   │
│ Period: 30s                  │
│ Type: TOTP                   │
│                              │
│ Watch: Synced ✓              │
│ Backup: Included ✓           │
│ Created: Jan 15, 2026        │
│                              │
│ [Copy] [Edit] [Delete]       │
└──────────────────────────────┘
```

## Fields

| Field | Editable | Status |
|-------|----------|--------|
| OTP + countdown | No (generated) | **Implemented** |
| Issuer | Yes | **Planned** |
| Account name | Yes | **Planned** |
| Secret | Reveal + biometric | **Planned** |
| Algorithm/digits/period | Advanced edit | **Planned** |
| Watch sync status | Read-only | **Planned** |
| Backup status | Read-only | **Planned** |

## Actions

- Copy OTP - **Partial**
- Delete with confirm - **Implemented**
- HOTP: increment counter - **Partial**

Code: `AccountDetailScreen.kt` - **Partial**
"""

REMAINING["02-phone/33-phone-settings.md"] = """# 33 - Phone Settings

## Sections

### Security
| Option | Status |
|--------|--------|
| App lock (biometric/PIN) | **Partial** (`AppLockManager`) |
| Auto-lock timeout | **Planned** |
| Block screenshots | **Implemented** (`ScreenshotBlocker`) |
| Clipboard auto-clear | **Partial** (`ClipboardHelper`) |

### Appearance
| Option | Status |
|--------|--------|
| Theme (system/light/dark) | **Planned** |
| Dynamic color | **Planned** |

### Watch & Devices
| Option | Status |
|--------|--------|
| Sync now | **Partial** |
| Last sync time | **Partial** |
| Your Devices dashboard | **Planned** - [68-device-awareness](../00-product/68-device-awareness.md) |

### Backup & Export
| Option | Status |
|--------|--------|
| Backup status | **Partial** (`BackupManager`) |
| Export accounts | **Partial** |
| Open system backup settings | **Planned** |

### Import
Link to import flow - **Partial**

### Notifications
Per [17-notifications](17-notifications.md) - **Planned**

### About
Version, license, GitHub link - **Partial**

### Developer
Hidden entry (7 taps on version) - **Planned** - [64-developer-mode](../06-development/64-developer-mode.md)

Code: `SettingsScreen.kt`, `SettingsViewModel.kt`
"""

REMAINING["02-phone/34-phone-onboarding.md"] = """# 34 - Phone Onboarding

## Flow

```mermaid
flowchart LR
    W[Welcome] --> O[Offline First]
    O --> Watch[Watch Ready]
    Watch --> Perm[Permissions]
    Perm --> Done[Add First Account]
```

## Screens

| Step | Message | Status |
|------|---------|--------|
| Welcome | "Secure 2FA on your terms" | **Planned** |
| Offline First | No cloud, no account needed | **Planned** |
| Watch Ready | Phone + watch work independently | **Planned** |
| Permissions | Camera for QR (optional skip) | **Planned** |
| Done | FAB highlight → add account | **Planned** |

## Rules

- Show once (`onboarding_completed` pref)
- Skippable at any step
- Re-show from Settings - **Planned**

**Overall: Planned** - app launches directly to home today.
"""

REMAINING["02-phone/35-phone-permissions.md"] = """# 35 - Phone Permissions

## Permission Matrix

| Permission | Why | When | Fallback | Status |
|------------|-----|------|----------|--------|
| CAMERA | QR scan | Add account | Manual entry | **Partial** |
| POST_NOTIFICATIONS | Security alerts | First launch (API 33+) | In-app only | **Planned** |
| USE_BIOMETRIC | App lock, export | Enable security | Device PIN | **Partial** |
| NEARBY_DEVICES | Nearby transfer | Future feature | File export | **Planned** |

## Denial Flow

1. Show rationale dialog (why needed)
2. Offer alternative (manual entry)
3. "Open Settings" deep link (optional)
4. Never block app entirely for camera

## Wear Permissions

Bluetooth via Wear Data Layer - handled by Google Play services. See [13-watch-sync](../03-wear/13-watch-sync.md).
"""

REMAINING["02-phone/64-diagnostics.md"] = """# 64 - Diagnostics (User-Facing)

Support users filing bug reports. Dev tools: [64-developer-mode](../06-development/64-developer-mode.md).

## Diagnostics Screen

Settings → About → Diagnostics (or long-press version)

## Information Shown

| Field | Purpose |
|-------|---------|
| App version + build | Repro steps |
| Android version / API | Compatibility |
| Device model | Layout issues |
| Encryption status | Keystore OK? |
| Account count | Data state |
| Backup status | Recovery issues |
| Watch connected | Sync issues |
| Last sync time | Sync debug |
| Storage used | Capacity |
| Compose runtime | UI debug |

## Actions

- Copy diagnostics to clipboard (no secrets)
- Open GitHub issue template - **Planned**

**Status: Planned**
"""

# --- 03-wear ---
REMAINING["03-wear/13-watch-sync.md"] = """# 13 - Watch Sync

## Philosophy

One-time encrypted transfer; watch operates **independently** afterward.

## Sync Methods

| Method | Status |
|--------|--------|
| Wear Data Layer (MessageClient) | **Partial** |
| Manual re-sync from phone | **Partial** |
| Nearby Transfer | **Planned** |

## Triggers

- Account added/updated/deleted on phone
- User taps "Sync now" in Settings
- Watch requests sync on launch if stale - **Planned**

## Encryption

Payload encrypted before transfer; watch stores in local EncryptedSharedPreferences.

Code: `WatchSyncManager.kt` (phone), `WatchSyncService.kt` (watch)

## States

| State | Meaning |
|-------|---------|
| Idle | No pending sync |
| Queued | Phone offline from watch |
| Syncing | Transfer in progress |
| Success | Accounts updated |
| Failed | Retry available |

## Battery

Batch sync; debounce rapid account changes. See [41-watch-battery](41-watch-battery.md).

## Lost Device

See [42-watch-recovery](42-watch-recovery.md).
"""

REMAINING["03-wear/16-phone-watch-protocol.md"] = """# 16 - Phone-Watch Protocol

## Transport

Wear OS Data Layer - `MessageClient` + path constants in `SyncConstants.kt`.

## Message Types

| Path / Type | Direction | Payload |
|-------------|-----------|---------|
| `/nomakey/accounts` | Phone → Watch | Encrypted account JSON |
| `/nomakey/sync_request` | Watch → Phone | Empty / timestamp |
| `/nomakey/ack` | Watch → Phone | Sync result - **Planned** |

## Packet Format

```json
{
  "schemaVersion": 1,
  "timestamp": 1234567890,
  "payload": "<encrypted base64>",
  "checksum": "..."
}
```

**Partial** - current impl uses simplified JSON.

## Retry Policy

- Exponential backoff: 1s, 2s, 4s, max 3 retries
- Offline queue on phone - **Planned**

## Conflict Resolution

Phone is source of truth. Watch merges by account ID.

## Versioning

Schema version in payload; incompatible → force app update message.
"""

REMAINING["03-wear/21-wear-os.md"] = """# 21 - Wear OS Product Overview

## Philosophy

Wear is **another authenticator**, not a phone mirror.

| Principle | Detail |
|-----------|--------|
| Offline | OTP without phone nearby |
| Local generation | TOTP computed on watch CPU |
| Minimal UI | Swipe between accounts |
| Battery conscious | 1Hz timer max |

## User Story

> I left my phone in the car. My watch still shows GitHub OTP.

## Architecture

- Module: `:watch`
- Entry: `watch/.../MainActivity.kt`
- UI: `WatchOtpScreen.kt`
- Sync: `WatchSyncService.kt`

## Restore

Re-pair watch → sync from phone. No standalone watch backup - **Planned** discussion in [42-watch-recovery](42-watch-recovery.md).

## Parity Rule (DDD)

Any phone feature affecting accounts must document watch impact or "N/A".
"""

REMAINING["03-wear/36-wear-home.md"] = """# 36 - Wear Home

## Layout (Round)

```text
        ┌─────────┐
       │  GitHub  │
       │ 123 456  │
       │  ▓▓▓░ 23s│
        └─────────┘
     ← swipe → next account
```

## Behaviors

| Gesture | Action | Status |
|---------|--------|--------|
| Swipe horizontal | Next/prev account | **Partial** |
| Tap | Copy OTP | **Planned** |
| Long press | Account menu | **Planned** |
| Crown scroll | Scroll list variant | **Planned** |

## Timer

Update OTP display every 1s; skip redraw if code unchanged - **Partial**.

## Empty State

"Sync from phone" CTA - **Partial**

## Shapes

| Shape | Layout |
|-------|--------|
| Round | Centered OTP, curved text |
| Square | Standard padding |
| Landscape | Larger OTP font - **Planned** |

Code: `WatchOtpScreen.kt` - **Partial**
"""

REMAINING["03-wear/37-wear-navigation.md"] = """# 37 - Wear Navigation

Completely different from phone - optimized for small round screens.

## Navigation Model

```text
Home (OTP swipe) ←→ Sync screen
       ↓ long press
    Quick menu (favorite, settings)
```

## No Shared Nav Graph with Phone

Watch has own Activity and navigation - not `NomaKeyNavHost`.

## Back Behavior

- Back from sync → home
- Back from home → exit app (no stack)

## Future Screens

- Settings (minimal)
- Sync progress ([39-wear-sync-ui](39-wear-sync-ui.md))
- Complication config ([40-watch-complications](40-watch-complications.md))

**Status: Draft** - single screen today.
"""

REMAINING["03-wear/38-wear-components.md"] = """# 38 - Wear Components

## WatchOTPCard

- Large monospace OTP (24sp+)
- Circular countdown ring
- Issuer truncated to one line

## WatchTimerRing

- Sweeping arc for TOTP period
- Red pulse when <5s - **Planned**

## WatchAccountChip

- Small issuer label for list mode

## WatchSyncBadge

- Icon: synced / stale / error

## WatchEmptyState

- "Open NomaKey on phone to sync"

## WatchConfirmDialog

- Full-screen confirm for delete - **Planned**

## Design Tokens

Reuse Noma colors from phone theme where possible; larger touch targets (48dp min).

**Partial** - basic Compose layout in `WatchOtpScreen.kt`.
"""

REMAINING["03-wear/39-wear-sync-ui.md"] = """# 39 - Wear Sync UI

## States

```mermaid
stateDiagram-v2
    [*] --> Waiting
    Waiting --> Receiving: Phone sends
    Receiving --> Decrypting
    Decrypting --> Imported
    Imported --> Done
    Decrypting --> Error
    Error --> Waiting: Retry
```

## Screen Copy

| State | User sees |
|-------|-----------|
| Waiting | "Waiting for phone..." |
| Receiving | "Receiving accounts..." |
| Decrypting | "Securing accounts..." |
| Imported | "42 accounts ready" |
| Error | "Sync failed - tap to retry" |

## Triggers

- Auto on first launch if empty
- Manual from phone Settings

**Status: Planned** - sync happens in background today.
"""

REMAINING["03-wear/40-watch-complications.md"] = """# 40 - Watch Complications

## Complication Types

| Type | Shows | Tap action |
|------|-------|------------|
| Short text | Current OTP | Open app |
| Ranged value | Countdown arc | Open app |
| Large image | Issuer icon + OTP | Open app |

## Favorite Account

User picks one account for complication - **Planned**.

## Tiles (Future)

Scrollable OTP tiles on watch home - **Planned**.

## Update Frequency

Balance readability vs battery - max 1 update/second during active period.

**Status: Planned** - no complication provider yet.
"""

REMAINING["03-wear/41-watch-battery.md"] = """# 41 - Watch Battery

## Timer Policy

| Scenario | Update rate |
|----------|-------------|
| App foreground | 1 Hz |
| App background | Stop timer |
| Complication active | 1 Hz for favorite only |
| AOD | 1/15 Hz - **Planned** |

## Redraw Rules

- Skip recomposition if OTP string unchanged
- Use `derivedStateOf` for countdown
- No wake locks

## Sync Schedule

- On-demand only (no periodic background sync)
- Debounce 5s for batch account changes on phone

## Target

<2% battery per day with 10 accounts, 30min daily use.
"""

REMAINING["03-wear/42-watch-recovery.md"] = """# 42 - Watch Recovery

## Scenarios

| Scenario | Recovery |
|----------|----------|
| Factory reset watch | Re-pair → sync from phone |
| New watch | Install app → sync from phone |
| Lost watch | Revoke: re-sync phone (secrets unchanged) |
| Broken watch | Replace → sync from phone |
| Phone lost, watch OK | **Watch still works** until secret rotation |
| Both lost | Google Backup restore phone → sync watch |

## Phone Lost - Watch Still Works

Critical UX message: watch remains independent authenticator.

## Re-Sync After Watch Replace

1. Install NomaKey on new watch
2. Open app → "Sync from phone"
3. Confirm on phone (biometric - **Planned**)
4. Encrypted transfer completes

## No Watch-Only Backup (V1)

Watch backup via phone sync only. Document limitation in [29-known-limitations](../08-future/29-known-limitations.md).
"""

# --- 04-security ---
REMAINING["04-security/12-backup-system.md"] = """# 12 - Backup System

## Philosophy

Android Auto Backup only - no custom NomaKey cloud. See ADR-003.

## What Gets Backed Up

- EncryptedSharedPreferences (accounts JSON)
- User preferences (non-secret)
- Excluded: runtime caches, logs

Code: `BackupManager.kt`, `backup_rules.xml` - **Partial**

## Dashboard (Planned)

Settings shows: Backup enabled/disabled, last backup estimate, link to system settings.

## Verify Backup

Guide user to check Google Backup status - **Planned**.

## Restore Flow

1. Install NomaKey on new device
2. Sign in to same Google account
3. Restore from backup during setup
4. Open NomaKey - accounts appear

## Failures

| Issue | Guidance |
|-------|----------|
| Backup disabled | Enable in system settings |
| Wrong Google account | Switch account |
| Backup stale | Export manual backup |
"""

REMAINING["04-security/14-security.md"] = """# 14 - Security Overview

## Layers

| Layer | Mechanism | Status |
|-------|-----------|--------|
| Storage | EncryptedSharedPreferences + Keystore | **Implemented** |
| App access | Biometric / PIN lock | **Partial** |
| Clipboard | Auto-clear 30s | **Partial** |
| Screenshots | FLAG_SECURE on sensitive screens | **Implemented** |
| Root | Detection + warning | **Implemented** |
| Logging | No secret logging | **Implemented** |
| Network | No network for OTP | **Implemented** |

## Authentication

- `BiometricAuth.kt` - **Partial**
- `AppLockManager.kt` - **Partial**
- Lock screen: `LockScreen.kt` - **Implemented**

## Clipboard

`ClipboardHelper.kt` - clear after timeout; API 26+ compatible.

## Threat Detail

See [44-threat-model](44-threat-model.md) and [43-crypto](43-crypto.md).
"""

REMAINING["04-security/43-crypto.md"] = """# 43 - Cryptography

## Algorithms

| Use | Algorithm | Status |
|-----|-----------|--------|
| OTP | HMAC-SHA1/256/512 | **Implemented** |
| Storage | AES-256-GCM via EncryptedSharedPreferences | **Implemented** |
| Keys | Android Keystore | **Implemented** |
| Random | SecureRandom | **Implemented** |

## Key Storage

`KeystoreManager.kt` - hardware-backed when available.

## Secret Serialization

Accounts stored as JSON in encrypted prefs via `SecretEncryption.kt`.

Schema version field for migrations - **Partial**.

## Nonce / IV

Managed by EncryptedSharedPreferences (AndroidX Security).

## Key Rotation

Document procedure in [46-migration](46-migration.md) - **Planned**.

## What We Don't Do

- Custom crypto primitives
- Hard-coded keys
- Plaintext secrets on disk
"""

REMAINING["04-security/44-threat-model.md"] = """# 44 - Threat Model

## Assets

- TOTP/HOTP secrets
- Account metadata
- Export files

## Threats

| Threat | Risk | Mitigation |
|--------|------|------------|
| Stolen unlocked phone | High | App lock, timeout |
| Stolen locked phone | Medium | Keystore, encryption |
| ADB backup extract | Medium | Exclude from backup rules; encrypted prefs |
| Root / Magisk | Medium | Root detection + warning |
| Malware clipboard | Medium | Auto-clear clipboard |
| QR shoulder surf | Low | Expiring export QR - Planned |
| Overlay attack | Medium | FLAG_SECURE - **Implemented** |
| Accessibility abuse | Low | Minimize a11y exposure of secrets |
| Network intercept | N/A | No network secrets |

## Out of Scope (V1)

Nation-state adversaries, physical lab attacks on Keystore.
"""

REMAINING["04-security/45-audit-log.md"] = """# 45 - Audit Log

## Purpose

Local troubleshooting log - **not** user surveillance.

## Events Logged

| Event | Fields |
|-------|--------|
| Import | count, source, timestamp |
| Export | count, method, timestamp |
| Delete | account id hash, timestamp |
| Sync | direction, count, result |
| Backup | status check result |
| Restore | detected on launch |

## Never Logged

- OTP values
- Raw secrets
- Clipboard contents

## Storage

Ring buffer, max 500 entries, encrypted prefs or separate file - **Planned**.

## Access

Developer mode only - [64-developer-mode](../06-development/64-developer-mode.md).

**Status: Planned**
"""

REMAINING["04-security/46-migration.md"] = """# 46 - Migration Strategy

## Schema Versions

| Version | Storage | Notes |
|---------|---------|-------|
| 1 | EncryptedSharedPreferences JSON | **Current** |
| 2 | Room + SQLCipher | **Planned** |
| 3 | Account types (passkeys) | **Planned** |

## Encryption Migration

If Keystore key rotation required:
1. Read with old key
2. Re-encrypt with new key
3. Atomic write
4. Verify count

## Protocol Migration

Watch sync includes `schemaVersion`; reject incompatible with user message.

## Backup Migration

Export format version in JSON (`SecretEncryption.SCHEMA_VERSION`).

## Rules (DDD)

No schema change without updating this doc and [15-storage](../05-architecture/15-storage.md).
"""

REMAINING["04-security/66-time-integrity.md"] = """# 66 - Time Integrity

## Problem

TOTP requires accurate time. Manual clock changes cause silent OTP failures.

## Detection

`TimeDriftChecker.kt` - compares device time vs trusted estimate - **Partial**.

## Conditions Checked

| Check | Status |
|-------|--------|
| Auto time disabled | **Partial** |
| Timezone mismatch | **Planned** |
| Large drift (>30s) | **Partial** |
| Manual clock change | **Planned** |

## UX

- Home banner: "Device time may be incorrect"
- Tap → system Date & Time settings
- Dismiss until time fixed - **Planned**

## Watch

Same check on watch launch - **Planned**.

## No NTP Phone Home

Use system time APIs only; optional SNTP verify - **Planned** for drift only.
"""

# --- 05-architecture ---
REMAINING["05-architecture/15-storage.md"] = """# 15 - Storage Schema

## Account-Centric Model

```text
Account
├── id: String (UUID)
├── issuer: String
├── accountName: String
├── secret: String (Base32)
├── otpType: TOTP | HOTP
├── digits, period, counter, algorithm
├── createdAt: Long
├── group, tags, iconKey
├── [future] recoveryCodes
├── [future] notes
├── [future] lastUsedAt
└── [future] deviceIds[]
```

Code: `Account.kt` - **Partial**

## Current Storage

EncryptedSharedPreferences via `SecretEncryption` - **Implemented**

## Future Storage (Room)

| Entity | Fields |
|--------|--------|
| accounts | Account columns |
| tags | id, name |
| favorites | accountId, sortOrder |
| devices | id, type, lastSync |
| settings | key-value |
| audit | event log |

## Settings Keys

Document in code as constants; no secrets in settings.

## Identity Security Hub

Extend `Account` with `credentialType` enum: OTP, PASSKEY, RECOVERY - **Planned**.
"""

REMAINING["05-architecture/30-decision-log.md"] = """# 30 - Architecture Decision Log (ADR)

## ADR-001: Wear Data Layer for Sync

**Status:** Accepted  
**Context:** Need phone→watch account transfer.  
**Decision:** Use Wear OS MessageClient/Data Layer.  
**Alternatives:** Bluetooth LE custom, WiFi Direct - rejected (complexity).

## ADR-002: Android Keystore + EncryptedSharedPreferences

**Status:** Accepted  
**Decision:** AndroidX Security Crypto for account storage V1.

## ADR-003: Google Auto Backup (No Custom Cloud)

**Status:** Accepted  
**Decision:** Rely on Android Backup; no NomaKey servers.

## ADR-004: Jetpack Compose

**Status:** Accepted  
**Decision:** Compose for phone and watch UI.

## ADR-005: No Custom Cloud / No Analytics SDKs

**Status:** Accepted  
**Decision:** Zero telemetry, zero proprietary sync servers.

## ADR-006: Account-Centric Domain Model

**Status:** Accepted  
**Decision:** Account is primary entity; OTP is one credential type.

## ADR-007: Noma Wrapper Components

**Status:** Accepted  
**Decision:** No raw Material in feature screens; use Noma* composables.

## ADR-008: Identity Security Hub Extensibility

**Status:** Accepted  
**Decision:** Schema and modules allow passkeys/recovery without rebrand.
"""

REMAINING["05-architecture/47-module-architecture.md"] = """# 47 - Module Architecture

## Current Modules

```text
:core          ← shared domain, crypto, OTP
:phone         ← Android phone app (depends :core)
:watch         ← Wear OS app (depends :core)
```

`settings.gradle.kts` - **Implemented**

## Dependency Rules

- `:core` has no Android UI dependencies
- `:phone` and `:watch` do not depend on each other
- Shared UI → future `:common-ui`

## Future Extractions

| Module | Contents |
|--------|----------|
| `:common-ui` | Noma* composables |
| `:scanner` | QR/camera |
| `:backup` | Export/import |
| `:sync` | Wear Data Layer |

## Package Structure

```text
com.nomakey.authenticator
├── core.model
├── core.crypto
├── core.otp
├── core.sync
├── ui (phone)
├── watch (wear)
└── security
```
"""

REMAINING["05-architecture/48-state-management.md"] = """# 48 - State Management

## Pattern

```text
UI → ViewModel → [UseCase] → Repository → Crypto → Storage
```

UseCase layer - **Planned**.

## ViewModels

| ViewModel | Screen | Status |
|-----------|--------|--------|
| AccountListViewModel | Home | **Implemented** |
| AddAccountViewModel | Add | **Implemented** |
| SettingsViewModel | Settings | **Implemented** |

## State holders

- `StateFlow` for UI state
- `collectAsStateWithLifecycle()` in Compose

## Offline

All reads/writes local; no network state needed.

## Cache

OTP codes computed on demand, not stored.

## Error State

`UiState` sealed class: Loading, Success, Error - **Partial**.
"""

REMAINING["05-architecture/49-data-flow.md"] = """# 49 - Data Flow

## Add Account (QR)

```text
QR frame → QrScanner → OtpAuthParser → AccountValidation
  → AddAccountViewModel → AccountRepository → SecretEncryption
  → KeystoreStorage → UI update → WatchSyncManager.push()
```

## Generate OTP (Home)

```text
AccountListViewModel → Repository.getAll() → TotpGenerator.generate()
  → UI displays code + countdown (recompose each second)
```

## Export

```text
Settings → BackupManager → SecretEncryption.exportAccountsJson()
  → Share intent (user picks destination)
```

## Watch Sync

```text
Phone: WatchSyncManager → encrypt JSON → MessageClient.send()
Watch: WatchSyncService → decrypt → local SecretEncryption.save()
```

## Import

See [66-import-engine](66-import-engine.md).
"""

REMAINING["05-architecture/50-repository-pattern.md"] = """# 50 - Repository Pattern

## Interface

```kotlin
interface AccountRepository {
    fun getAll(): List<Account>
    fun getById(id: String): Account?
    fun save(account: Account)
    fun delete(id: String)
}
```

Code: `AccountRepository.kt` - **Implemented**

## Implementation

Delegates to `SecretEncryption` - **Partial** (no Room yet).

## Use Cases (Planned)

| UseCase | Responsibility |
|---------|----------------|
| AddAccountUseCase | Validate + save + sync |
| ExportAccountsUseCase | Auth gate + export |
| SyncToWatchUseCase | Encrypt + send |
| DeleteAccountUseCase | Delete + undo buffer |

## Testing

- Fake repository for ViewModel tests - **Planned**
- In-memory fake keystore exists: `FakeKeystoreManager.kt`

## Rules

- UI never calls `SecretEncryption` directly
- Repository returns domain models only
"""

REMAINING["05-architecture/63-feature-flags.md"] = """# 63 - Feature Flags

## Purpose

Solo-dev friendly toggles for experimental features.

## Flag Storage

`FeatureFlags` object reading from EncryptedSharedPreferences + BuildConfig overrides.

## Flags (Examples)

| Flag | Default (Release) | Default (Debug) |
|------|-------------------|-----------------|
| passkeys | off | off |
| nearby_transfer | off | on |
| watch_tiles | off | on |
| security_health_v2 | off | on |
| developer_mode | off | on |

## UI (Settings → Experimental)

```
Experimental
☐ Passkeys (future)
☐ Nearby Transfer
☐ Watch Tiles
☐ Security Health V2
```

## Rules

- Ship only when flag removed or default on
- Document each flag in PR
- No flags for security bypass

**Status: Planned**
"""

REMAINING["05-architecture/66-import-engine.md"] = """# 66 - Import Engine (Architecture)

Separate from user-facing [10-import-system](../02-phone/10-import-system.md).

## Pipeline

```text
Importer → Parser → Validator → ConflictResolver → Storage
```

## Components

| Component | Role | Code |
|-----------|------|------|
| Importer | File/QR/clipboard intake | **Partial** |
| Parser | Format-specific parse | `AuthenticatorImportParser` |
| Validator | `AccountValidation` | **Implemented** |
| ConflictResolver | Duplicate logic | **Planned** |
| Storage | Repository save | **Implemented** |

## Adding a Format

1. Implement `ImportParser` interface
2. Register in parser registry
3. Add tests
4. Update doc 10

## No UI in Engine

Parsers return `ImportResult` sealed class; UI handles display.
"""

# --- 06-development ---
REMAINING["06-development/22-testing.md"] = """# 22 - Testing

## Categories

| Category | Location | Status |
|----------|----------|--------|
| Unit (OTP) | `core/src/test/` | **Implemented** |
| Unit (crypto) | `core/src/test/` | **Implemented** |
| Instrumented (Keystore) | `core/src/androidTest/` | **Implemented** |
| Compose UI | `phone/src/androidTest/` | **Partial** |
| Wear UI | `watch/src/androidTest/` | **Planned** |
| Security | Manual + unit | **Partial** |
| A11y | Manual checklist | **Planned** |

## Existing Tests

- `TotpGeneratorTest`, `HotpGeneratorTest`, `Base32Test`
- `OtpAuthParserTest`, `SecretEncryptionTest`
- `KeystoreManagerInstrumentedTest`
- `AccountListScreenTest`

## Run

```bash
./gradlew :core:testDebugUnitTest
./gradlew :phone:connectedDebugAndroidTest
```

See [53-ci-cd](53-ci-cd.md).
"""

REMAINING["06-development/23-performance.md"] = """# 23 - Performance Budgets

| Metric | Target | Status |
|--------|--------|--------|
| Cold start | <300ms | **Not measured** |
| OTP generation | <1ms | **Met** (local HMAC) |
| Import 1000 accounts | <5s | **Not measured** |
| Home scroll (500 items) | 60fps | **Planned** |
| APK size (phone) | <15MB | **TBD** |
| Memory (500 accounts) | <80MB | **TBD** |
| Watch battery | <2%/day | **TBD** |

## Strategies

- LazyColumn + keys
- Avoid recompute OTP for off-screen items
- Debounce search input
- ProGuard/R8 shrink release builds
"""

REMAINING["06-development/24-accessibility.md"] = """# 24 - Accessibility

## Requirements

- TalkBack labels on all interactives
- 48dp minimum touch targets
- Color contrast WCAG AA
- Support 200% system font scale
- Reduced motion: disable animations

## OTP Announcement

Group digits: "1 2 3 4 5 6" not "123456" as number.

## Testing (Before PR)

- TalkBack walkthrough
- Large font (200%)
- Dark mode
- Landscape
- Round + square watch

See [54-testing-checklist](54-testing-checklist.md), [DDD-WORKFLOW](../DDD-WORKFLOW.md).
"""

REMAINING["06-development/27-open-source.md"] = """# 27 - Open Source

## License

MIT - see `LICENSE` in repository root.

## Contributing

See `CONTRIBUTING.md`:
- Fork → branch → PR
- Follow [DDD-WORKFLOW](../DDD-WORKFLOW.md)
- Update docs with feature changes

## Code of Conduct

Be respectful; security issues via `SECURITY.md` (private disclosure).

## Third-Party

- AndroidX, Compose, Material 3
- CameraX, ML Kit
- Wear OS libraries

Document licenses in app About screen - **Planned**.
"""

REMAINING["06-development/51-coding-guidelines.md"] = """# 51 - Coding Guidelines

## Naming

- Kotlin idioms: camelCase functions, PascalCase types
- ViewModels: `FeatureViewModel`
- Screens: `FeatureScreen`

## Compose

- Stateless composables where possible
- State hoisted to ViewModel
- Preview functions for components

## Files

- One public screen per file
- Group by feature, not layer (in phone module)

## KDoc

Public APIs in `:core` require KDoc.

## Lint

- Android Lint + detekt in CI
- Fix warnings before merge

## Security

- Never log secrets
- No hardcoded keys
- Use `EncryptedSharedPreferences` for sensitive data
"""

REMAINING["06-development/52-git-workflow.md"] = """# 52 - Git Workflow

## Branches

| Branch | Purpose |
|--------|---------|
| `main` | Production-ready |
| `feature/*` | New features |
| `fix/*` | Bug fixes |
| `release/*` | Release prep |

## Commits

Conventional style preferred: `feat:`, `fix:`, `docs:`, `test:`

## Versioning

Semantic versioning: MAJOR.MINOR.PATCH

## Tags

`v1.0.0` on release commits.

## PR Requirements

- CI green
- Doc updates (DDD)
- [54-testing-checklist](54-testing-checklist.md) for UI changes
"""

REMAINING["06-development/53-ci-cd.md"] = """# 53 - CI/CD

## Pipeline

GitHub Actions: `.github/workflows/ci.yml` - **Implemented**

## Steps

1. Checkout
2. Set up JDK
3. `./gradlew :core:testDebugUnitTest`
4. `./gradlew :phone:assembleDebug :watch:assembleDebug`
5. `./gradlew lint` (where configured)

## Future

- Sign release APK/AAB
- Upload to Play Internal Testing
- Wear screenshot tests

## Local Parity

Run same gradle commands before push.
"""

REMAINING["06-development/54-testing-checklist.md"] = """# 54 - Testing Checklist

Per-feature checkbox before merge.

## Every Screen

- [ ] Renders light + dark
- [ ] TalkBack usable
- [ ] 200% font scale OK
- [ ] Back navigation works
- [ ] Error state shown
- [ ] Empty state shown

## Account Features

- [ ] Add QR + manual
- [ ] Delete confirm
- [ ] Copy OTP
- [ ] Import sample file
- [ ] Export JSON

## Security

- [ ] Lock screen gates app
- [ ] Screenshot blocked on sensitive screens
- [ ] Clipboard clears

## Watch

- [ ] Sync receives accounts
- [ ] OTP generates offline
- [ ] Round + square layouts

## Docs

- [ ] Relevant doc updated
- [ ] Status labels accurate
"""

REMAINING["06-development/64-developer-mode.md"] = """# 64 - Developer Mode

Hidden screen for developers. User diagnostics: [64-diagnostics](../02-phone/64-diagnostics.md).

## Entry

7 taps on version in Settings → About.

## Tools

| Tool | Purpose |
|------|---------|
| DB viewer | List accounts (masked secrets) |
| Export logs | Audit log dump |
| Test OTP | Generate for sample secret |
| Time offset | Simulate drift |
| Sync debug | Force push/pull |
| Encryption test | Round-trip encrypt |
| Benchmark | Import 1000 accounts |

## Safety

- Debug builds only OR flag-gated
- Never expose full secrets without confirm
- Not shipped prominently in release

**Status: Planned**
"""

REMAINING["06-development/67-definition-of-done.md"] = """# 67 - Definition of Done

A feature is **complete** only when ALL apply:

## Checklist

- [ ] UI implemented (phone)
- [ ] Dark mode verified
- [ ] Accessibility checked (TalkBack, large font)
- [ ] Unit tests for business logic
- [ ] UI tests for critical paths (where feasible)
- [ ] **Wear support** if feature affects accounts - or documented N/A
- [ ] **Documentation updated** (DDD - relevant doc in `docs/`)
- [ ] Strings externalized for localization
- [ ] Performance acceptable (no jank on target devices)
- [ ] No known crashes in feature flow
- [ ] Lint/detekt clean
- [ ] [54-testing-checklist](54-testing-checklist.md) completed

## Exceptions

Document in PR why wear or tests deferred - requires follow-up issue.
"""

# --- 07-release ---
REMAINING["07-release/25-localization.md"] = """# 25 - Localization

## Target Languages (V1+)

English (default), Hindi, Spanish, German, French, Japanese, Arabic

## RTL

Arabic requires RTL layout mirroring - test all screens.

## OTP Display

OTP digits remain LTR even in RTL locales.

## Strings

All user-visible text in `strings.xml` - **Partial** (some hardcoded in Compose).

## Plurals

Account count, import summary use `plurals` resources.

## Wear

Same string keys where possible; shorter variants for watch.

**Status: Draft** - English only today.
"""

REMAINING["07-release/26-play-store.md"] = """# 26 - Play Store

## Listing Assets

- Icon 512×512
- Feature graphic 1024×500
- Phone screenshots (min 4)
- Wear screenshots (min 2) - **Required for Wear app**

## Data Safety

Declare:
- No data collected
- No data shared
- Encryption in transit N/A (offline)
- Encryption at rest: yes (device)

## Permissions Justification

| Permission | Play declaration |
|------------|------------------|
| CAMERA | QR code scanning for setup |
| USE_BIOMETRIC | Optional app lock |

## Checklist

- [ ] Privacy policy URL (GitHub README acceptable)
- [ ] Content rating questionnaire
- [ ] Target API level current
- [ ] Wear OS companion listed correctly

**Status: Draft**
"""

# --- 08-future ---
REMAINING["08-future/28-roadmap.md"] = """# 28 - Roadmap

## MVP (Current)

- TOTP/HOTP generation
- QR + manual add
- Encrypted local storage
- Basic phone UI
- Basic watch UI + sync

## V1

- Onboarding, security health, device awareness
- Full import/export
- Noma design system wrappers
- Room migration
- Play Store release

## V2

- Watch complications + tiles
- Passkeys (Identity Security Hub)
- Plugin import formats
- Tablet adaptive layouts

## V3

- Desktop companion ([56-desktop-app](56-desktop-app.md))
- Enterprise profiles ([58-business](58-business.md))
- Security keys USB/NFC
"""

REMAINING["08-future/29-known-limitations.md"] = """# 29 - Known Limitations

Intentional exclusions - prevents scope creep.

| Limitation | Reason |
|------------|--------|
| No cloud sync | Trust model |
| No SMS OTP | Insecure channel |
| No iOS V1 | Resource focus |
| No watch-only backup | Sync from phone |
| No browser extension V1 | Separate product surface |
| No push-based MFA | Requires server |
| No account recovery without backup/export | User responsibility |
| EncryptedSharedPreferences scale | Room planned for 1000+ |

Document new limitations here before closing as "won't fix".
"""

REMAINING["08-future/55-plugin-system.md"] = """# 55 - Plugin System

## Vision

Import/export plugins for enterprise and community formats.

## Architecture

```text
Plugin interface → Register at startup → UI lists available importers
```

## Examples

- 1Password OTP export
- Bitwarden JSON
- Custom enterprise CSV

## Security

Plugins run in-app sandbox; no network without user consent.

**Status: Planned** - post V1.
"""

REMAINING["08-future/56-desktop-app.md"] = """# 56 - Desktop App

## Platforms

Windows, Linux, macOS

## Features

- View/copy OTPs
- USB security key support (future)
- Nearby sync with phone (BLE/WiFi)

## Architecture Options

- Kotlin Multiplatform shared `:core`
- Tauri/Electron shell - TBD

**Status: Planned** - V3 roadmap.
"""

REMAINING["08-future/57-ios.md"] = """# 57 - iOS

## Scope

Out of scope for V1. Future consideration.

## Challenges

- No Wear Data Layer cross-platform
- App Store backup rules differ
- watchOS separate app

## Approach

Shared crypto/OTP spec in docs; platform-native UI.

**Status: Draft**
"""

REMAINING["08-future/58-business.md"] = """# 58 - Business Model

## Open Source Core

MIT license remains for core authenticator.

## Revenue Options (Future)

| Model | Notes |
|-------|-------|
| Donations | GitHub Sponsors |
| Premium | Enterprise MDM, audit logs |
| Support contracts | B2B |

## Principles

- Free tier fully functional for personal use
- No ads, ever
- No selling user data (none collected)

**Status: Draft**
"""
