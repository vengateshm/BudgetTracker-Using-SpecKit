# Implementation Plan: Budget Planner

**Branch**: `001-budget-planner` | **Date**: 2026-07-09 | **Spec**: [spec.md](spec.md)

**Input**: Feature specification from `/specs/001-budget-planner/spec.md`

## Summary

Build a minimal, offline-first Android budgeting app using Kotlin and Jetpack Compose. The implementation will center on local transaction management, dashboard summaries, reports, settings, and persistence through Room with repository-backed ViewModels and Hilt dependency injection. The design favors simplicity, maintainability, and clear separation of concerns over feature breadth.

## Technical Context

**Language/Version**: Kotlin 1.9+ / Android SDK target TBD

**Primary Dependencies**: Jetpack Compose, Material 3, Navigation Compose, Room, Hilt, Coroutines, StateFlow, AndroidX Lifecycle, Testing libraries

**Storage**: Room Database with local SQLite persistence only

**Testing**: JUnit, Robolectric or instrumented tests for UI flows, Turbine or StateFlow test utilities where appropriate

**Target Platform**: Android mobile

**Project Type**: Mobile app

**Performance Goals**: App launch under 2 seconds on a reference device, responsive UI for lists and summaries, no unnecessary recomposition

**Constraints**: Offline-only core functionality, no login, no external services, maintainable architecture with clear separation between UI, domain, and data layers

**Scale/Scope**: Single-user offline app with a small set of screens and local data entities

## Constitution Check

- The architecture MUST use Kotlin, Jetpack Compose, Material 3, MVVM, Repository Pattern, Room, Hilt, Coroutines + StateFlow, and Navigation Compose.
- Business logic MUST remain outside composables and be handled in ViewModels, repositories, or domain logic.
- The app MUST remain fully functional offline and use Room as the local persistence layer.
- Unit tests MUST cover ViewModels and repositories, and UI tests MUST cover critical flows.
- The build MUST remain free of compiler warnings and support accessibility, responsive layouts, and dark mode.

## Project Structure

### Documentation

```text
specs/001-budget-planner/
├── spec.md
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
└── tasks.md
```

### Source Code

```text
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/budgetplanner/
│   │   │   ├── data/
│   │   │   │   ├── local/
│   │   │   │   │   ├── dao/
│   │   │   │   │   ├── entity/
│   │   │   │   │   └── database/
│   │   │   │   ├── repository/
│   │   │   │   └── mapper/
│   │   │   ├── domain/
│   │   │   │   ├── model/
│   │   │   │   ├── usecase/
│   │   │   │   └── util/
│   │   │   ├── ui/
│   │   │   │   ├── navigation/
│   │   │   │   ├── screens/
│   │   │   │   │   ├── dashboard/
│   │   │   │   │   ├── transactions/
│   │   │   │   │   ├── reports/
│   │   │   │   │   └── settings/
│   │   │   │   ├── components/
│   │   │   │   └── theme/
│   │   │   ├── di/
│   │   │   └── app/
│   │   └── androidTest/
│   └── test/
└── build.gradle.kts
```

**Structure Decision**: Use a single-module Android app structure with feature-oriented UI packages and a shared data layer. This keeps the app simple while supporting future expansion.

## 1. Architecture Overview

The app will follow a layered architecture aligned with the constitution:

1. UI layer
   - Jetpack Compose screens and reusable components
   - Collects user input and displays state from ViewModels
   - Must not contain business logic

2. Presentation layer
   - ViewModels expose screen state using StateFlow
   - Process user events and delegate to repositories
   - Handle formatting and simple UI-level state mapping

3. Domain layer
   - Plain Kotlin models and simple rules for transaction validation, summaries, and formatting
   - Optional use cases can be introduced if a feature grows beyond the MVP

4. Data layer
   - Room database for local persistence
   - DAO interfaces for data access
   - Repository implementations for single-source-of-truth data access

5. Dependency injection layer
   - Hilt modules provide database, DAOs, repositories, and ViewModels dependencies

This design will keep the UI thin, support offline behavior, and make testing straightforward.

## 2. Package Structure

Recommended package structure:

- `data.local.database` — Room database and database constants
- `data.local.dao` — DAO interfaces
- `data.local.entity` — Room entities
- `data.repository` — repository interfaces and implementations
- `domain.model` — domain models used by UI and business logic
- `domain.util` — formatting, validation, and date helpers
- `ui.navigation` — navigation graph and routes
- `ui.screens.dashboard` — dashboard screen and related UI state
- `ui.screens.transactions` — transaction list and transaction form UI
- `ui.screens.reports` — monthly summary and category report UI
- `ui.screens.settings` — settings screen for theme and currency
- `ui.components` — shared composables such as cards, empty states, and form fields
- `ui.theme` — Material 3 theme, typography, and color scheme
- `di` — Hilt modules and bindings
- `app` — application class and app-level initialization

## 3. Navigation Graph

The app will use Navigation Compose with a simple, stable graph:

- `Home` or `DashboardScreen`
  - Primary landing screen
  - Shows balance summary and quick navigation to transactions, reports, and settings

- `TransactionsScreen`
  - Displays transaction history ordered by date
  - Supports add, edit, and delete actions

- `TransactionFormScreen`
  - Shared form for creating or editing a transaction
  - Accepts title, amount, category, type, date, and notes

- `ReportsScreen`
  - Displays monthly income, monthly expenses, and per-category expense totals

- `SettingsScreen`
  - Allows theme selection and currency selection

Navigation should use typed routes or sealed classes for route definitions to keep the graph maintainable and safe for future extension.

## 4. Database Schema

The local database will be a single Room database with one main table for transactions and a lightweight settings table or preference storage mechanism.

Recommended schema approach:

- `transactions` table for all income and expense entries
- `app_settings` table for theme preference and currency selection

The database version should be managed through Room migration strategy. Because the initial version is simple, the first schema can be created without migrations initially, with migrations added when the schema evolves.

## 5. Room Entities

### TransactionEntity

Fields:
- `id`: primary key
- `title`: non-null string
- `amount`: numeric value stored as a decimal-safe type or long cents representation
- `type`: enum-like value for income or expense
- `category`: string value mapped to allowed categories
- `date`: timestamp or date value for sorting and reporting
- `notes`: nullable string
- `createdAt`: timestamp for ordering and possible future auditing

### AppSettingsEntity

Fields:
- `id`: single-row primary key
- `darkThemeEnabled`: boolean
- `currencyCode`: string

The data model should be designed to support future extensibility, but the initial version should remain minimal and predictable.

## 6. DAO Interfaces

### TransactionDao

Responsibilities:
- Insert a transaction
- Update a transaction
- Delete a transaction by id
- Get all transactions ordered by date descending
- Get transactions for a selected month
- Get totals for income, expenses, and balance
- Get category totals for a selected month

### AppSettingsDao

Responsibilities:
- Insert or update settings
- Read settings for the current user/device

DAO interfaces should expose suspend functions for write operations and Flow-based queries for reactive UI updates.

## 7. Repository Interfaces and Implementations

### TransactionRepository

Responsibilities:
- Provide a clean API for the UI layer
- Expose functions to create, update, delete, and fetch transactions
- Provide aggregated summary operations for dashboard and reports
- Handle mapping between Room entities and domain models

### SettingsRepository

Responsibilities:
- Read and update theme and currency preferences
- Provide default values when no settings have been stored yet

Repository implementations will be the single source of truth for data access and should contain the logic that maps persistence models to domain models. Business rules such as validation should remain close to the domain layer but can be invoked by ViewModels before saving.

## 8. ViewModels

### DashboardViewModel

Responsibilities:
- Observe transaction state and expose dashboard totals
- Provide summary state for balance, income, and expenses
- Coordinate refreshes after transaction changes

### TransactionsViewModel

Responsibilities:
- Load transaction history
- Handle add, edit, and delete actions
- Expose UI state for list loading, empty states, and errors

### TransactionFormViewModel

Responsibilities:
- Manage form input state
- Validate required fields and amounts
- Submit new or updated transactions

### ReportsViewModel

Responsibilities:
- Provide monthly summaries and category breakdowns
- Manage selected month or date range state

### SettingsViewModel

Responsibilities:
- Read and write dark mode and currency settings
- Expose current preferences to the settings UI

Each ViewModel should expose immutable UI state and use StateFlow for rendering in Compose.

## 9. UI Screens

### DashboardScreen

- Displays total balance, total income, total expenses
- Provides quick navigation into transactions, reports, and settings
- Should remain simple and lightweight

### TransactionsScreen

- Displays the transaction list sorted by date
- Supports add, edit, and delete actions
- Shows an empty state when no transactions exist

### TransactionFormScreen

- Form for entering or editing a transaction
- Includes title, amount, type, category, date, and notes
- Uses validation feedback and clear field labels

### ReportsScreen

- Shows monthly income and expenses
- Displays expenses grouped by category for the selected month
- Presents a simple and readable chart or list-based summary

### SettingsScreen

- Allows dark mode toggle
- Allows currency selection
- Stores preferences locally and applies immediately

Composable design should favor small reusable components such as cards, text fields, section headers, and summary rows.

## 10. State Management

State will be managed through ViewModels and StateFlow for each screen.

Recommended pattern:
- Each screen has a state data class that holds visible values, loading flags, errors, and user actions
- The ViewModel transforms repository data into UI-ready state
- Compose collects and renders the state reactively

Example state concerns:
- loading / idle / success / error
- transaction list state
- selected month state
- form validation state
- settings preference state

The UI should avoid local state where the same data is already represented in the ViewModel, except for ephemeral form input or animations.

## 11. Dependency Injection

Hilt will provide dependency injection for:
- Room database instance
- DAO instances
- Repository implementations
- ViewModels
- Any formatting or validation helpers if introduced

Recommended module organization:
- `AppModule` for general app-scoped dependencies
- `DatabaseModule` for Room setup and DAO provision
- `RepositoryModule` for repository bindings

The app should use constructor injection where possible so that ViewModels and repositories remain testable and explicit.

## 12. Error Handling Strategy

A consistent error strategy will be used across the app:

- Validation errors should be surfaced immediately in the form UI
- Repository and database failures should be mapped to domain-safe error states
- ViewModels should expose user-friendly error messages rather than raw exceptions
- Unexpected errors should be logged and shown as a non-blocking message in the UI
- Empty states should be handled explicitly so the app does not appear broken when there are no entries

This strategy will help keep the experience predictable and accessible even when data access fails.

## 13. Testing Strategy

Testing will follow the constitution’s requirements:

1. Unit tests
   - ViewModels: verify summary calculations, validation logic, and state transitions
   - Repositories: verify local persistence behavior and data mapping
   - Domain logic: validate amount handling and formatting rules

2. UI tests
   - Add a transaction flow
   - Edit and delete a transaction flow
   - Navigate through dashboard, transactions, reports, and settings
   - Verify dark mode and currency preference behavior

3. Test data strategy
   - Use deterministic sample transactions and fake repositories where appropriate
   - Keep persistence tests local and isolated

4. Coverage focus
   - Core transaction flows
   - Dashboard and reports aggregation
   - Settings persistence

## 14. Build Configuration

The project should use a standard Android application build setup with:

- Kotlin plugin
- Compose compiler plugin
- Material 3 dependencies
- Room dependencies
- Hilt dependencies
- Lifecycle and Navigation Compose dependencies
- Testing dependencies for unit and instrumentation tests

The build should be configured to enable:
- compile-time checks for warnings and common issues
- test tasks for unit and instrumentation tests
- Java 8 or Kotlin-compatible target settings as appropriate for the Android version in use

## 15. Milestones for Implementation

### Milestone 1: Foundation
- Create the Android project structure
- Configure dependencies for Compose, Room, Hilt, Navigation, and testing
- Set up the app theme and navigation shell

### Milestone 2: Data Layer
- Define Room entities, DAOs, and database
- Implement repository interfaces and concrete implementations
- Add initial data persistence and basic validation rules

### Milestone 3: Core UI
- Implement dashboard, transaction list, and transaction form screens
- Wire ViewModels to the UI layer
- Add transaction add/edit/delete flows

### Milestone 4: Reports and Settings
- Implement monthly summaries and category reports
- Add settings for theme and currency
- Ensure the app remains fully offline and responsive

### Milestone 5: Quality and Release Readiness
- Add unit and UI tests
- Fix warnings and regressions
- Validate accessibility, dark mode, and offline behavior

## Notes

The implementation should stay intentionally narrow for version 1. Recurring transactions, recurring budgets, and cloud sync are explicitly out of scope and should not be introduced in the initial build.
