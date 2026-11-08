# Security Policy

## Supported versions
Only the latest release on `main` receives security fixes.

## Reporting a vulnerability
Please **do not** open a public issue for security problems.

Use GitHub's private reporting: **Security → Report a vulnerability** on
<https://github.com/ahmedfaizan931star-dev/ScanMate-AI-pro-9.3/security/advisories/new>.

Include: affected version, steps to reproduce, impact, and (if possible) a suggested fix.
You can expect an acknowledgement within a few days; please allow reasonable time for a fix
before public disclosure.

## Scope
In scope: vault encryption, biometric flow, FileProvider sharing, PDF password protection,
Gemini key handling, network security configuration.
Out of scope: issues requiring a rooted/compromised device, or in third-party services.

## Security design summary
- Vault: AES-256-GCM, Android Keystore (StrongBox attempted), biometric-gated
- `FLAG_SECURE` on vault/settings screens
- No hardcoded API keys; the optional Gemini key is supplied by the user
- Release builds do not log sensitive data (`SafeLogger` is debug-only)
- No cleartext traffic; explicit network security config
