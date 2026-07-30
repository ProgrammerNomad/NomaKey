> Status: Partial
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 49 - Data Flow

## Add Account (QR)

```text
QR frame → QrScanner → OtpAuthParser → AccountValidation
  → AddAccountViewModel → AccountRepository → SecretEncryption
  → KeystoreStorage → UI update → WatchSyncManager.push()
```

## Generate OTP (Home)

```text
AccountListViewModel → Repository.getAll() → TotpGenerator.generate()
  → UI displays code + countdown (recompose each second)
```

## Export

```text
Settings → BackupManager → SecretEncryption.exportAccountsJson()
  → Share intent (user picks destination)
```

## Watch Sync

```text
Phone: WatchSyncManager → encrypt JSON → MessageClient.send()
Watch: WatchSyncService → decrypt → local SecretEncryption.save()
```

## Import

See [66-import-engine](66-import-engine.md).
