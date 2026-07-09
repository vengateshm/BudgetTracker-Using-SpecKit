# Tasks: Budget Planner

**Input**: Design documents from `/specs/001-budget-planner/`

**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/

**Organization**: Tasks are grouped by implementation phase and ordered by dependency so each step delivers a testable increment.

## Phase 1: Project Foundation

**Purpose**: Create the Android project skeleton, configure the required tooling, and establish the base app shell.

- [ ] T001 Create the Android project structure for the app module and test folders.
- [ ] T002 Configure the build files for Kotlin, Compose, Material 3, Navigation Compose, Room, Hilt, Coroutines, and StateFlow.
- [ ] T003 Create the app entry point and base application class.
- [ ] T004 Set up the Material 3 theme, typography, and basic app-level container.
- [ ] T005 Create the initial navigation host and placeholder screens for dashboard, transactions, reports, and settings.
- [ ] T006 Add baseline linting and formatting configuration suitable for Kotlin and Compose.

**Checkpoint**: The app builds and launches with placeholder screens and navigation routes.

---

## Phase 2: Data Layer Foundation

**Purpose**: Establish the local persistence layer and repository contracts needed by the app.

- [ ] T007 Define the transaction and settings domain models used by the UI and business logic.
- [ ] T008 Create Room entities for transactions and app settings.
- [ ] T009 Create the Room database and database versioning setup.
- [ ] T010 Create DAO interfaces for transaction queries and settings persistence.
- [ ] T011 Define repository interfaces for transactions and settings.
- [ ] T012 Implement repository implementations backed by Room and domain mapping.
- [ ] T013 Add data validation rules for required fields, positive amounts, and category/type constraints.

**Checkpoint**: The repository layer can create, read, update, and delete transactions locally and expose summaries for the UI.

---

## Phase 3: Dependency Injection and State Wiring

**Purpose**: Connect the app foundation to Hilt and prepare the UI layer for ViewModel-driven state.

- [ ] T014 Configure Hilt application entry and dependency modules for database, DAOs, repositories, and app-scoped services.
- [ ] T015 Create ViewModels for dashboard, transactions, transaction form, reports, and settings.
- [ ] T016 Define screen-level state models for each ViewModel and expose them through StateFlow.
- [ ] T017 Connect ViewModels to the repository layer and ensure state updates react to data changes.

**Checkpoint**: The app can load state from repositories through ViewModels without UI logic leaking into composables.

---

## Phase 4: Dashboard and Core Transaction Flow

**Purpose**: Deliver the primary user-facing value of the app through balance and transaction management.

### Tests for Dashboard and Transactions

- [ ] T018 Write unit tests for dashboard summary calculations and balance totals.
- [ ] T019 Write unit tests for repository transaction aggregation and monthly summary logic.
- [ ] T020 Write UI tests for adding a transaction and verifying dashboard totals update.

### Implementation

- [ ] T021 Implement the dashboard screen showing total balance, total income, and total expenses.
- [ ] T022 Implement the transaction list screen with entries sorted by date descending.
- [ ] T023 Implement the add/edit transaction form with validation and save handling.
- [ ] T024 Implement delete transaction handling and refresh of dashboard and list state.
- [ ] T025 Add empty states and loading states for the transaction list and dashboard.

**Checkpoint**: A user can add, edit, delete, and view transactions, and the dashboard reflects the latest totals.

---

## Phase 5: Reports and Settings

**Purpose**: Add reporting and preference management while keeping the experience simple and offline-first.

### Tests for Reports and Settings

- [ ] T026 Write unit tests for monthly income and expense summary calculations.
- [ ] T027 Write unit tests for category grouping and report aggregation logic.
- [ ] T028 Write UI tests for switching dark mode and changing currency preferences.

### Implementation

- [ ] T029 Implement the reports screen with monthly income, monthly expenses, and expenses-by-category views.
- [ ] T030 Implement settings for dark mode and currency selection.
- [ ] T031 Ensure settings persistence survives app restarts and is reflected in the UI.
- [ ] T032 Ensure reports and dashboard use the selected currency formatting consistently.

**Checkpoint**: Users can review monthly financial summaries and personalize the app experience.

---

## Phase 6: Navigation and UX Polish

**Purpose**: Connect the screens into a coherent flow and ensure the app feels polished and accessible.

- [ ] T033 Implement the full Navigation Compose graph for dashboard, transactions, reports, settings, and transaction form.
- [ ] T034 Add navigation actions, back handling, and clear entry points between screens.
- [ ] T035 Improve responsive layout behavior for phone screens and common screen sizes.
- [ ] T036 Add accessibility labels, content descriptions, semantic structure, and touch target sizing.
- [ ] T037 Add smooth but lightweight animations where they meaningfully improve clarity.

**Checkpoint**: Navigation works end to end and the app is usable and accessible.

---

## Phase 7: Testing and Quality Hardening

**Purpose**: Validate the app against the constitution and specification and remove issues before release.

- [ ] T038 Run unit test suite for ViewModels and repository logic.
- [ ] T039 Run UI test suite for critical user flows.
- [ ] T040 Fix any failing tests and regressions.
- [ ] T041 Review and resolve compiler warnings and code quality issues.
- [ ] T042 Verify offline behavior by testing core flows without network access.
- [ ] T043 Validate dark mode, accessibility, and currency display behavior across core screens.

**Checkpoint**: The app meets the defined definition of done for the MVP.

---

## Phase 8: Final Polish and Release Preparation

**Purpose**: Prepare the implementation for handoff and future extension.

- [ ] T044 Review package organization and eliminate any avoidable duplication.
- [ ] T045 Verify documentation matches the implemented architecture and flows.
- [ ] T046 Confirm the app supports the required MVP features and remains aligned with the constitution.
- [ ] T047 Prepare a concise handoff summary covering architecture, testing, and remaining follow-up opportunities.
