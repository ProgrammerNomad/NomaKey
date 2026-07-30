> Status: Draft
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 25 - Localization

## Target Languages (V1+)

English (default), Hindi, Spanish, German, French, Japanese, Arabic

## RTL

Arabic requires RTL layout mirroring - test all screens.

## OTP Display

OTP digits remain LTR even in RTL locales.

## Strings

All user-visible text in `strings.xml` - **Partial** (some hardcoded in Compose).

## Plurals

Account count, import summary use `plurals` resources.

## Wear

Same string keys where possible; shorter variants for watch.

**Status: Draft** - English only today.
