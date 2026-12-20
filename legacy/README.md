# Kitchord Legacy (Android 4.4)

Standalone API 19 playback module, isolated from the modern Compose application.

## Current scope
- Android 4.4 / API 19 minimum.
- Basic direct-URL audio streaming with the platform MediaPlayer.
- A small Java/Views interface with no AndroidX runtime dependency.

## Important limitations
This first scaffold is **not** a YouTube Music client yet. It does not resolve YouTube Music pages into playable audio URLs, authenticate accounts, download tracks, or provide a managed offline library. Those require a compatible source/extractor and careful testing against Android 4.4's older TLS/network stack. Offline playback/library support is the next implementation stage.

Build with a recent Android SDK and Java 17:
`./gradlew :legacy:assembleDebug`

The app's runtime minimum is API 19; build tooling itself runs on the development computer, not on the phone.
