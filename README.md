# Karunada-Vanya

**Tagline:** Protect Wildlife, Protect Villages

Kotlin · Jetpack Compose · MVVM · Hilt · Room · Firebase (Auth, Firestore, Storage) · Gemini GenAI · Material 3

## Features (overview)

- Splash with **MotionLayout** (`res/layout/motion_splash.xml` + `res/xml/splash_scene.xml`) and **Lottie** (`assets/lottie/karunada_splash.json`), auto-continue after ~3 seconds.
- Home dashboard with glass-style cards and forest gradient theme.
- **Wildlife Wiki** fully offline after first asset seed from `assets/wildlife.json` into Room; Coil caches remote artwork on disk.
- **Movement alerts** via Firestore realtime listeners, 6-hour TTL enforced in the client repository, optional image upload to Firebase Storage, Room cache for recent alerts.
- Co-existence guides with **TextToSpeech**, forest sounds (**MediaPlayer** — add MP3s under `res/raw/` per `res/raw/sounds_readme.txt`), emergency dialer list, reserve highlights, quiz, GenAI hub (Gemini), Kannada/English toggle via AppCompat locales.

## Requirements

- Android Studio Ladybug+ recommended (AGP **8.7.2**, Gradle **8.9**, Kotlin **2.0.21**, compile/target SDK **35**, min SDK **24**).

## Configure Firebase

1. Create a Firebase project and register an Android app with package **`com.karunada.vanya`**.
2. Download **`google-services.json`** and replace `app/google-services.json`.
3. Deploy security rules from `firebase/firestore.rules` and `firebase/storage.rules` using the Firebase CLI or console.
4. Enable **Anonymous** authentication and **Firestore**, **Storage**.

## Configure Gemini (GenAI)

Add to **`local.properties`** (do not commit secrets):

```properties
GEMINI_API_KEY=YOUR_KEY_HERE
```

The build exposes this as `BuildConfig.GEMINI_API_KEY` for `AiRepositoryImpl`.

## Configure alerts TTL server-side (recommended)

Client code filters alerts older than six hours. For automatic deletion in Firestore, add a scheduled Cloud Function or TTL policy that deletes expired `alerts` documents—see Firebase docs for TTL fields.

## Audio clips

Place short, royalty-free MP3 files named `elephant`, `tiger`, `peacock`, `hornbill`, `rainforest` in `app/src/main/res/raw/` (without extensions). Until then, the Forest Sounds screen surfaces a helpful hint.

## Daily notifications

WorkManager + notification channel scaffolding can be added using `Daily wildlife facts` string id — hook your scheduler to local facts or a remote CMS.

## Module layout

- `data/` — repositories, Room, Firestore mappers, Retrofit Gemini client.
- `domain/` — models + repository interfaces.
- `presentation/` — Compose UI, ViewModels, navigation, theme.
- `di/` — Hilt modules.
- `utils/` — validation helpers.

## Build

Open the project in Android Studio and **Sync Gradle**, then **Run** on a device or emulator with Google Play services for Maps/location-dependent flows.

If Gradle wrapper scripts are missing locally, generate them with Android Studio or run:

```bash
gradle wrapper --gradle-version 8.9
```

---

Built for Karnataka forest-border communities — educate, alert, and coexist safely.
