# NomaKey Documentation

Identity Security Hub specification for Android phone + Wear OS - **v4: ~104 files** at 1Password/Bitwarden depth.

## Process

- [Documentation-Driven Development (DDD)](DDD-WORKFLOW.md) - **Docs → Compose → Test**
- [Definition of Done](06-development/67-definition-of-done.md)
- [Changelog format](CHANGELOG-FORMAT.md)

## Flagship Differentiator

- [68 - Device Awareness](00-product/68-device-awareness.md)

## Reading Order

| Audience | Path |
|----------|------|
| New developer | README → [01](00-product/01-project-overview.md) → [03](00-product/03-user-flows.md) → [47](05-architecture/47-module-architecture.md) → [14](04-security/14-security.md) → [13](03-wear/13-watch-sync.md) → [36](03-wear/36-wear-home.md) |
| **Design implementer** | [05](01-design/05-design-system.md) → [06-components](01-design/06-components.md) → [69-motion](01-design/69-motion-system.md) → [screens/](02-phone/screens/) → Compose (see DDD) |
| Phone UI | [02](01-design/02-design-principles.md) → [31](02-phone/31-phone-home.md) → [screen-home](02-phone/screens/screen-home.md) → [32](02-phone/32-phone-account-details.md) |
| Wear UI | [21](03-wear/21-wear-os.md) → [73-wear-theme](03-wear/73-wear-theme.md) → [36](03-wear/36-wear-home.md) → [74-wear-motion](03-wear/74-wear-motion.md) |
| Security | [44](04-security/44-threat-model.md) → [43](04-security/43-crypto.md) → [adr/](05-architecture/adr/) |
| Shipping | [53](06-development/53-ci-cd.md) → [54](06-development/54-testing-checklist.md) → [26](07-release/26-play-store.md) |

## Folder Index

| Folder | Contents |
|--------|----------|
| [00-product/](00-product/) | 01, 03, 60, 61, 68 |
| [01-design/](01-design/) | 02, 04–06, 59, 62, 65, **69–72**, [components/](01-design/components/) |
| [02-phone/](02-phone/) | 07–11, 17–20, 31–35, 64, **[screens/](02-phone/screens/)** |
| [03-wear/](03-wear/) | 13, 16, 21, 36–42, **73–74** |
| [04-security/](04-security/) | 12, 14, 43–46, 66 |
| [05-architecture/](05-architecture/) | 15, 30, 47–50, 63, 66, **[adr/](05-architecture/adr/)** |
| [06-development/](06-development/) | 22–24, 27, 51–54, 64, 67 |
| [07-release/](07-release/) | 25, 26 |
| [08-future/](08-future/) | 28, 29, 55–58, **75–78** |

## Screen Specs (`02-phone/screens/`)

| Screen | Spec |
|--------|------|
| Home | [screen-home.md](02-phone/screens/screen-home.md) |
| Scanner | [screen-scanner.md](02-phone/screens/screen-scanner.md) |
| Scanner preview | [screen-scanner-preview.md](02-phone/screens/screen-scanner-preview.md) |
| Manual entry | [screen-manual-entry.md](02-phone/screens/screen-manual-entry.md) |
| Add account | [screen-add-account.md](02-phone/screens/screen-add-account.md) |
| Import preview / summary | [preview](02-phone/screens/screen-import-preview.md) · [summary](02-phone/screens/screen-import-summary.md) |
| Export | [selection](02-phone/screens/screen-export-selection.md) · [QR](02-phone/screens/screen-export-qr.md) |
| Backup & restore | [screen-backup-restore.md](02-phone/screens/screen-backup-restore.md) |
| Devices | [screen-devices.md](02-phone/screens/screen-devices.md) |
| Security health | [screen-security-health.md](02-phone/screens/screen-security-health.md) |
| Settings | [screen-settings.md](02-phone/screens/screen-settings.md) |
| About & diagnostics | [screen-about-diagnostics.md](02-phone/screens/screen-about-diagnostics.md) |
| Lock | [screen-lock.md](02-phone/screens/screen-lock.md) |

## Status Matrix (Docs 01–78)

| # | Document | Status |
|---|----------|--------|
| 01 | [01-project-overview](00-product/01-project-overview.md) | Reviewed |
| 02 | [02-design-principles](01-design/02-design-principles.md) | Reviewed |
| 03 | [03-user-flows](00-product/03-user-flows.md) | Reviewed |
| 04 | [04-information-architecture](01-design/04-information-architecture.md) | Reviewed |
| 05 | [05-design-system](01-design/05-design-system.md) | Reviewed |
| 06 | [06-components (index)](01-design/06-components.md) | Reviewed |
| 07 | [07-home-screen](02-phone/07-home-screen.md) | Implemented |
| 08 | [08-account-management](02-phone/08-account-management.md) | Partial |
| 09 | [09-qr-scanner](02-phone/09-qr-scanner.md) | Implemented |
| 10 | [10-import-system](02-phone/10-import-system.md) | Implemented |
| 11 | [11-export-system](02-phone/11-export-system.md) | Implemented |
| 12 | [12-backup-system](04-security/12-backup-system.md) | Partial |
| 13 | [13-watch-sync](03-wear/13-watch-sync.md) | Partial |
| 14 | [14-security](04-security/14-security.md) | Partial |
| 15 | [15-storage](05-architecture/15-storage.md) | Partial |
| 16 | [16-phone-watch-protocol](03-wear/16-phone-watch-protocol.md) | Partial |
| 17 | [17-notifications](02-phone/17-notifications.md) | Draft |
| 18 | [18-security-health](02-phone/18-security-health.md) | Implemented |
| 19 | [19-compose-design-system](02-phone/19-compose-design-system.md) | Implemented |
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
| 30 | [30-decision-log (index)](05-architecture/30-decision-log.md) | Reviewed |
| 31 | [31-phone-home](02-phone/31-phone-home.md) | Implemented |
| 32 | [32-phone-account-details](02-phone/32-phone-account-details.md) | Implemented |
| 33 | [33-phone-settings](02-phone/33-phone-settings.md) | Implemented |
| 34 | [34-phone-onboarding](02-phone/34-phone-onboarding.md) | Implemented |
| 35 | [35-phone-permissions](02-phone/35-phone-permissions.md) | Partial |
| 36 | [36-wear-home](03-wear/36-wear-home.md) | Implemented |
| 37 | [37-wear-navigation](03-wear/37-wear-navigation.md) | Draft |
| 38 | [38-wear-components](03-wear/38-wear-components.md) | Implemented |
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
| 68 | [68-device-awareness](00-product/68-device-awareness.md) | Implemented |
| 69 | [69-motion-system](01-design/69-motion-system.md) | Reviewed |
| 70 | [70-illustrations](01-design/70-illustrations.md) | Reviewed |
| 71 | [71-haptics](01-design/71-haptics.md) | Reviewed |
| 72 | [72-sound-guidelines](01-design/72-sound-guidelines.md) | Reviewed |
| 73 | [73-wear-theme](03-wear/73-wear-theme.md) | Reviewed |
| 74 | [74-wear-motion](03-wear/74-wear-motion.md) | Reviewed |
| 75 | [75-widgets](08-future/75-widgets.md) | Draft |
| 76 | [76-setup-wizard](08-future/76-setup-wizard.md) | Draft (V2+) |
| 77 | [77-maintenance-system](08-future/77-maintenance-system.md) | Draft (V2+) |
| 78 | [78-account-enhancements](08-future/78-account-enhancements.md) | Draft (V2+) |

## Document Evolution

| Version | Count | Notes |
|---------|-------|-------|
| v1 | 30 | Flat product spec |
| v2 | 62 | Folder ecosystem + wear depth |
| v3 | 68 | Identity Security Hub, device awareness, DoD |
| v4 | **~104** | Screen specs, component catalog, motion/haptics, ADR folder, V2+ specs |
