# Security Policy

## Supported Versions

| Version | Supported          |
| ------- | -------------------- |
| 1.0.x   | :white_check_mark:   |

## Reporting a Vulnerability

Please report security vulnerabilities privately by opening a GitHub Security Advisory or emailing the maintainers.

Do not disclose OTP/crypto issues publicly before a fix is available.

## Scope

- OTP generation correctness (TOTP/HOTP)
- Encrypted local storage (`EncryptedSharedPreferences` + Android Keystore)
- App lock, screenshot blocking, clipboard handling
- Wear OS sync payload handling

Out of scope: third-party services, device compromise/rooting, Google Backup infrastructure.
