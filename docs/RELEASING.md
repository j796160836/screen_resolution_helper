# Releasing

Releases are built and signed by `.github/workflows/release.yml` when a GitHub Release is **published**. The workflow attaches `screen-density-helper-<version>.apk` (the tag without its leading `v`) and a matching `.sha256` checksum file to that release.

## One-time setup

Add these repository secrets under **Settings → Secrets and variables → Actions**.

| Secret | Value |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | Base64-encoded keystore, e.g. `base64 -i release.jks \| pbcopy` (no extra whitespace or newlines) |
| `ANDROID_KEYSTORE_PASSWORD` | Keystore password |
| `ANDROID_KEY_ALIAS` | Key alias, exactly as `keytool -list -keystore release.jks` shows it (case-sensitive) |
| `ANDROID_KEY_PASSWORD` | Password of that key (may differ from the keystore password) |

Always sign updates with the same key, or devices will refuse to upgrade.

## Cutting a release

1. Bump `versionCode` and `versionName` in `app/build.gradle.kts`. `versionName` follows semver, e.g. `0.0.1-beta1`.
2. Commit and push to `main`.
3. Publish the release:

   ```
   gh release create v0.0.1.beta1 --target main --prerelease --title "v0.0.1.beta1" --generate-notes
   ```

   Drop `--prerelease` for a stable release.
4. Watch the **Build Android release** run in the Actions tab. When it finishes, the APK and its `.sha256` appear in the release assets.

## Notes

- The workflow runs from the workflow file **at the tag's commit**. If you fix the workflow after publishing, re-running the job is not enough. Delete the release and tag (`gh release delete <tag> --cleanup-tag -y`), then create the release again on the fixed commit.
- If only a secret was wrong, fix it and run `gh run rerun <run-id> --failed`. The release does not need to be recreated.
- The workflow installs the SDK with `$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager`. `sdkmanager` is not on `PATH` on the runner.

## Troubleshooting

| Symptom | Cause |
| --- | --- |
| `sdkmanager: command not found` | Using bare `sdkmanager`; use the full path above |
| `entry "..." does not contain a key` | `ANDROID_KEY_ALIAS` does not match the keystore |
| `Set ANDROID_...` error | A secret is missing or empty |
| `Keystore was tampered with` / wrong password | `ANDROID_KEYSTORE_PASSWORD` or `ANDROID_KEYSTORE_BASE64` is wrong |
