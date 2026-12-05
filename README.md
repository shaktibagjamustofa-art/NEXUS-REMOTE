# NEXUS REMOTE — Android starter project

This is a **two-APK Android Studio starter project**:
- `controller`: dashboard / pairing client
- `monitor`: companion device app

## Important status
This is source code scaffolding, **not compiled APK files**. It provides the two app modules and neon-blue UI shells. A production remote-monitoring system still needs a trusted backend, authenticated pairing, device registration, secure transport, and device-side consent flows.

## Safety and Android platform limits
The design is for devices owned by the user or used with the device owner's informed consent.
- Location, contacts, and selected files must be granted/selected on the monitored phone.
- Camera and microphone access must be initiated visibly by the monitored user, with clear in-app status and Android privacy indicators.
- SMS and call-log access are restricted by Android and Google Play policy. Do not assume these permissions can be approved for a general-purpose monitoring app.
- No hidden recording, stealth mode, password collection, or bypassing Android permission prompts is implemented.

## Build
1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Allow Gradle sync.
4. Select `controller` or `monitor` in the run configuration.
5. Build > Build Bundle(s) / APK(s) > Build APK(s).

## Backend still required
The pairing screen is a UI prototype. Before real cross-device connectivity, configure a backend (for example Firebase Authentication + Firestore + a secure relay/service) and implement:
- Google Sign-In using the supported Credential Manager flow
- short-lived pairing codes / QR payloads with expiry and one-time use
- explicit approval on the monitor device
- per-feature consent and revocation
- authenticated, encrypted transport and audit logs

Never put a Gmail password in the app. Use Google's official sign-in flow.

## Build APKs from a phone using GitHub Actions
This project includes `.github/workflows/build-apks.yml`. From a phone:
1. Create/sign in to a GitHub account and create a new **private** repository.
2. Upload the contents of this ZIP into the repository (not the ZIP as a single file).
3. Open the repository's **Actions** tab and run **Build NEXUS REMOTE APKs** (or push to `main`).
4. When the run finishes, open it and download the `nexus-remote-debug-apks` artifact.
5. Extract the artifact; it contains separate controller and monitor debug APKs.

These are debug-signed prototype APKs, not production releases. The workflow builds the current UI prototype only; it does not create backend connectivity or enable the listed device data features. Production release signing and backend integration remain separate work.
