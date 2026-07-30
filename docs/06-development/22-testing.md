> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 22 - Testing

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
