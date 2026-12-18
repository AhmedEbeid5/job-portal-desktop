# Jobify — Desktop Job Portal

A polished **JavaFX desktop job portal** where job seekers discover opportunities, employers manage hiring, and admins keep the platform organized — all in one clean desktop experience.

> Built as a JavaFX + Maven application with a modular, role-based architecture and in-memory data sources for fast local demos.

---

## ✨ Highlights

- **Role-based experience** — dedicated flows for **Job Seekers**, **Employers**, and **Admins**.
- **End-to-end hiring journey** — browse jobs, view details, apply, save jobs, and track application status.
- **Employer workspace** — create/manage job posts, review applicants, update statuses, and contact admin.
- **Admin console** — manage companies, review contact messages, and find/promote/assign users.
- **Modern desktop UI** — FXML views, reusable components, dialog flows, and a consistent theme.
- **Clean layering** — `controller -> repository -> datasource` structure with a central router/context.

## 👥 What Each Role Can Do

### Job Seeker
- Explore and filter job listings (search, location/type/mode/level filters).
- View rich job details and apply with a cover message.
- Save jobs and manage saved listings.
- Track applications and view application details/status.
- Edit profile details and contact the Jobify team.

### Employer
- Access an employer dashboard with company job stats.
- Create job drafts and manage job postings.
- Review applicants per job and view applicant details.
- Update application status and keep employer notes.
- Contact admin for support.

### Admin
- Browse and manage the company directory (create/edit/review/delete flows).
- View company details and related jobs.
- Handle contact inbox messages (view/close).
- Find users and perform admin actions (promote/assign).

## 🧱 Tech Stack

| Layer | Tech |
|---|---|
| Language | Java 21 (Maven compiler release) |
| UI | JavaFX 27 (Controls + FXML) |
| Build | Maven (`javafx-maven-plugin`) |
| Data | In-memory datasource implementations (demo-ready) |
| JSON libs | Jackson (databind + jsr310) |

## 📁 Project Structure

```text
src/main/java/com/jobportal/desktop/
├── auth/                  # Authentication controllers & repository
├── common/                # Shared UI components, dialogs, navigation, validation
├── config/                # App context, controller factory, router/theme config
├── contact/               # Contact/message repository
├── data/                  # Datasource interfaces + in-memory implementations
├── models/                # Domain models (User, Job, Company, Application, etc.)
└── user/                  # Role-based controllers & repositories (admin/employer/seeker)

src/main/resources/
├── views/                 # FXML screens (auth/admin/employer/seeker/components)
├── style/                 # CSS theme/styles
├── icons/                 # UI icons
└── images/                # Images/assets
```

## 🚀 Getting Started

### Prerequisites
- **JDK 21+** installed (`JAVA_HOME` configured)
- **Maven 3.9+**
- Internet access on first run (to download Maven/JavaFX dependencies)

### Run the App

```bash
mvn clean javafx:run
```

> Tip: use `mvn clean javafx:run` (not just `javafx:run`) after UI/resource/controller changes to avoid stale `target/` classes.

## 🔐 Demo Accounts (In-Memory)

| Role | Email | Password |
|---|---|---|
| Admin | `admin@jobportal.com` | `password123` |
| Employer | `sarah.chen@techcorp.com` | `password123` |
| Employer | `david.kim@figma.com` | `password123` |
| Job Seeker | `ahmed.ebeid@example.com` | `password123` |
| Job Seeker | `mona.hassan@example.com` | `password123` |

> Demo data is seeded in memory (users, companies, jobs, applications, messages) so you can explore the full flow immediately.

## 🧭 Navigation & Architecture Notes

- **Router-driven navigation** with screen constants in `common.navigation.Screens`.
- **ControllerFactory** wires controllers with the right repositories/services.
- **AppContext** acts as the composition root for repositories and shared state.
- **In-memory datasources** back the app for local/demo use (no external database required).

## 🛠️ Useful Commands

```bash
# Run the desktop app
mvn clean javafx:run

# Compile (skip tests)
mvn -q -DskipTests compile
```

## 📸 Suggested Demo Flow

1. Sign in as a **Job Seeker** → browse jobs → save/apply → check *My Applications*.
2. Sign in as an **Employer** → open dashboard → review applicants → update status.
3. Sign in as an **Admin** → review companies and contact inbox messages.

## 📌 Notes

- This project is currently configured for a **local/demo desktop experience** using in-memory data.
- Some flows/UI are designed for demonstration and can be extended to a real backend/API.

---

**Jobify** — making job discovery and hiring feel simple, fast, and human.
