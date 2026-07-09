# Tasks: Budget Planner

**Input**: Design documents from `/specs/001-budget-planner/`

**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/

**Organization**: Tasks are grouped by implementation phase and ordered by dependency so each step delivers a testable increment.

## Phase 1: Project Foundation

**Purpose**: Create the Android project skeleton, configure the required tooling, and establish the base app shell.

- [x] T001 Create the Android project structure for the app module and test folders.
- [x] T002 Configure the build files for Kotlin, Compose, Material 3, Navigation Compose, Room, Hilt, Coroutines, and StateFlow.
- [x] T003 Create the app entry point and base application class.
- [x] T004 Set up the Material 3 theme, typography, and basic app-level container.
- [x] T005 Create the initial navigation host and placeholder screens for dashboard, transactions, reports, and settings.
- [x] T006 Add baseline linting and formatting configuration suitable for Kotlin and Compose.

**Checkpoint**: The app builds and launches with placeholder screens and navigation routes.

---

## Phase 2: Data Layer Foundation

**Purpose**: Establish the local persistence layer and repository contracts needed by the app.

- [x] T007 Define the transaction and settings domain models used by the UI and business logic.
- [x] T008 Create Room entities for transactions and app settings.
- [x] T009 Create the Room database and database versioning setup.
- [x] T010 Create DAO interfaces for transaction queries and settings persistence.
- [x] T011 Define repository interfaces for transactions and settings.
- [x] T012 Implement repository implementations backed by Room and domain mapping.
- [x] T013 Add data validation rules for required fields, positive amounts, and category/type constraints.

**Checkpoint**: The repository layer can create, read, update, and delete transactions locally and expose summaries for the UI.

---

## Phase 3: Dependency Injection and State Wiring

**Purpose**: Connect the app foundation to Hilt and prepare the UI layer for ViewModel-driven state.

- [x] T014 Configure Hilt application entry and dependency modules for database, DAOs, repositories, and app-scoped services.
- [x] T015 Create ViewModels for dashboard, transactions, transaction form, reports, and settings.
- [x] T016 Define screen-level state models for each ViewModel and expose them through StateFlow.
- [x] T017 Connect ViewModels to the repository layer and ensure state updates react to data changes.

**Checkpoint**: The app can load state from repositories through ViewModels without UI logic leaking into composables.

---

## Phase 4: Dashboard and Core Transaction Flow

**Purpose**: Deliver the primary user-facing value of the app through balance and transaction management.

### Tests for Dashboard and Transactions

- [x] T018 Write unit tests for dashboard summary calculations and balance totals.
- [x] T019 Write unit tests for repository transaction aggregation and monthly summary logic.
- [x] T020 Write UI tests for adding a transaction and verifying dashboard totals update.

### Implementation

- [x] T021 Implement the dashboard screen showing total balance, total income, and total expenses.
- [x] T022 Implement the transaction list screen with entries sorted by date descending.
- [x] T023 Implement the add/edit transaction form with validation and save handling.
- [x] T024 Implement delete transaction handling and refresh of dashboard and list state.
- [x] T025 Add empty states and loading states for the transaction list and dashboard.

**Checkpoint**: A user can add, edit, delete, and view transactions, and the dashboard reflects the latest totals.

---

## Phase 5: Reports and Settings

**Purpose**: Add reporting and preference management while keeping the experience simple and offline-first.

### Tests for Reports and Settings

- [x] T026 Write unit tests for monthly income and expense summary calculations.
- [x] T027 Write unit tests for category grouping and report aggregation logic.
- [x] T028 Write UI tests for switching dark mode and changing currency preferences.

### Implementation

- [x] T029 Implement the reports screen with monthly income, monthly expenses, and expenses-by-category views.
- [x] T030 Implement settings for dark mode and currency selection.
- [x] T031 Ensure settings persistence survives app restarts and is reflected in the UI.
- [x] T032 Ensure reports and dashboard use the selected currency formatting consistently.

**Checkpoint**: Users can review monthly financial summaries and personalize the app experience.

---

## Phase 6: Navigation and UX Polish

**Purpose**: Connect the screens into a coherent flow and ensure the app feels polished and accessible.

- [x] T033 Implement the full Navigation Compose graph for dashboard, transactions, reports, settings, and transaction form.
- [x] T034 Add navigation actions, back handling, and clear entry points between screens.
- [x] T035 Improve responsive layout behavior for phone screens and common screen sizes.
- [x] T036 Add accessibility labels, content descriptions, semantic structure, and touch target sizing.
- [x] T037 Add smooth but lightweight animations where they meaningfully improve clarity.

**Checkpoint**: Navigation works end to end and the app is usable and accessible.

---

## Phase 7: Testing and Quality Hardening

**Purpose**: Validate the app against the constitution and specification and remove issues before release.

- [x] T038 Run unit test suite for ViewModels and repository logic.
- [x] T039 Run UI test suite for critical user flows.
- [x] T040 Fix any failing tests and regressions.
- [x] T041 Review and resolve compiler warnings and code quality issues.
- [x] T042 Verify offline behavior by testing core flows without network access.
- [x] T043 Validate dark mode, accessibility, and currency display behavior across core screens.

**Checkpoint**: The app meets the defined definition of done for the MVP.

---

## Phase 8: Final Polish and Release Preparation

**Purpose**: Prepare the implementation for handoff and future extension.

- [x] T044 Review package organization and eliminate any avoidable duplication.
- [x] T045 Verify documentation matches the implemented architecture and flows.
- [x] T046 Confirm the app supports the required MVP features and remains aligned with the constitution.
- [x] T047 Prepare a concise handoff summary covering architecture, testing, and remaining follow-up opportunities.
