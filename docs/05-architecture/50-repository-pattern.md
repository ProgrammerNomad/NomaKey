> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 50 - Repository Pattern

## Interface

```kotlin
interface AccountRepository {
    fun getAll(): List<Account>
    fun getById(id: String): Account?
    fun save(account: Account)
    fun delete(id: String)
}
```

Code: `AccountRepository.kt` - **Implemented**

## Implementation

Delegates to `SecretEncryption` - **Partial** (no Room yet).

## Use Cases (Planned)

| UseCase | Responsibility |
|---------|----------------|
| AddAccountUseCase | Validate + save + sync |
| ExportAccountsUseCase | Auth gate + export |
| SyncToWatchUseCase | Encrypt + send |
| DeleteAccountUseCase | Delete + undo buffer |

## Testing

- Fake repository for ViewModel tests - **Planned**
- In-memory fake keystore exists: `FakeKeystoreManager.kt`

## Rules

- UI never calls `SecretEncryption` directly
- Repository returns domain models only
