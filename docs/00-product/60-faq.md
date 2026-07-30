> Status: Reviewed
> Implementation: See sections (Implemented / Partial / Planned)
> Last aligned with code: v1.0.0

---

# 60 - FAQ

## Why no custom cloud?

Secrets never leave devices except encrypted Android Backup or user-initiated export. Custom cloud increases attack surface and privacy risk.

## Why Google Backup?

OS-managed, encrypted, tied to user's Google account. No NomaKey servers to breach. See [12-backup-system](../04-security/12-backup-system.md).

## Why no iPhone?

V1 focuses Android + Wear OS. See [57-ios](../08-future/57-ios.md).

## Why no SMS OTP?

SMS is interceptable; out of scope by design.

## Is the watch just a remote display?

**No.** After one-time sync, the watch generates OTPs locally. See [21-wear-os](../03-wear/21-wear-os.md).

## Can I use NomaKey without a watch?

Yes. Phone is fully functional alone.

## What if I lose my phone?

Restore via Google Backup on new device, or encrypted export if created beforehand.

## What formats can I import?

Google Authenticator migration URIs, Aegis JSON, standard otpauth URIs. See [10-import-system](../02-phone/10-import-system.md).

## Is NomaKey open source?

Yes - MIT license. See [27-open-source](../06-development/27-open-source.md).
