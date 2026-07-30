> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 35 - Phone Permissions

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
