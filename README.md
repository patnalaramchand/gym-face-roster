# Members and faces: enrol and identify

Keeps a small on-device gallery of members: enrol someone once, then ask who is this for any photo.

## If it doesn't work

| Symptom | Likely cause |
|---|---|
| "no licence" in logcat | `face.license` is missing from `local.properties` |
| Build cannot find the SDK classes | the aar is not in `app/libs/` |
| Everything is rejected as not live | testing on an emulator or a photo of a screen; use a real phone and a real face |
| Slow or frozen UI | an engine call is running on the main thread; use `FaceEngine.worker` |
| Right person keeps failing | lighting, or an enrolment photo that is old or blurry. Lighting swings a lot between early morning and evening, so enrol members under both if you can. |

## Setup

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Deploy to a phone, not an emulator.
5. Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Notes

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
