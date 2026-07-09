# Feature Specification: Budget Planner

**Feature Branch**: `001-budget-planner`

**Created**: 2026-07-09

**Status**: Draft

**Input**: User description: "Build an offline-first personal finance app for simple expense tracking with a minimal modern UI."

> Scope note: Version 1 supports only one-time manual transactions. Recurring transactions and recurring budgets are out of scope. All income and expense entries are manually created by the user. Future versions may add recurring transactions and budget planning without changing the current user experience.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Review Financial Overview (Priority: P1)
A student or working professional can open the app and immediately understand their current financial position without signing in or connecting to the internet.

**Why this priority**: The dashboard is the primary value proposition and must work immediately for first-time and returning users.

**Independent Test**: A user can launch the app, view the balance summary, and see totals update after adding entries without network access.

**Acceptance Scenarios**:
1. **Given** the app is launched with no transactions saved, **When** the dashboard opens, **Then** the total balance, total income, and total expenses display as 0.00.
2. **Given** the user adds one income and one expense transaction, **When** the dashboard refreshes, **Then** the balance, income, and expense totals reflect the new values within 1 second.

---

### User Story 2 - Manage Transactions (Priority: P1)
A user can add, edit, delete, and review transactions in a simple history view sorted by date.

**Why this priority**: Core budgeting requires reliable transaction entry and tracking.

**Independent Test**: A user can create a transaction, edit it, delete it, and confirm its appearance in the history list.

**Acceptance Scenarios**:
1. **Given** the user is on the transactions screen, **When** they add an income transaction with valid fields, **Then** the transaction is saved locally and appears at the top of the history list for the current date.
2. **Given** an existing transaction is selected for editing, **When** the user updates its title, amount, category, or notes, **Then** the saved record reflects the new values and the totals update immediately.
3. **Given** a transaction exists in the list, **When** the user deletes it, **Then** it is removed from the list and the dashboard totals are recalculated.

---

### User Story 3 - Review Monthly Reports (Priority: P2)
A user can review monthly income, monthly expenses, and category-based expense distribution to understand spending patterns.

**Why this priority**: Reports increase the app’s usefulness after daily transaction tracking is working.

**Independent Test**: A user can open the reports screen and review totals for the selected month and expense categories.

**Acceptance Scenarios**:
1. **Given** transactions exist for a selected month, **When** the reports screen opens, **Then** monthly income and expense totals are shown correctly.
2. **Given** multiple expense transactions exist across categories, **When** the report view is displayed, **Then** expenses are grouped by category and shown in descending order by amount.

---

### User Story 4 - Customize App Preferences (Priority: P2)
A user can switch between dark and light themes and choose a preferred currency without needing account setup.

**Why this priority**: Preferences improve comfort and usability while remaining simple.

**Independent Test**: A user can change settings and confirm that the preference persists after restarting the app.

**Acceptance Scenarios**:
1. **Given** the user opens settings, **When** they enable dark mode, **Then** the app theme switches immediately and remains selected on restart.
2. **Given** the user selects a currency, **When** the app displays totals and transaction amounts, **Then** the chosen currency symbol and formatting are used consistently.

---

### User Story 5 - Use the App Completely Offline (Priority: P1)
A user can add, edit, view, and summarize financial data without an internet connection.

**Why this priority**: Offline-first support is a core product requirement and must be guaranteed for the MVP.

**Independent Test**: The app remains fully functional after airplane mode is enabled.

**Acceptance Scenarios**:
1. **Given** the device has no network access, **When** the user adds a new transaction, **Then** the data is saved locally and remains available after restarting the app.
2. **Given** the app is opened in offline mode, **When** the dashboard and reports screens load, **Then** they display saved data without any network dependency.

---

### Edge Cases
- What happens when a user enters a negative or zero amount? The app MUST reject invalid values and show a clear validation error.
- How does the system handle a transaction without notes? The notes field MUST remain optional and store an empty value without breaking the record.
- What happens when the user changes currency after existing transactions exist? Existing amounts MUST be displayed using the newly selected currency format without altering the stored values.
- How does the system handle no transactions for the selected month? The reports screen MUST show zero totals and an empty or explanatory state rather than crashing.

## Requirements *(mandatory)*

### Functional Requirements
- **FR-001**: The system MUST display a dashboard with total balance, total income, and total expenses.
- **FR-002**: The system MUST allow users to add income transactions with a title, amount, category, date, notes, and transaction type.
- **FR-003**: The system MUST allow users to add expense transactions with a title, amount, category, date, notes, and transaction type.
- **FR-004**: The system MUST allow users to edit existing transactions.
- **FR-005**: The system MUST allow users to delete existing transactions.
- **FR-006**: The system MUST display transaction history sorted by date in descending order.
- **FR-007**: The system MUST support the following income categories: Salary, Bonus, and Freelance.
- **FR-008**: The system MUST support the following expense categories: Food, Shopping, Bills, Travel, Entertainment, and Others.
- **FR-009**: The system MUST provide monthly income and monthly expense summaries.
- **FR-010**: The system MUST provide an expenses-by-category report for the selected month.
- **FR-011**: The system MUST allow users to switch between dark mode and light mode.
- **FR-012**: The system MUST allow users to choose a preferred currency.
- **FR-013**: The system MUST persist all transaction and preference data locally using the Room database.
- **FR-014**: The system MUST validate user input before saving or displaying it.
- **FR-015**: The system MUST function without login, internet access, or external services for core flows.

### Key Entities
- **Transaction**: Represents a single financial entry with fields for title, amount, category, date, notes, and transaction type.
- **Category**: Represents a user-selectable classification for income or expense entries.
- **MonthlySummary**: Represents aggregated income, expense, and balance values for a selected month.
- **AppSettings**: Represents user preferences such as theme mode and currency selection.

## Success Criteria *(mandatory)*

### Measurable Outcomes
- **SC-001**: The app MUST allow a user to add, edit, and delete a transaction and see the dashboard totals update correctly in 100% of defined happy-path tests.
- **SC-002**: The app MUST display the dashboard totals within 1 second of a transaction change on a reference Android device.
- **SC-003**: The app MUST persist transaction and preference data across app restarts with 100% success in offline mode.
- **SC-004**: The app MUST support at least 9 predefined categories across income and expense flows.
- **SC-005**: The app MUST provide monthly summaries and category breakdowns for any month containing at least one saved transaction.
- **SC-006**: The app MUST launch and remain usable without internet access in 100% of core-flow test cases.
- **SC-007**: The app MUST meet accessibility requirements by providing readable text, sufficient contrast, and touch targets that are at least 48dp in size.

## Assumptions
- Users are comfortable using a mobile app without account creation or login.
- The initial version targets a single-device offline experience with local storage only.
- The app is intended for personal budgeting rather than multi-user or synced finance management.
- Currency formatting is local to the app and does not require live exchange rate data.
