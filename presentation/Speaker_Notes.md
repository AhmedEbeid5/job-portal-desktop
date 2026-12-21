# Jobify Desktop — 15-Minute Presentation Speaker Notes & Runbook

**Course:** CSE 331 / CSE 339 — Advanced Computer Programming (Fall 2026)  
**Deliverables:** `Jobify_Presentation.pptx` (slides + embedded native Speaker Notes) & `Jobify_Presentation.pdf` (LMS slide upload)  
**Total Time Budget:** **15:00 minutes** (strictly following the 7 required sections in order)

---

## Quick Time-Boxing Cheat Sheet

| Slide | Section | Time Window | Duration |
|---|---|---|---|
| **1** | Title & Agenda | `0:00 – 0:20` | 0:20 |
| **2–4** | **1. System Overview + UML Class Diagram** | `0:20 – 3:00` | **3:00** |
| **5–7** | **2. OOP Concepts Demonstration** | `3:00 – 6:00` | **3:00** |
| **8** | **3. Generic Sort Demonstration** | `6:00 – 7:00` | **1:00** |
| **9** | **4. Exception Handling** | `7:00 – 8:00` | **1:00** |
| **10** | **5. GUI Walkthrough** | `8:00 – 10:00` | **2:00** |
| **11** | **6. Live Demo** | `10:00 – 13:00` | **3:00** |
| **12** | **7. Q&A + Individual Roles** | `13:00 – 15:00` | **2:00** |

---

## Slide-by-Slide Speaker Notes

### Slide 1 — Title Slide (`0:00 – 0:20`)
- Introduce **Jobify**, a modular Java 21 / JavaFX 27.0.1 desktop platform supporting **Job Seekers**, **Employers**, and **System Administrators**.
- Introduce all 5 team members: **Ahmed Ebeid**, **Mohamed Nabil**, **Ali (`alilol102yy-ops`)**, **Ahmed Zizo (`ahmed-zizo07`)**, and **Abdelrahman**.
- State the 7-part roadmap in exact required order.

### Slide 2 — System Overview & 4-Layer Architecture (`0:20 – 1:20`)
- Walk top-to-bottom through the 4 layers:
  1. **Presentation Layer:** `57` FXML views (`auth/`, `seeker/`, `employer/`, `admin/`, `components/`) + `4` CSS stylesheets (`theme.css`, `components.css`, `layouts.css`, `nav-bar.css`) + custom components (`Navbar`, `CompanyLogo`, `ProfilePhoto`, custom `ListCell`s).
  2. **Navigation & Controllers Layer:** `Router` + `Screens`, `DialogHelper` (`GaussianBlur` modal stages), `ControllerFactory` (constructor DI), and `45` role controllers + `FormValidator`/`Validators`/`Sorter`.
  3. **Repository Layer:** `5` interfaces (`AuthRepository`, `JobSeekerRepository`, `EmployerRepository`, `AdminRepository`, `ContactRepository`) + `InMemory*` implementations.
  4. **Data Source Layer:** `8` DataSource interfaces + `InMemoryImplementation` classes seeded with `30` companies, `1,013` jobs, `5` users, profiles, applications, saved jobs, contacts, and payments.
- Highlight `AppContext` (created once in `JobifyApp.start(Stage)`): single Composition Root holding shared DataSources, Repositories, and `currentUser` session state.

### Slide 3 — Complete UML Class Diagram (`1:20 – 2:30`)
- Point out formal UML notation: `-` private, `#` protected, `+` public, stereotypes (`«abstract»`, `«interface»`, `«enumeration»`), hollow-triangle generalization (`──▷`), dashed realization (`- -▷`), hollow-diamond aggregation (`◇──`), and multiplicities (`1`, `0..1`, `0..*`).
- Trace `BaseEntity` inherited by `User`, `Role`, `Profile`, `Company`, `Job`, `JobApplication`, `Contact`, and `Payment`.
- Trace `Payable` realized by `Payment`, specialized into `CardPayment` and `WalletPayment`.
- Trace domain multiplicities: `User` (`0..*`)—(`1`) `Role`; `User` (`1`)—(`0..1`) `Profile`; `User` (`0..*`)—(`0..1`) `Company`; `Company` (`1`)◇──(`0..*`) `Job`; `User` & `Job` linked via `JobApplication` and `savedJobs`.

### Slide 4 — Team Roles & Contributions (`2:30 – 3:00`)
- **Ahmed Ebeid:** Core architecture (`JobifyApp`, `AppContext`, `Router`, `ControllerFactory`, `ThemeConfig`), DTOs/mappers/data sources, `Validators` & `FormValidator`, `Sorter<T>` & Discover sorting, Auth, Admin `FindUser`, Payment integration.
- **Mohamed Nabil:** `AppContext` & repository wiring, `AdminCompaniesController` directory/CRUD logic, `AdminContactsController` inbox & message-closing flow.
- **Ali (`alilol102yy-ops`):** `Payable` interface, `Payment`/`CardPayment`/`WalletPayment` hierarchy, abstract `BaseEntity`, Featured Job Payment UI & `PaymentController`/`PaymentDialogController`, `DiscoverJobCard`, `FiltersSidebar`, Seeker UI components.
- **Ahmed Zizo (`ahmed-zizo07`):** Job Seeker screens (`seeker-saved`, profile views, applications) and `ProfileEditController` + profile dialogs.
- **Abdelrahman:** Employer FXML screens (`create-job.fxml`, `notes-saved.fxml`) and form/UI stylesheets.

### Slide 5 — OOP: Encapsulation (`3:00 – 3:50`)
- **Field hiding:** Every domain model keeps fields `private` (`passwordHash`, `salaryMin/Max`, `resume`, `amount`, `status`).
- **Behavior/invariant protection (`Payment.java`):** Constructor starts `status = PaymentStatus.PENDING`. External callers cannot bypass validation — `processPayment()` checks `hasValidAmount()` and `hasValidPaymentDetails()`, atomically sets `COMPLETED`/`FAILED` + `paidAt`, and enables `job.setFeatured(true)`.
- **Controlled instantiation (`Role.java` & `AppContext.java`):** `Role` uses a `private` constructor with `ROLE_ADMIN`, `ROLE_EMPLOYER`, `ROLE_JOB_SEEKER` constants; `AppContext.currentUser()` guards session state (`IllegalStateException`).

### Slide 6 — OOP: Interface, Abstract Class & Inheritance (`3:50 – 5:00`)
- **Interface (`Payable`):** Contract specifying `processPayment()` and `getReceiptSummary()`.
- **Abstract Classes (`BaseEntity` & `Payment`):**
  - `BaseEntity` holds shared audit metadata (`createdAt`, `createdBy`, `updatedAt`, `updatedBy`) across all 8 models without meaningless instantiation.
  - `Payment extends BaseEntity implements Payable` implements the **Template Method** in `processPayment()` while declaring `getPaymentMethod()` and `hasValidPaymentDetails()` abstract for subclasses (`CardPayment`, `WalletPayment`).
- **Why chosen:** Zero duplication of payment state logic, strong compile-time contract, and Open-Closed extensibility (adding `BankTransferPayment` needs 1 subclass). Repository & DataSource interfaces apply the same contract-based decoupling across architecture layers.

### Slide 7 — OOP: Polymorphism & Extensibility (`5:00 – 6:00`)
- Show `PaymentController.handlePay()`: static type `Payment` dynamically holds `CardPayment` or `WalletPayment`; `payment.processPayment()` dispatches to the concrete subclass validation, and `repository.savePayment(payment)` stores both uniformly.
- Show `PaymentDialogController.setPaymentData(Payment payment, ...)`: calls `payment.getPaymentMethod()` with zero `instanceof` checks.
- **Minimal-change extensibility answer:**
  1. New payment method -> 1 new `Payment` subclass; 0 edits to `PaymentDialogController`, `EmployerRepository`, `PaymentDataSource`.
  2. Real DB / REST API -> implement existing `*DataSource` / `*Repository` interfaces and swap in `AppContext`; 0 edits to 45 controllers or 57 FXML files.
  3. New sort criterion -> pass a new `Comparator<Job>` to `Sorter.sort(...)`; 0 edits to `Sorter`.

### Slide 8 — Generic Sort Demonstration (`6:00 – 7:00`)
- Show `Sorter.java`: `public static <T> void sort(List<T> items, Comparator<T> order)`.
- Show `FindJobController.sortJobs(List<Job> jobs)` sorting the primary `Job` entity across `1,013` seeded jobs by:
  - `SALARY`: `Job::getSalaryMax` with `Comparator.nullsLast(Comparator.reverseOrder())`
  - `TITLE`: `Job::getTitle` with `String.CASE_INSENSITIVE_ORDER`
  - `default` (`Newest first`): `Job::getPostedDate` with `Comparator.nullsLast(Comparator.reverseOrder())`
- Highlight type safety, null safety (`nullsLast`), and reusability across any model type `<T>`.

### Slide 9 — Exception Handling (`7:00 – 8:00`)
- **File I/O (`IOException`):** `ApplyToJobController.chooseResume()` & `UpdateProfileFileController.read()` wrap `Files.readAllBytes(file.toPath())` in `try/catch (IOException)` to show `"Could not read that file."` inline rather than crashing JavaFX.
- **Validation & Parsing (`URISyntaxException`, `NumberFormatException`, `DateTimeParseException`):** `Validators.isUrl()` catches `URISyntaxException`; `FormValidator.parseInt()/parseDecimal()` & `AdminCompaniesController.integerOrNull()` catch `NumberFormatException`; `CreateJobController.parseDeadline()` catches `DateTimeParseException`.
- **Enum & FXML Loading (`IllegalArgumentException`, `IOException`, `ReflectiveOperationException`):** `ViewApplicant` & `UpdateApplicantStatus` catch `IllegalArgumentException` on `JobApplicationStatus.valueOf(...)` and fall back to `PENDING`; `Router`, `DialogHelper`, and `ControllerFactory` guard FXML loading & reflection cleanly.

### Slide 10 — GUI Walkthrough (`8:00 – 10:00`)
- Explain **wiring**: FXML (`57` views) + `ThemeConfig` (`4` CSS) -> `Router.goTo(Screens.X, data)` -> `FXMLLoader` + `ControllerFactory.create(type, ctx)` injects Repositories -> Controllers update `ObservableList` / custom `ListCell`s (`DiscoverJobCardCell`, `CompanyCell`, `JobApplicationCell`, `UserCard`, `ContactCell`) and open blurred modal stages via `DialogHelper.show(...)`.
- Walk through the **4 user flows**: Onboarding/Auth -> Job Seeker -> Employer -> Admin.

### Slide 11 — Live Demo Runbook (`10:00 – 13:00`)
> **Pre-step:** Have Jobify already launched before starting the timer!

**Seeded Credentials (`UserDataSourceInMemoryImplementation`):**
- **Job Seeker:** `ahmed.ebeid@example.com` / `password123`
- **Employer:** `sarah.chen@techcorp.com` / `password123` (TechCorp Inc.)
- **Admin:** `admin@jobportal.com` / `password123`

**5-Step Click Sequence:**
1. **[0:00–0:45] Core Features & GUI:** Skip Onboarding -> Sign in as Seeker (`ahmed.ebeid@example.com`) -> Home Featured Jobs -> Discover Jobs -> apply Sidebar Filter -> Save job -> View Details -> Apply with Cover Letter -> verify in My Applications (`PENDING`).
2. **[0:45–1:15] Generic Sort:** On Discover Jobs -> clear filters -> switch Sort dropdown (`Newest first` -> `Highest salary` -> `Title (A-Z)`).
3. **[1:15–2:05] Polymorphism:** Logout -> Sign in as Employer (`sarah.chen@techcorp.com`) -> Create Job -> check **Featured** -> Save -> test **Wallet** with invalid number (`123`) -> `PaymentFailed` dialog -> Try Again -> select **Card** (`Sarah Chen`, `4242`) -> `PaymentCompleted` receipt (`Card ending 4242`) + job published ACTIVE & Featured!
4. **[2:05–2:35] Exception Handling:** Logout -> Sign in as Admin (`admin@jobportal.com`) -> Create Company -> enter invalid year `abc` (`NumberFormatException`) / invalid URL (`URISyntaxException`) -> show inline validation feedback with zero crashes.
5. **[2:35–3:00] Admin Wrap-up:** Cancel -> open `Users` (`FindUser` Promote/Assign) & `Contact messages` (open & close pending ticket).

### Slide 12 — Individual Roles & Q&A (`13:00 – 15:00`)
- Each of the 5 members gives a 15-second summary of what they built and answers at least one judge question.
- Keep **JUnit note honest**: `src/test/java` is scaffolded (`.gitkeep`), and pure-Java layers (`Validators`, `FormValidator`, `Sorter`, `Payment` subclasses, `InMemory*Repository`) are decoupled from JavaFX for straightforward JUnit 5 testing.
