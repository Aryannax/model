# Project Status — AI Learning Platform

**Last updated:** 2026-11-26 (Phase 1 complete)
**Current phase:** Phase 1 — Android Application Foundation ✅ (offline validation complete; build attempted, network-blocked in sandbox)
**Next phase:** Phase 2 — Authentication & User Management (not started)

---

## Phase ledger

| Phase | Scope | Status |
|---|---|---|
| **Phase 1** | Android app foundation: project setup, navigation shell, Room v1, Firebase/Retrofit prep, theming, placeholders | ✅ **Done** — code + docs complete; all offline validations passed; `assembleDebug`/`testDebugUnitTest` attempted and failed *only* on sandbox network blocks (see `PHASE_01_FOUNDATION.md` §9) |
| Phase 2 | Authentication (Credential Manager + Firebase Auth), profile, admin scaffolding | ⬜ Not started |
| Phase 3 | Learning system (subjects → chapters → topics, resources, quizzes) | ⬜ Not started |
| Phase 4 | Flashcards, learning analytics, progress | ⬜ Not started |
| Phase 5 | AI tutor chat + AI learning assistant via Node.js proxy | ⬜ Not started |
| Phase 6 | Polish, hardening, release prep | ⬜ Not started |

> Phase numbering follows `PHASE_01_FOUNDATION.md` §2 of this repository's plan. Update this
> ledger at the end of every phase.

---

## Repository layout

| Path | Purpose |
|---|---|
| `README.md` | Original repository readme (untouched) |
| `project-docs/PHASE_01_FOUNDATION.md` | Full Phase 1 report: audit, stack, deviations, schema, build results |
| `project-docs/PROJECT_STATUS.md` | This file |
| `AiLearningPlatform-Android/` | Android project (self-contained Gradle build) |

**Branch:** `arena/cd108af7-model` (Arena session branch; deviation from the brief's
`feature/phase-1-foundation` documented in `PHASE_01_FOUNDATION.md` §3).

---

## Build & run quick start (on a normal machine)

```bash
cd AiLearningPlatform-Android
# 1. Android SDK: create local.properties with sdk.dir=/path/to/Android/Sdk
# 2. (Optional) AI proxy URL: ai.proxy.base.url=http://<host>:3000/  in local.properties
# 3. (Optional) Firebase: app/google-services.json  (gitignored)
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

Requires: JDK 17+, Android SDK (compileSdk 34), internet access to Google Maven +
`services.gradle.org` (first wrapper run).

---

## Current state details

- **App name:** AI Learning Platform · **package:** `com.aryannax.ailearn`
- **Navigation:** single activity; splash → login (root after splash pops itself); 5 bottom tabs
  (Dashboard/Learn/Flashcards/Tutor/Profile); admin screens behind Profile; every non-tab screen
  shows an Up arrow when there is somewhere to go up to.
- **Room v1:** 17 entities / 17 DAOs / 65 queries validated; schema export → `app/schemas/`
  (populated on first successful build).
- **Placeholders:** all future functionality is labelled with its target phase; no fake buttons.
  Login has one clearly-labelled Phase-1 preview route to the Dashboard.
- **Secrets:** none in the repo (scan clean). `local.properties`, `google-services.json`,
  keystores, `.env` are gitignored and absent.

---

## Open items / blockers

| Item | Impact | Owner / next step |
|---|---|---|
| Sandbox cannot reach `services.gradle.org`, Google Maven, Maven Central | Build/test cannot run **in this sandbox only** | Run `./gradlew assembleDebug testDebugUnitTest` on a networked machine; no code changes expected |
| `app/schemas/` empty until first build | None (generated artifact) | Automatic on first build |
| `google-services.json` absent | App runs without Firebase (by design) | Add file when Firebase project exists (Phase 2) |
| MPAndroidChart declared but unused | None | Used in Phase 4 analytics |
