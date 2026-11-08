# Repo cleanup checklist (delete this file after doing it)

Do these in the repo, then commit:

```bash
git rm ScanMate-AI-Pro-v1.6.3-safe-gemini-edge-merge-source.zip
git rm ScanMate-v1.6.3-compile-fix-files.zip
git rm apply_scanmate_v163_compile_fix.sh README_FIX_LOCATIONS.txt
git rm PRIVACY_NOTICE.md            # replaced by PRIVACY.md
git rm app/src/build.gradle.kts     # stray duplicate of app/build.gradle.kts (files differ!)
```

Then make versions consistent (currently they disagree):
- `gradle.properties`: VERSION_NAME=1.5.0, VERSION_CODE=5
- `app/build.gradle.kts` default: 1.6.0 / 6
- `metadata.json`: 1.6.0
- CHANGELOG mentions 1.6.3
Pick one (e.g. 1.6.3 / code 7) and set it in all of them.

Also: make sure no keystore, passwords or real API keys were ever committed (`git log -p | grep -i password`). If any were, rotate them.
