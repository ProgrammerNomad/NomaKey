> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 09 - QR Scanner

**Screen spec:** [screens/screen-scanner.md](screens/screen-scanner.md) · [screens/screen-scanner-preview.md](screens/screen-scanner-preview.md)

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
