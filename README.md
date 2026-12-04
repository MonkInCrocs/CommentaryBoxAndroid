# CommentaryBox Android

**CommentaryBox** (`com.commentarybox.official`) is a native Android cricket companion app built with **Kotlin** and **Jetpack Compose**. It delivers live, upcoming, and completed match coverage, tournament standings, ICC-style team rankings, team and player profiles, cricket rules/venues/facts insights, interactive mini-challenges, and **Jetpack Glance** home-screen widgets.

---

## Features

- **Home Dashboard**: Live match cards, upcoming match carousel, and quick access to core sections.
- **Match Details**: Detailed scorecards, match info, and team batting & bowling statistics.
- **Tournaments**: Upcoming fixtures, recent results, and league points tables.
- **Team Rankings**: Format-wise team rankings (Test, ODI, T20).
- **Teams & Players**: Browse teams by category, inspect team details and squads, and view individual player profiles.
- **Insight Centre**:
  - **Rules**: Searchable/browsable cricket rules with detail views.
  - **Interesting Facts**: Categorized cricket trivia and facts.
  - **Venues**: Stadium directory with venue details.
- **Mini Challenges**: Category-based cricket quizzes with score persistence synced to user profiles.
- **Profile & Auth**: Google Sign-In via Android Credential Manager backed by Supabase Auth, user quiz score summary, live activity toggle, logout, and account deletion.
- **Home Screen Widgets (Jetpack Glance)**:
  - `UpcomingMatchSmallWidget` & `UpcomingMatchLargeWidget`
  - `PreviousMatchSmallWidget` & `PreviousMatchLargeWidget`
  - `MatchCountdownWidget` (updated periodically via `WorkManager` every 15 minutes and `ACTION_TIME_TICK`)
- **AdMob Integration**: Banner ad support via Google Mobile Ads (`AdBannerView`).

---

## Tech Stack

| Category | Libraries / Tools |
| --- | --- |
| **Language** | Kotlin `2.1.10` |
| **UI** | Jetpack Compose (BOM `2024.12.01`), Material 3, Navigation Compose |
| **Architecture** | Clean Architecture (Domain / Data / Presentation) + MVVM |
| **Dependency Injection** | Dagger Hilt (`2.57.2`) |
| **Backend & Auth** | Supabase (`supabase-kt`, `postgrest-kt`, `auth-kt`, `realtime-kt`), Credential Manager (`androidx.credentials`, `googleid`) |
| **Networking** | Retrofit (`2.11.0`), Gson Converter, OkHttp (`4.12.0`), Ktor (`3.0.3`, for Supabase) |
| **Image Loading** | Coil (`2.7.0`) with `coil-svg` |
| **Widgets & Background** | Jetpack Glance (`1.1.1`), WorkManager (`2.10.0`) |
| **Ads** | Google Play Services Ads (`25.0.0`) |

---

## Project Structure

```text
app/src/main/java/com/commentarybox/official/
├── CommentaryBoxApp.kt              # Hilt Application, WorkManager & TimeTickReceiver setup
├── MainActivity.kt                  # Single-activity entry point, MobileAds init
├── di/                              # Hilt modules (NetworkModule, SupabaseModule, RepositoryModule)
├── data/
│   ├── mapper/                      # DTO-to-domain mappers
│   ├── repository/                  # Repository implementations
│   └── supabase/                    # Supabase client, data sources, and DTOs
├── domain/
│   ├── models/                      # Core domain models (Match, Team, Player, Venue, Rule, etc.)
│   ├── repository/                  # Repository interfaces
│   ├── usecases/                    # Domain use cases (match, player, team)
│   └── utils/                       # Domain helpers
├── presentation/
│   ├── navigation/                  # Screen routes & AppNavGraph
│   └── ui/
│       ├── auth/                    # NativeAuthManager (Google Sign-In)
│       ├── common/                  # Shared UI helpers & team logo resolvers
│       ├── components/              # Reusable cards, buttons, bottom nav, AdBannerView
│       ├── mappers/                 # Domain-to-UI mappers
│       ├── modifiers/               # Custom Compose modifiers & carousels
│       ├── screens/                 # Feature screens & ViewModels
│       │   ├── auth/                # LoginScreen
│       │   ├── challenges/          # MiniChallenges home, gameplay, quiz, history
│       │   ├── home/                # HomeScreen & HomeViewModel
│       │   ├── insight/             # InsightCentre, Rules, Facts, Venues
│       │   ├── matchdetails/        # MatchDetailsScreen & scorecard components
│       │   ├── player/              # PlayerDetails, PlayerList, attributes, selection
│       │   ├── profile/             # ProfileDashboard & ProfileViewModel
│       │   ├── rankings/            # RankingsScreen & RankingsViewModel
│       │   ├── team/                # TeamHome, TeamGrid, TeamDetails, FavouriteTeam
│       │   └── tournaments/         # TournamentsScreen, Matches/PointsTable/Stats/Teams tabs
│       ├── theme/                   # Colors, Typography, TeamColors, Theme
│       └── utils/                   # UI utilities (e.g., SVG gradient)
└── widget/                          # Jetpack Glance widgets, receivers, worker & repository
```

---

## Requirements & Setup

### Prerequisites
- **Android Studio** (Ladybug or newer recommended, supporting AGP `8.9.1`)
- **JDK 11** (with core library desugaring enabled)
- **Android SDK**: `compileSdk = 36`, `targetSdk = 36`, `minSdk = 24`

### Configuration

`app/build.gradle.kts` reads the following properties into `BuildConfig`:
- `SPORTSMONKS_API_KEY` — Sportmonks Cricket API v2.0 key
- `SUPABASE_URL` — Your Supabase project URL
- `SUPABASE_ANON_KEY` — Your Supabase anonymous/public key

These are currently configured in `gradle.properties`. For production or public repositories, avoid committing live credentials and provide them via `local.properties` or CI/environment variables.

### Build & Run

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew testDebugUnitTest

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedDebugAndroidTest
```

> **Note:** `AndroidManifest.xml` currently uses Google's sample AdMob Application ID (`ca-app-pub-3940256099942544~3347511713`). Replace it with your production AdMob App ID before releasing.
