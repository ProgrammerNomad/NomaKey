> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 18 - Security Health Dashboard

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
