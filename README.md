# BONA Cloud

BONA Cloud is an Android companion starter for the BONA ecosystem.

## Current starter features
- Dark BONA-branded Android interface.
- User-initiated Android MediaProjection consent flow.
- Foreground screen-capture service with a persistent notification.
- Stop screen capture from the app.
- GitHub Actions workflow that builds a debug APK.

## Important status
This starter captures screen frames locally and immediately closes them. It does not yet send screenshots to an AI provider, connect to BONA HUB, or provide remote touch control. Those require a secure relay, explicit pairing, and a separately reviewed interaction design. No API keys belong in the public repository.

## Build
Push to the main branch or run the Build BONA Cloud Android workflow manually from the Actions tab. Download the BONA-Cloud-debug-apk artifact from the completed workflow run.
