# Budget Planner MVP Handoff

## Architecture overview
Budget Planner is an offline-first Android app built with Kotlin, Jetpack Compose, Material 3, Navigation Compose, Room, Hilt, Coroutines, and StateFlow. The app follows a layered architecture:

- UI layer: Compose screens and navigation hosted from the main activity
- ViewModel layer: state holders for dashboard, transactions, reports, and settings
- Repository layer: Room-backed abstractions for transactions and settings
- Data layer: Room entities, DAOs, and the local database
- Domain layer: immutable models and validation/formatting helpers

## Package structure
- app/src/main/java/com/example/budgetplanner/app: application bootstrap
- app/src/main/java/com/example/budgetplanner/di: Hilt dependency injection modules
- app/src/main/java/com/example/budgetplanner/data/local: Room database, entities, and DAOs
- app/src/main/java/com/example/budgetplanner/data/repository: repository interfaces and implementations
- app/src/main/java/com/example/budgetplanner/domain: domain models, validators, and formatting helpers
- app/src/main/java/com/example/budgetplanner/ui/navigation: navigation graph and routes
- app/src/main/java/com/example/budgetplanner/ui/screens: Compose screens and dialogs
- app/src/main/java/com/example/budgetplanner/ui/viewmodel: ViewModels and UI state classes
- app/src/main/java/com/example/budgetplanner/ui/theme: Material 3 theme configuration

## Database schema
The local database is named budget_planner_db and contains:

- transactions
  - id (primary key)
  - title
  - amount
  - type
  - category
  - date
  - notes
  - createdAt
- app_settings
  - id (primary key)
  - darkThemeEnabled
  - currencyCode

## Testing completed
Verified with:
- ./gradlew :app:testDebugUnitTest :app:assembleDebug

Coverage includes:
- transaction validation tests
- dashboard and reports summary tests
- repository CRUD tests
- a local Compose-based UI flow test

## Known limitations
- The MVP is single-user and device-local only; no cloud sync or accounts are included.
- Recurring transactions and advanced budgeting features are out of scope for v1.
- Instrumented Android UI tests require a connected device or emulator to run.
- Currency formatting is local and does not fetch live exchange rates.

## Future enhancements
- Add recurring transaction support and budgeting targets
- Introduce richer analytics and charts
- Add export/import and backup flows
- Expand accessibility support and localization
