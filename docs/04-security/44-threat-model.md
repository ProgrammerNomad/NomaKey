> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 44 - Threat Model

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
