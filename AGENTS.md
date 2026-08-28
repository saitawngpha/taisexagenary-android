# AGENTS.md — TaiSexagenary (Android)

Kotlin/Compose port of the iOS `TaiSexagenary` app. Computes the Tai **sexagenary
(60-year) cycle** (`mae` stem × `luk` branch) across China, Ahom, Thailand, Laos, Tai Dam.

- **Package/appId:** `com.saitawngpha.taisexagenary` · **minSdk 24 / target 36** · AGP 8.9.1,
  Kotlin 2.0.21, Gradle 8.11.1.
- **Stack (per `../SKILL_android.md`):** Compose, MVVM + Clean Architecture, **Koin** DI,
  **Voyager** (Navigator + ScreenModel), **StateFlow**, **DataStore**. No Retrofit/Room — the
  app is pure on-device math with a single persisted setting, so there is no network or DB layer.

## Layout

```
core/            IntMath (mod/floorDiv), theme/ (AppTheme tokens, cardSurface)
domain/model/    WuXing, Polarity, HeavenlyStem, EarthlyBranch, CalendarSystem,
                 Tradition, SexagenaryTerm (+ ext), SexagenaryYear (+ Sok), SexagenaryDay
domain/calendar/ Sakkaraj, MyanmarCalendar, ShanDate, LakNi, LakJeng   (ports of the .py/.swift)
data/            SettingsRepository (DataStore; exposes StateFlow<CalendarSystem>)
di/              AppModule (single Koin module)
presentation/    components/ (TermHeroCard, ReportCard, DatePickerCard, NumberStepper,
                 SegmentedControl, Cards, ScreenContainer) + one folder per screen
                 (year, day, newyear, lakni, lakjeng, sakkaraj, cycle, reference, about),
                 each a Voyager Screen + (where stateful) a ScreenModel
navigation/      Destination (enum → Voyager Screen), AppShell (ModalNavigationDrawer +
                 Navigator), SideMenu
App.kt, MainActivity.kt
```

## Navigation

`AppShell` hosts a single Voyager `Navigator`; the Material3 `ModalNavigationDrawer`
(`SideMenu`) swaps the content screen via `navigator.replaceAll(dest.screen())`. Default screen
is `TAI_NEW_YEAR`. Screens obtain models with `koinScreenModel<T>()` and collect with
`collectAsState()`.

## The math (single source of truth)

Anchored to **4 CE = kap-chai (甲子)**. `SexagenaryYear`/`SexagenaryDay` mirror the iOS models;
`Sakkaraj`/`MyanmarCalendar`/`ShanDate`/`LakNi`/`LakJeng` are faithful ports. Use
`Int.mod`/`Int.floorDiv` (core) never bare `%`/`/` so negative operands match the Python
reference; for the one truncated-remainder in `Sakkaraj.excessDays` use Double `%`.

`CalendarMathTest` locks the port to the iOS-verified anchors (2026 → rai-sanga 43/60;
2026-08-23 → kat-sai 6/60, JDN 2461276; Lak-Ni Me-Pi 54/60 Khutchi; Lak Jeng T=2115 → A
772166 Tao-Si; Sakkaraj CS 1388 h₀ 506980 avoman 602; Tai year 2120 began 20 Nov 2025, big
watat 385). One drift there means the whole cycle is off — fix the model, not the test.

## Gotchas

- **DatePicker inside a `verticalScroll`**: give it a bounded height (`Modifier.height(472.dp)`)
  **and** an opaque `containerColor` — otherwise the year-picker overlay expands to infinity and
  draws on top of the month grid. Both are set in `DatePickerCard`.
- **No Swift argument labels** — Kotlin functions kept the label word as the actual parameter
  name (`displayYear(fromGregorian: Int)`) so call sites read the same.
- **Weekday index**: `LakNi.weekdays` is Sun..Sat; map `java.time` with `dayOfWeek.value % 7`.
- **Settings propagation**: the Buddhist/Gregorian toggle flows through the shared
  `SettingsRepository` StateFlow and changes only *display* — never the cyclic term (years always
  compute on `LocalDate.now().year`, a true Gregorian year).
- **Launcher icon** is a vector drawable (no adaptive `mipmap-anydpi-v26`) so it resolves on
  API 24–25 without density PNGs.

## Not yet ported

The three bundled research `.md` documents (and the in-app markdown reader) from iOS. About
links to the open-source `lakni-calendar` repo instead. Add a block-level Compose markdown
renderer if these are needed.

## Build

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleRelease   # R8 minify + resource shrink; builds clean
```
Verified on a Pixel 7 Pro API 35 emulator: all screens render, no crashes, math matches iOS.
