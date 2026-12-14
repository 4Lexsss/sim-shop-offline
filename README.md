# sim-shop-offline

Works with no signal at the agent phone and syncs decision results to your server whenever a connection appears.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Sync Gradle in Android Studio (JDK 17).
- **Device:** Deploy to a phone, not an emulator.
- **Try it:** Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Questions

### Does the agent see the stored photo?

No need to. The app shows pass or fail and keeps the images in private storage.

### What if the same row is posted twice?

It can happen. Every row has a stable id, so de-duplicate on the server.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Only the sync step talks to a server.

### Is this production ready?

Usable as a starting point; not hardened for production.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Outbox.kt`
- `Policy.kt`
- `SyncWorker.kt`
- `Ui.kt`

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
