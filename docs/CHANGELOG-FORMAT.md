# Changelog Format

NomaKey follows [Keep a Changelog](https://keepachangelog.com/) in the root [`CHANGELOG.md`](../CHANGELOG.md).

## Version Sections

```markdown
## [X.Y.Z] - YYYY-MM-DD

### Added
### Changed
### Fixed
### Security
### Deprecated
### Removed
### Documentation
```

## Documentation Changes

Log spec updates under `### Documentation`:

```markdown
### Documentation
- Added screen spec: Home ([02-phone/screens/screen-home.md](02-phone/screens/screen-home.md))
- Split ADR-001 into adr/ folder
```

## Semantic Versioning

- **MAJOR:** Breaking backup format, schema migration requiring user action
- **MINOR:** New features, new screens
- **PATCH:** Bug fixes, copy changes

## Release Process

1. Update `CHANGELOG.md` before tagging
2. Reference issue/PR numbers when applicable
3. Link to updated docs if behavior changed

See [52-git-workflow.md](06-development/52-git-workflow.md).
