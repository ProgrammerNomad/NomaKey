# Contributing to NomaKey

Thank you for your interest in contributing!

## Development Setup

1. Install Android Studio (Hedgehog or newer) and JDK 17
2. Copy `local.properties.example` to `local.properties` and set `sdk.dir`
3. Open the project in Android Studio or run `./gradlew assembleDebug`

## Code Style

- Kotlin official style (`kotlin.code.style=official`)
- Run `./gradlew detekt` before submitting
- Keep changes focused and match existing module structure

## Pull Requests

1. Fork the repository and create a feature branch
2. Add tests for core/crypto/OTP changes
3. Ensure `./gradlew test lint assembleDebug` passes
4. Describe security impact for any crypto or storage changes

## Modules

- `:core` - OTP, crypto, models (no UI)
- `:phone` - Android phone app
- `:watch` - Wear OS companion

## License

By contributing, you agree that your contributions will be licensed under the MIT License.
