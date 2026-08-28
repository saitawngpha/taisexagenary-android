# TaiSexagenary (Android)

A Kotlin / Jetpack Compose port of the iOS **Tai sexagenary (60-year) cycle** app —
the *mae* × *luk* "formula" that names each year with a **mother** (one of 10 Heavenly
Stems) and a **child** (one of 12 zodiac animals), shown across five cultures: **China,
Ahom (India), Thailand, Laos, and Tai Dam (Vietnam)**.

> 2026 = **rai-sanga** — the *Fire Horse* (丙午), the 43rd of 60.

Built to the [Android Kotlin Enterprise skill](../SKILL_android.md): MVVM + Clean
Architecture, **Koin** DI, **Voyager** navigation + ScreenModels, **StateFlow**, and
**DataStore** for the one persisted setting. No networking or database — the whole app is
pure on-device calendar math — so Retrofit/Room are intentionally not used.

## Screens (side-menu navigation)

| Section | Screen | What you get |
|---|---|---|
| Lookups | **Tai New Year** | The *lunar* Tai year (Lun Ceng waxing 1, ~Nov–Dec — **not** Songkran); today's Tai year/month in Shan script, CS year type, and the Gregorian dates each Tai year begins/ends. |
| Lookups | **Tai Year** | Pick any year → hero card (Tai name, element-animal, stem/branch glyphs, 60-position) + an expandable row per tradition. |
| Lookups | **Tai Day** | Pick any date → the *continuous* day cycle (never resets at new year). |
| Tai methods | **Lak-Ni** | Tai Ahom converter: Me-Pi folk year, structural year, Sakkaraj era, the 60-day cycle, and a Meeus lunar phase (Assam-time option). |
| Tai methods | **Lak Jeng** | Shan Sūrya-Siddhānta *ahargaṇa*, step by step, plus a date mode via the Gregorian bridge. |
| Tai methods | **Sakkaraj** | Chula Sakarat era engine: CS/BE/Śaka/Anjana, Thingyan + *watat* type, Thai *avoman*/*kammacabala*. |
| Learn | **The 60 Cycle** | All 60 terms as an element-tinted grid, auto-centered on the current year. |
| Learn | **Reference** | The 10 *mae* stems and 12 *luk* animals with romanization, Chinese + pinyin, element/animal. |
| Learn | **About** | Gregorian/Buddhist calendar toggle (display only), the cycle explained, the formula, and a link to the source repo. |

## The math

Anchored to **4 CE = kap-chai (甲子)**. For a Gregorian year `Y`:
`stem = (Y−4) mod 10`, `branch = (Y−4) mod 12`, `cyclePosition = (Y−4) mod 60`.
The **day** uses a continuous count from the Julian Day Number (`+9 / +1 / +49`).

Years always compute on a true Gregorian year; the Buddhist toggle in About only changes
how a year is *displayed* (BE = CE + 543), never which term you land on.

## Build

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest   # verifies the ported math against known anchors
```

Requires an Android SDK (`local.properties` → `sdk.dir`). Debug and Release both build clean.
