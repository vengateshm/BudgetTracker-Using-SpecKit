<!--
Sync Impact Report
- Version change: 1.0.0 -> 1.1.0
- Modified principles: User-First Financial Clarity -> Simplicity Over Feature Richness; Data Safety and Privacy -> Offline-First Reliability and Data Integrity; Test-First Quality -> Quality by Verification; Local-First Reliability -> Offline-First Reliability; Incremental Delivery and Maintainability -> Architecture Discipline and Clean Code and Maintainability
- Added sections: Technology Standards, Architecture and Code Quality, UI and Experience Standards, Data and Persistence Rules, Testing and Performance, Security and Privacy, Definition of Done
- Removed sections: none
- Templates requiring updates: ✅ .specify/templates/plan-template.md (reviewed; no change required), ✅ .specify/templates/spec-template.md (reviewed; no change required), ✅ .specify/templates/tasks-template.md (reviewed; no change required)
- Follow-up TODOs: TODO(RATIFICATION_DATE): adoption date to be confirmed by maintainers.
-->

# Budget Planner Constitution

## Core Principles

### I. Simplicity Over Feature Richness
The application MUST prioritize a simple, modern, and maintainable experience over feature breadth. New features MUST provide clear budgeting value and MUST NOT introduce unnecessary complexity. Rationale: users benefit more from dependable, understandable budgeting tools than from a crowded feature set.

### II. Offline-First Reliability
Core budgeting flows MUST work without internet connectivity. The app MUST support local creation, editing, and review of transactions and budgets using a local database, and MUST preserve user changes when network access is unavailable. Rationale: budget tracking happens in real life, often offline.

### III. Architecture Discipline
The project MUST use Kotlin, Jetpack Compose, Material 3, MVVM, Repository Pattern, Room, Hilt, Coroutines + Flow, and Navigation Compose. These technologies are mandatory unless a change is approved through the governance process. Rationale: consistency reduces maintenance cost and makes onboarding faster.

### IV. Clean Code and Maintainability
Code MUST follow Kotlin conventions, use meaningful names, keep business logic out of UI, favor small reusable composables, and apply SOLID principles. Duplication MUST be removed through shared abstractions and helpers. Rationale: maintainability depends on readable and cohesive code.

### V. Data Integrity and Privacy
The repository MUST be the single source of truth for app data. Local Room persistence MUST be the default storage path, and user input MUST be validated. The app MUST avoid unnecessary permissions and MUST NOT require internet access for core functionality. Rationale: user trust requires safe and predictable data handling.

### VI. Quality by Verification
Features MUST be implemented with test coverage for the relevant layer. Unit tests MUST cover ViewModels and repositories, and UI tests MUST cover important flows. No feature is considered complete unless tests pass and the build is free of compiler warnings. Rationale: regressions in financial behavior are costly.

## Technology Standards
The application MUST be implemented in Kotlin only. UI MUST use Jetpack Compose with Material 3. Navigation MUST use Navigation Compose. State management MUST use MVVM Architecture with Hilt dependency injection and Coroutines + Flow for asynchronous work. Persistence MUST use Room Database and repository abstractions.

## Architecture and Code Quality
Code MUST be organized into clear packages by feature or concern. Business logic MUST live in ViewModels, repositories, use cases, or domain classes rather than inside composables. Composables MUST be small, focused, and reusable. Shared logic MUST be extracted to avoid duplication. Naming MUST be explicit and consistent.

## UI and Experience Standards
The app MUST provide responsive layouts, Material 3 visuals, dark mode support, and accessible interactions. Smooth animations MAY be used when they improve usability, but they MUST NOT harm performance or clarity. All user-facing text MUST be clear, concise, and understandable.

## Data and Persistence Rules
The Room database MUST store local app data. The Repository MUST be the single source of truth for data access and domain rules. Offline-first behavior MUST be treated as a core requirement, not an optional enhancement. Local persistence MUST preserve user data correctly across app restarts and background interruptions.

## Testing and Performance
Unit tests MUST validate ViewModels and repositories. UI tests MUST cover critical user flows such as adding transactions, editing budgets, and navigating between screens. The app MUST aim for fast startup, use lazy lists for scalable displays, and avoid unnecessary recomposition. Performance optimizations MUST not compromise clarity or maintainability.

## Security and Privacy
The app MUST request no unnecessary permissions. Core functionality MUST work without internet access. User input MUST be validated before persistence or display. Sensitive user data MUST be handled carefully and stored locally unless explicit product requirements justify otherwise.

## Definition of Done
A feature is complete only when all of the following are true:
- UI is implemented
- ViewModel is complete
- Repository is implemented
- Database schema or access layer is updated if needed
- Navigation works end to end
- Relevant tests pass
- The project builds without compiler warnings

## Governance
This constitution supersedes conflicting practices in the repository. Amendments require a documented proposal, maintainer review, and a pull request that explains the change and any migration impact. Major changes to architecture, data flow, or testing expectations MUST include a migration plan when behavior or developer workflow changes. Compliance review MUST confirm that proposed work aligns with these principles before merge.

**Version**: 1.1.0 | **Ratified**: TODO(RATIFICATION_DATE): adoption date to be confirmed by maintainers | **Last Amended**: 2026-07-09
