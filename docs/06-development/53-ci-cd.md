> Status: Implemented
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 53 - CI/CD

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
