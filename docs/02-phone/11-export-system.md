> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 11 - Export System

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
