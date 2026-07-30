#!/usr/bin/env python3
"""Generate the complete NomaKey documentation suite (68 docs + README + DDD)."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "docs"

STATUS = {
    "00-product/01-project-overview.md": "Reviewed",
    "00-product/03-user-flows.md": "Reviewed",
    "00-product/60-faq.md": "Reviewed",
    "00-product/61-competitive-analysis.md": "Reviewed",
    "00-product/68-device-awareness.md": "Draft",
    "01-design/02-design-principles.md": "Reviewed",
    "01-design/04-information-architecture.md": "Reviewed",
    "01-design/05-design-system.md": "Reviewed",
    "01-design/06-components.md": "Reviewed",
    "01-design/59-brand-guidelines.md": "Draft",
    "01-design/62-design-decisions.md": "Reviewed",
    "01-design/65-issuer-icon-pack.md": "Partial",
    "02-phone/07-home-screen.md": "Partial",
    "02-phone/08-account-management.md": "Partial",
    "02-phone/09-qr-scanner.md": "Partial",
    "02-phone/10-import-system.md": "Partial",
    "02-phone/11-export-system.md": "Partial",
    "02-phone/17-notifications.md": "Draft",
    "02-phone/18-security-health.md": "Draft",
    "02-phone/19-compose-design-system.md": "Partial",
    "02-phone/20-compose-navigation.md": "Implemented",
    "02-phone/31-phone-home.md": "Partial",
    "02-phone/32-phone-account-details.md": "Partial",
    "02-phone/33-phone-settings.md": "Partial",
    "02-phone/34-phone-onboarding.md": "Draft",
    "02-phone/35-phone-permissions.md": "Partial",
    "02-phone/64-diagnostics.md": "Draft",
    "03-wear/13-watch-sync.md": "Partial",
    "03-wear/16-phone-watch-protocol.md": "Partial",
    "03-wear/21-wear-os.md": "Reviewed",
    "03-wear/36-wear-home.md": "Partial",
    "03-wear/37-wear-navigation.md": "Draft",
    "03-wear/38-wear-components.md": "Partial",
    "03-wear/39-wear-sync-ui.md": "Draft",
    "03-wear/40-watch-complications.md": "Draft",
    "03-wear/41-watch-battery.md": "Draft",
    "03-wear/42-watch-recovery.md": "Reviewed",
    "04-security/12-backup-system.md": "Partial",
    "04-security/14-security.md": "Partial",
    "04-security/43-crypto.md": "Implemented",
    "04-security/44-threat-model.md": "Reviewed",
    "04-security/45-audit-log.md": "Draft",
    "04-security/46-migration.md": "Partial",
    "04-security/66-time-integrity.md": "Partial",
    "05-architecture/15-storage.md": "Partial",
    "05-architecture/30-decision-log.md": "Reviewed",
    "05-architecture/47-module-architecture.md": "Implemented",
    "05-architecture/48-state-management.md": "Partial",
    "05-architecture/49-data-flow.md": "Partial",
    "05-architecture/50-repository-pattern.md": "Partial",
    "05-architecture/63-feature-flags.md": "Draft",
    "05-architecture/66-import-engine.md": "Partial",
    "06-development/22-testing.md": "Partial",
    "06-development/23-performance.md": "Reviewed",
    "06-development/24-accessibility.md": "Reviewed",
    "06-development/27-open-source.md": "Implemented",
    "06-development/51-coding-guidelines.md": "Reviewed",
    "06-development/52-git-workflow.md": "Reviewed",
    "06-development/53-ci-cd.md": "Implemented",
    "06-development/54-testing-checklist.md": "Reviewed",
    "06-development/64-developer-mode.md": "Draft",
    "06-development/67-definition-of-done.md": "Reviewed",
    "07-release/25-localization.md": "Draft",
    "07-release/26-play-store.md": "Draft",
    "08-future/28-roadmap.md": "Reviewed",
    "08-future/29-known-limitations.md": "Reviewed",
    "08-future/55-plugin-system.md": "Draft",
    "08-future/56-desktop-app.md": "Draft",
    "08-future/57-ios.md": "Draft",
    "08-future/58-business.md": "Draft",
}

META = """> Status: {status}
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

"""

def doc(body: str, path: str) -> str:
    status = STATUS.get(path, "Draft")
    if not body.startswith("#"):
        body = f"# Document\n\n{body}"
    if not body.startswith("> Status"):
        return META.format(status=status) + body
    return body

DOCS = {}

# --- 00-product ---
DOCS["00-product/01-project-overview.md"] = """# 01 - Project Overview

## Purpose

**What is NomaKey?** An **Identity Security Hub** - V1 ships as an offline-first TOTP/HOTP authenticator for Android and Wear OS. Architecture must support passkeys, security keys, and enterprise profiles without rebranding.

## Vision

Not "another authenticator."

| Pillar | Description |
|--------|-------------|
| Offline-first | OTP generated locally; no server |
| Privacy-first | Zero telemetry; no custom cloud |
| Watch-first | Wear OS is an independent authenticator |
| No vendor lock-in | RFC 6238/4226; export/import |
| Material 3 | Modern Compose UI; adaptive layouts |
| Open architecture | Multi-module; documented ADRs |
| Zero telemetry | No analytics SDKs |

## Mission

> NomaKey enables secure two-factor authentication on Android phones and Wear OS devices without relying on proprietary cloud services, while providing seamless recovery through secure local storage and Android's built-in backup ecosystem.

## Goals

### Functional
- Generate TOTP/HOTP - **Implemented** (`TotpGenerator`, `HotpGenerator`)
- Import Google Authenticator, Aegis, otpauth - **Partial** (`AuthenticatorImportParser`)
- Export securely - **Partial** (JSON via `BackupManager`)
- Phone + Watch independent operation - **Partial** (`WatchSyncManager`)
- Device awareness dashboard - **Planned** ([68-device-awareness](68-device-awareness.md))

### Non-functional
- Cold start <300ms
- OTP generation <1ms
- Crash-free sessions >99.5%
- Battery <1%/day

## Target Users

| Persona | Needs |
|---------|--------|
| Normal user | ~5 accounts; simplicity |
| Developer | 100+ accounts; GitHub, AWS, Azure |
| Business owner | Banking, Stripe, cloud consoles |
| Traveler | Offline; watch without phone |

## Platforms

| Platform | Status |
|----------|--------|
| Android Phone | **Implemented** |
| Wear OS | **Implemented** (partial UI) |
| Tablet | **Planned** |
| Desktop | **Planned** ([56-desktop-app](../08-future/56-desktop-app.md)) |

## Standards

- TOTP RFC 6238 - SHA-1/256/512; 6/8 digits; 30/60s
- HOTP RFC 4226
- `otpauth://` URI scheme

## Key Features

| Feature | Status |
|---------|--------|
| QR Scan | Partial - `QrScanner.kt` |
| Manual Entry | Implemented - `AddAccountScreen` |
| Watch Sync | Partial - Wear Data Layer |
| Encrypted Storage | Implemented - Keystore + EncryptedSharedPreferences |
| Security Health | Planned - doc 18 |
| Device Awareness | Planned - doc 68 |

## Out of Scope (V1)

SMS OTP, password manager, push MFA, cloud OTP generation, custom NomaKey servers, browser extension.

## Identity Security Hub (Future)

| Capability | Doc |
|------------|-----|
| Passkeys (FIDO2) | [28-roadmap](../08-future/28-roadmap.md) |
| Security keys | 08-future |
| Recovery codes | [15-storage](../05-architecture/15-storage.md) |
| Enterprise profiles | [58-business](../08-future/58-business.md) |

## Code References

- Package: `com.nomakey.authenticator`
- Modules: `:core`, `:phone`, `:watch`
- Account model: `core/.../model/Account.kt`
"""

DOCS["00-product/03-user-flows.md"] = """# 03 - User Flows

Every interaction path: entry → validation → success → failure → recovery.

## First Launch

```mermaid
flowchart TD
    Install[Install] --> Lock{App lock?}
    Lock -->|Yes| Biometric[Biometric/PIN]
    Lock -->|No| Home[Empty Home]
    Biometric --> Home
    Home --> Add[Add Account]
    Add --> Scan[Scan QR]
    Scan --> Saved[Account Saved]
    Saved --> Sync{Watch paired?}
    Sync -->|Yes| WatchSync[Offer Watch Sync]
    Sync -->|No| Done[Done]
    WatchSync --> Done
```

| Step | Status |
|------|--------|
| Onboarding wizard | **Planned** - [34-phone-onboarding](../02-phone/34-phone-onboarding.md) |
| Permission prompts | **Partial** |

## Add Account (QR)

Home → FAB → Scanner → Parse otpauth → Duplicate check → Preview → Save → Watch sync prompt → Success snackbar

**Failure:** Invalid QR → error + retry; Camera denied → manual entry fallback ([35-phone-permissions](../02-phone/35-phone-permissions.md))

## Manual Entry

Home → FAB → Manual tab → Validate fields → Save → Done

## Delete Account

Detail → Delete → Confirm dialog → Deleted → Undo snackbar (**Planned**)

## Export

Settings → Export → Biometric (**Planned**) → JSON file → Share sheet

## Import

Add/Settings → Import → Parse → Preview conflicts → Import → Summary

## Phone → Watch Sync

Account added/changed → `WatchSyncManager.pushAccounts()` → Wear receives → `WatchSyncService` decrypts → Local storage

## Watch Lost / Phone Lost

See [42-watch-recovery](../03-wear/42-watch-recovery.md), [12-backup-system](../04-security/12-backup-system.md)

## Time Incorrect

`TimeDriftChecker` → Banner → Open Date & Time settings → Clear banner. See [66-time-integrity](../04-security/66-time-integrity.md).

## Biometric Failed

Retry → Device credential → Cancel → remain locked
"""

DOCS["00-product/60-faq.md"] = """# 60 - FAQ

## Why no custom cloud?

Secrets never leave devices except encrypted Android Backup or user-initiated export. Custom cloud increases attack surface and privacy risk.

## Why Google Backup?

OS-managed, encrypted, tied to user's Google account. No NomaKey servers to breach. See [12-backup-system](../04-security/12-backup-system.md).

## Why no iPhone?

V1 focuses Android + Wear OS. See [57-ios](../08-future/57-ios.md).

## Why no SMS OTP?

SMS is interceptable; out of scope by design.

## Is the watch just a remote display?

**No.** After one-time sync, the watch generates OTPs locally. See [21-wear-os](../03-wear/21-wear-os.md).

## Can I use NomaKey without a watch?

Yes. Phone is fully functional alone.

## What if I lose my phone?

Restore via Google Backup on new device, or encrypted export if created beforehand.

## What formats can I import?

Google Authenticator migration URIs, Aegis JSON, standard otpauth URIs. See [10-import-system](../02-phone/10-import-system.md).

## Is NomaKey open source?

Yes - MIT license. See [27-open-source](../06-development/27-open-source.md).
"""

DOCS["00-product/61-competitive-analysis.md"] = """# 61 - Competitive Analysis

## Feature Matrix

| Feature | Google Auth | Aegis | 2FAS | Authy | **NomaKey** |
|---------|-------------|-------|------|-------|-------------|
| Wear OS | Limited | No | No | No | **Yes (independent)** |
| Offline | Yes | Yes | Yes | Partial | **Yes** |
| Google Backup | Partial | No | No | Cloud | **Yes (OS)** |
| Security Dashboard | No | No | No | No | **Planned** |
| Watch Independence | No | No | No | No | **Yes** |
| Device Awareness | No | No | No | No | **Planned** |
| Open Source | No | Yes | Yes | No | **Yes (MIT)** |
| No Account Required | Yes | Yes | Yes | No | **Yes** |
| Encrypted Export | No | Yes | Yes | Cloud | **Partial** |

## Differentiators

1. Wear OS as equal product - not companion
2. Device awareness - phone + watch health ([68-device-awareness](68-device-awareness.md))
3. Security health dashboard - actionable recommendations
4. Identity Security Hub roadmap
5. Documentation-driven development

## When Competitors Win

- **Authy:** multi-device cloud sync
- **Aegis:** maximum OSS tweakability (phone-only)
- **Google:** zero install friction

## Strategic Focus

Compete on **trust, recovery, watch independence, and polish** - not cloud sync.
"""

DOCS["00-product/68-device-awareness.md"] = """# 68 - Device Awareness (Flagship)

## Purpose

Make the phone ↔ watch relationship **visible and trustworthy**. Flagship differentiator vs Google Authenticator and Authy.

## Your Devices Screen

```text
Your Devices

📱 Pixel 9 Pro
   Primary · Healthy · Backup enabled

⌚ Galaxy Watch 7
   Synced · 42 accounts · Last sync: 2 min ago

Overall Status: ★★★★★ Excellent
```

## Questions Answered

| Question | Source |
|----------|--------|
| Is my watch up to date? | Last sync, account count |
| Is anything missing? | Sync diff queue |
| Is backup healthy? | [12-backup-system](../04-security/12-backup-system.md) |
| Am I protected if I lose phone? | Backup + export status |

## Entry Points

- Home security banner - **Planned**
- Settings → Devices - **Planned**
- [18-security-health](../02-phone/18-security-health.md)

## Data Sources

| Field | Source |
|-------|--------|
| Phone health | App lock, backup, time, DB |
| Watch health | Wear Data Layer, sync prefs |
| Overall rating | Weighted health score |

## States

| Status | Meaning |
|--------|---------|
| Excellent | All checks pass |
| Good | Minor recommendations |
| Needs Attention | Action required |
| Critical | Backup off + no export |

## Implementation

**Status: Planned.** Partial data in `SettingsViewModel` (backup/sync messages).

## References

- [13-watch-sync](../03-wear/13-watch-sync.md)
- [33-phone-settings](../02-phone/33-phone-settings.md)
"""

# --- 01-design ---
DOCS["01-design/02-design-principles.md"] = """# 02 - Design Principles

Behavioral design bible for phone and watch.

## Core Principles

1. **Security without friction** - Protect by default; don't punish normal use
2. **Offline always works** - No network-dependent UI states
3. **Account-centric** - User thinks in services (GitHub), not algorithms
4. **Undo everywhere** - Delete, import, rename recoverable via snackbar
5. **Watch parity** - If it affects accounts, consider watch impact
6. **No dark patterns** - No upsells, no fear-based nags

## UX Rules

| Rule | Rationale |
|------|-----------|
| OTP visible on home | Primary action is copy/use code |
| Countdown below OTP | Scan pattern: code first, timer second |
| Biometric before export | Sensitive action gate |
| Bottom sheets for add flow | Context preserved on home |
| Cards not dense lists | Touch targets; visual hierarchy |

## Noma Component Rule

Feature screens use `NomaPrimaryButton`, `NomaCard`, `NomaOTPCard` - **never** raw Material `Button()`/`Card()`. See [19-compose-design-system](../02-phone/19-compose-design-system.md).

## Accessibility

- 48dp minimum touch targets
- TalkBack labels on every interactive element
- Support 200% font scale
- Reduced motion respected

## Error Philosophy

- Explain what happened
- Offer one clear next action
- Never blame the user

## References

- [62-design-decisions](62-design-decisions.md)
- [05-design-system](05-design-system.md)
"""

DOCS["01-design/04-information-architecture.md"] = """# 04 - Information Architecture

## App Hierarchy

```text
NomaKey
├── Home (Account List)
│   ├── Search / Filters
│   ├── Account Detail
│   └── FAB → Add Account
│       ├── QR Scan
│       └── Manual Entry
├── Settings
│   ├── Security (lock, biometric)
│   ├── Appearance
│   ├── Watch & Devices
│   ├── Backup & Export
│   ├── Import
│   ├── Notifications
│   ├── Diagnostics
│   └── About
└── Lock (gate)
```

## Navigation Tree (Phone)

| Route | Screen | Status |
|-------|--------|--------|
| `account_list` | Home | Implemented |
| `add_account` | Add | Implemented |
| `account_detail/{id}` | Detail | Implemented |
| `settings` | Settings | Implemented |
| `lock` | Lock | Implemented |

Code: `phone/.../navigation/Routes.kt`, `NomaKeyNavHost.kt`

## Deep Links (Planned)

| URI | Action |
|-----|--------|
| `nomakey://import?data=...` | Import otpauth |
| `nomakey://account/{id}` | Open account |

## Global Components

- Top app bar with search
- FAB (add account)
- Security banner (backup/time)
- Snackbar host (undo, errors)

## Tablet / Adaptive (Planned)

Master-detail: list + detail side-by-side. See [31-phone-home](../02-phone/31-phone-home.md).

## Wear IA

Completely separate - see [37-wear-navigation](../03-wear/37-wear-navigation.md).
"""

DOCS["01-design/05-design-system.md"] = """# 05 - Design System

Visual language for NomaKey. Material 3 base with Noma signature accent.

## Typography

| Token | Use | Material role |
|-------|-----|---------------|
| OTP Display | 32sp mono | `displayMedium` |
| Account Title | 16sp medium | `titleMedium` |
| Issuer | 14sp regular | `bodyMedium` |
| Caption | 12sp | `labelSmall` |

Code: `phone/.../theme/Type.kt`

## Spacing

| Token | Value |
|-------|-------|
| xs | 4dp |
| sm | 8dp |
| md | 16dp |
| lg | 24dp |
| xl | 32dp |

## Colors

| Token | Purpose |
|-------|---------|
| NomaPrimary | Signature accent (not Material You alone) |
| NomaSurface | Cards, sheets |
| NomaError | Destructive actions |
| OTP countdown urgent | <5s remaining |

Code: `phone/.../theme/Color.kt`, `Theme.kt`

## Buttons

| Component | Use |
|-----------|-----|
| NomaPrimaryButton | Primary CTA |
| NomaOutlinedButton | Secondary |
| NomaDangerButton | Delete, wipe |

## Dialogs & Sheets

- Confirm delete: AlertDialog
- Add account: full-screen or bottom sheet
- Export options: ModalBottomSheet (Planned)

## Dark Mode

Required for every screen. Test before PR merge.

## References

- [59-brand-guidelines](59-brand-guidelines.md)
- [06-components](06-components.md)
"""

DOCS["01-design/06-components.md"] = """# 06 - Components

Cross-platform component catalog. Phone-primary; wear references [38-wear-components](../03-wear/38-wear-components.md).

## Account Avatar

- Issuer icon from pack or letter fallback
- 40dp phone, 32dp watch
- See [65-issuer-icon-pack](65-issuer-icon-pack.md)

## NomaOTPCard

```text
┌─────────────────────────────┐
│ [icon] GitHub               │
│        user@email.com       │
│                             │
│      123 456                │
│      ████████░░  23s        │
└─────────────────────────────┘
```

- Tap to copy
- Long-press → detail (Planned)
- Countdown progress bar

## NomaAccountListItem

Compact row for search results and grouping.

## NomaSearchBar

Filter by issuer, account, tag. Smart filters Planned.

## NomaSecurityBanner

Dismissible; links to fix (backup, time, root).

## NomaEmptyState

Illustration + CTA for first account.

## NomaCountdownTimer

Circular or linear; updates every second; reduced motion = numeric only.

## Implementation

**Partial.** Current screens use Material directly; migration to Noma wrappers Planned.
"""

DOCS["01-design/59-brand-guidelines.md"] = """# 59 - Brand Guidelines

## Logo

- Readable at watch complication size (minimum 24dp)
- Monochrome variant for notifications

## App Icon

| Variant | Use |
|---------|-----|
| Light launcher | Default |
| Dark launcher | Dark theme |
| Wear launcher | Round/square adaptive |
| Small | Status bar |

Code: `phone/src/main/res/mipmap-*`, `watch/src/main/res/mipmap-*`

## Signature Accent

One Noma accent color - dynamic Material You optional overlay, not sole identity.

## Typography (Marketing)

- Headlines: same family as app (Roboto/system default)
- OTP in marketing: monospace

## Screenshots (Play Store)

1. Home with accounts
2. QR scan
3. Watch OTP
4. Settings / security
5. Device awareness (when shipped)

## Voice

- Clear, calm, security-conscious
- No fear marketing
- "Your keys, your devices"
"""

DOCS["01-design/62-design-decisions.md"] = """# 62 - Design Decisions (UX Log)

Separate from architecture ADRs ([30-decision-log](../05-architecture/30-decision-log.md)).

## DD-001: Cards vs List

**Decision:** Cards on home for OTP visibility.  
**Rationale:** Primary action is reading/copying code; cards show OTP inline.

## DD-002: Countdown Below OTP

**Decision:** Timer under code, not beside.  
**Rationale:** F-pattern scanning; code is primary.

## DD-003: Bottom Sheet vs Dialog for Add

**Decision:** Full-screen add flow (current); bottom sheet for quick add (future).  
**Rationale:** Manual entry needs keyboard space.

## DD-004: Biometric Before Export

**Decision:** Require biometric/PIN before export.  
**Rationale:** Export exposes all secrets.

## DD-005: Home Security Badges

**Decision:** Subtle banner, not modal.  
**Rationale:** Inform without blocking OTP access.

## DD-006: Undo Snackbar

**Decision:** 5-second undo for delete, unfavorite, rename.  
**Rationale:** Prevent accidental loss. **Planned.**

## DD-007: No OTP Notifications

**Decision:** Never push OTP codes.  
**Rationale:** Notification surface is attack vector. See [17-notifications](../02-phone/17-notifications.md).

## DD-008: Watch Swipe Navigation

**Decision:** Horizontal swipe between accounts (not phone-style list).  
**Rationale:** Small screen ergonomics.
"""

DOCS["01-design/65-issuer-icon-pack.md"] = """# 65 - Issuer Icon Pack

## Purpose

Visual recognition for 500+ accounts. Vector assets, auto-mapping, fallback avatar.

## Asset Format

- Vector Drawable XML in `phone/src/main/res/drawable/`
- Naming: `ic_issuer_github.xml`, `ic_issuer_google.xml`

## Auto-Mapping

```kotlin
// AccountIconResolver.kt
issuer.lowercase() → icon resource or letter avatar
```

**Status: Partial** - `AccountIconResolver.kt` exists; full pack Planned.

## Fallback

First letter of issuer on colored circle. Consistent hue from issuer hash.

## Initial Pack (Target)

GitHub, Google, Microsoft, Amazon, Facebook, Twitter/X, Dropbox, Stripe, AWS, Azure, Docker, Reddit, Discord, Slack

## Watch

Same icons at 32dp; simplified paths for round clips.

## Adding Icons

1. Add vector XML
2. Register in `AccountIconResolver`
3. Update this doc
"""

from docs_remaining import REMAINING
DOCS.update(REMAINING)

README = """# NomaKey Documentation

Identity Security Hub specification for Android phone + Wear OS - **68 documents** at 1Password/Bitwarden depth.

## Process

- [Documentation-Driven Development (DDD)](DDD-WORKFLOW.md)
- [Definition of Done](06-development/67-definition-of-done.md)

## Flagship Differentiator

- [68 - Device Awareness](00-product/68-device-awareness.md)

## Reading Order

| Audience | Path |
|----------|------|
| New developer | README → [01](00-product/01-project-overview.md) → [03](00-product/03-user-flows.md) → [47](05-architecture/47-module-architecture.md) → [14](04-security/14-security.md) → [13](03-wear/13-watch-sync.md) → [36](03-wear/36-wear-home.md) |
| Phone UI | [02](01-design/02-design-principles.md) → [05](01-design/05-design-system.md) → [31](02-phone/31-phone-home.md) → [32](02-phone/32-phone-account-details.md) → [33](02-phone/33-phone-settings.md) |
| Wear UI | [21](03-wear/21-wear-os.md) → [36](03-wear/36-wear-home.md) → [37](03-wear/37-wear-navigation.md) → [38](03-wear/38-wear-components.md) |
| Security | [44](04-security/44-threat-model.md) → [43](04-security/43-crypto.md) → [14](04-security/14-security.md) → [12](04-security/12-backup-system.md) |
| Shipping | [53](06-development/53-ci-cd.md) → [54](06-development/54-testing-checklist.md) → [26](07-release/26-play-store.md) |

## Folder Index

| Folder | Docs |
|--------|------|
| [00-product/](00-product/) | 01, 03, 60, 61, 68 |
| [01-design/](01-design/) | 02, 04–06, 59, 62, 65 |
| [02-phone/](02-phone/) | 07–11, 17–18, 19–20, 31–35, 64 |
| [03-wear/](03-wear/) | 13, 16, 21, 36–42 |
| [04-security/](04-security/) | 12, 14, 43–46, 66 |
| [05-architecture/](05-architecture/) | 15, 30, 47–50, 63, 66 |
| [06-development/](06-development/) | 22–24, 27, 51–54, 64, 67 |
| [07-release/](07-release/) | 25, 26 |
| [08-future/](08-future/) | 28, 29, 55–58 |

## Status Matrix (68 Documents)

| # | Document | Status |
|---|----------|--------|
| 01 | [01-project-overview](00-product/01-project-overview.md) | Reviewed |
| 02 | [02-design-principles](01-design/02-design-principles.md) | Reviewed |
| 03 | [03-user-flows](00-product/03-user-flows.md) | Reviewed |
| 04 | [04-information-architecture](01-design/04-information-architecture.md) | Reviewed |
| 05 | [05-design-system](01-design/05-design-system.md) | Reviewed |
| 06 | [06-components](01-design/06-components.md) | Reviewed |
| 07 | [07-home-screen](02-phone/07-home-screen.md) | Partial |
| 08 | [08-account-management](02-phone/08-account-management.md) | Partial |
| 09 | [09-qr-scanner](02-phone/09-qr-scanner.md) | Partial |
| 10 | [10-import-system](02-phone/10-import-system.md) | Partial |
| 11 | [11-export-system](02-phone/11-export-system.md) | Partial |
| 12 | [12-backup-system](04-security/12-backup-system.md) | Partial |
| 13 | [13-watch-sync](03-wear/13-watch-sync.md) | Partial |
| 14 | [14-security](04-security/14-security.md) | Partial |
| 15 | [15-storage](05-architecture/15-storage.md) | Partial |
| 16 | [16-phone-watch-protocol](03-wear/16-phone-watch-protocol.md) | Partial |
| 17 | [17-notifications](02-phone/17-notifications.md) | Draft |
| 18 | [18-security-health](02-phone/18-security-health.md) | Draft |
| 19 | [19-compose-design-system](02-phone/19-compose-design-system.md) | Partial |
| 20 | [20-compose-navigation](02-phone/20-compose-navigation.md) | Implemented |
| 21 | [21-wear-os](03-wear/21-wear-os.md) | Reviewed |
| 22 | [22-testing](06-development/22-testing.md) | Partial |
| 23 | [23-performance](06-development/23-performance.md) | Reviewed |
| 24 | [24-accessibility](06-development/24-accessibility.md) | Reviewed |
| 25 | [25-localization](07-release/25-localization.md) | Draft |
| 26 | [26-play-store](07-release/26-play-store.md) | Draft |
| 27 | [27-open-source](06-development/27-open-source.md) | Implemented |
| 28 | [28-roadmap](08-future/28-roadmap.md) | Reviewed |
| 29 | [29-known-limitations](08-future/29-known-limitations.md) | Reviewed |
| 30 | [30-decision-log](05-architecture/30-decision-log.md) | Reviewed |
| 31 | [31-phone-home](02-phone/31-phone-home.md) | Partial |
| 32 | [32-phone-account-details](02-phone/32-phone-account-details.md) | Partial |
| 33 | [33-phone-settings](02-phone/33-phone-settings.md) | Partial |
| 34 | [34-phone-onboarding](02-phone/34-phone-onboarding.md) | Draft |
| 35 | [35-phone-permissions](02-phone/35-phone-permissions.md) | Partial |
| 36 | [36-wear-home](03-wear/36-wear-home.md) | Partial |
| 37 | [37-wear-navigation](03-wear/37-wear-navigation.md) | Draft |
| 38 | [38-wear-components](03-wear/38-wear-components.md) | Partial |
| 39 | [39-wear-sync-ui](03-wear/39-wear-sync-ui.md) | Draft |
| 40 | [40-watch-complications](03-wear/40-watch-complications.md) | Draft |
| 41 | [41-watch-battery](03-wear/41-watch-battery.md) | Draft |
| 42 | [42-watch-recovery](03-wear/42-watch-recovery.md) | Reviewed |
| 43 | [43-crypto](04-security/43-crypto.md) | Implemented |
| 44 | [44-threat-model](04-security/44-threat-model.md) | Reviewed |
| 45 | [45-audit-log](04-security/45-audit-log.md) | Draft |
| 46 | [46-migration](04-security/46-migration.md) | Partial |
| 47 | [47-module-architecture](05-architecture/47-module-architecture.md) | Implemented |
| 48 | [48-state-management](05-architecture/48-state-management.md) | Partial |
| 49 | [49-data-flow](05-architecture/49-data-flow.md) | Partial |
| 50 | [50-repository-pattern](05-architecture/50-repository-pattern.md) | Partial |
| 51 | [51-coding-guidelines](06-development/51-coding-guidelines.md) | Reviewed |
| 52 | [52-git-workflow](06-development/52-git-workflow.md) | Reviewed |
| 53 | [53-ci-cd](06-development/53-ci-cd.md) | Implemented |
| 54 | [54-testing-checklist](06-development/54-testing-checklist.md) | Reviewed |
| 55 | [55-plugin-system](08-future/55-plugin-system.md) | Draft |
| 56 | [56-desktop-app](08-future/56-desktop-app.md) | Draft |
| 57 | [57-ios](08-future/57-ios.md) | Draft |
| 58 | [58-business](08-future/58-business.md) | Draft |
| 59 | [59-brand-guidelines](01-design/59-brand-guidelines.md) | Draft |
| 60 | [60-faq](00-product/60-faq.md) | Reviewed |
| 61 | [61-competitive-analysis](00-product/61-competitive-analysis.md) | Reviewed |
| 62 | [62-design-decisions](01-design/62-design-decisions.md) | Reviewed |
| 63 | [63-feature-flags](05-architecture/63-feature-flags.md) | Draft |
| 64 | [64-diagnostics](02-phone/64-diagnostics.md) / [64-developer-mode](06-development/64-developer-mode.md) | Draft |
| 65 | [65-issuer-icon-pack](01-design/65-issuer-icon-pack.md) | Partial |
| 66 | [66-time-integrity](04-security/66-time-integrity.md) / [66-import-engine](05-architecture/66-import-engine.md) | Partial |
| 67 | [67-definition-of-done](06-development/67-definition-of-done.md) | Reviewed |
| 68 | [68-device-awareness](00-product/68-device-awareness.md) | Draft |

## Document Evolution

| Version | Count | Notes |
|---------|-------|-------|
| v1 | 30 | Flat product spec |
| v2 | 62 | Folder ecosystem + wear depth |
| v3 | **68** | Identity Security Hub, device awareness, DoD |
"""

DDD = """# Documentation-Driven Development (DDD)

## Rule

**No feature is coded until its documentation exists and is reviewed.**

Linked from [CONTRIBUTING.md](../CONTRIBUTING.md).

## Workflow

```mermaid
flowchart LR
    Idea[Idea] --> Doc[Documentation]
    Doc --> UX[UX Review]
    UX --> Arch[Architecture Review]
    Arch --> Tasks[Task Breakdown]
    Tasks --> Impl[Implementation]
    Impl --> Test[Testing]
    Test --> Release[Release]
```

## When a Doc Must Exist

- **Before PR** for any new feature, screen, or protocol change
- **Before schema migration** - update [15-storage](05-architecture/15-storage.md) and [46-migration](04-security/46-migration.md)
- **Before watch-affecting change** - update or add `03-wear/` section

## Status Labels

| Label | Meaning |
|-------|---------|
| Draft | Written, not reviewed |
| Reviewed | Approved for implementation |
| Implemented | Matches code |
| Partial | Some sections implemented |

Mark sections **Implemented / Partial / Planned** inside each doc.

## Review Checklist

- [ ] UX matches [02-design-principles](01-design/02-design-principles.md)
- [ ] Security reviewed against [44-threat-model](04-security/44-threat-model.md)
- [ ] Wear parity documented (or explicit N/A)
- [ ] Account-centric model preserved ([15-storage](05-architecture/15-storage.md))
- [ ] Noma components, not raw Material ([19-compose-design-system](02-phone/19-compose-design-system.md))

## Recommended Time Investment

| Activity | % |
|----------|---|
| Architecture + documentation | **40%** |
| UX + design | **30%** |
| Implementation | **20%** |
| Testing, polish, release | **10%** |

OTP algorithm is small; **recovery, trust, and daily UX** are what users remember.

## Accessibility in the Dev Loop

Every new screen - **before PR merge**:

- TalkBack walkthrough
- Large font (200%)
- Dark mode
- Landscape (phone)
- Round + square watch (if wear)

See [54-testing-checklist](06-development/54-testing-checklist.md).

## Definition of Done

Features complete only per [67-definition-of-done](06-development/67-definition-of-done.md).
"""

def main():
    ROOT = Path(__file__).resolve().parents[1] / "docs"
    count = 0
    for rel, body in DOCS.items():
        path = ROOT / rel
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(doc(body, rel), encoding="utf-8")
        count += 1
    (ROOT / "README.md").write_text(README, encoding="utf-8")
    (ROOT / "DDD-WORKFLOW.md").write_text(DDD, encoding="utf-8")
    count += 2
    print(f"Wrote {count} files to {ROOT}")
    print(f"DOCS entries: {len(DOCS)}")
    expected = 68
    if len(DOCS) != expected:
        print(f"WARNING: expected {expected} docs, got {len(DOCS)}")

if __name__ == "__main__":
    main()
