# MLRIT Smart Placement Management System

A full-stack campus-placement management application built with **Java 21, Spring Boot 3.4, Spring Data JPA, MySQL 8, React 18 and Vite 5**. This package continues the uploaded MLRIT project and retains the existing database defaults and API/UI ports.

> **Data integrity:** the demo seeder creates sample students, companies and drives only when those tables are empty. It no longer creates synthetic placement offers. Any older rows marked `DEMO` are excluded from student placement history, placement-rate metrics and reports. Replace all demo records with authorized institutional data before using this for real placement operations.

## Included modules

### Authentication and access control
- Admin and student sign-in.
- PBKDF2-HMAC-SHA256 password hashing with a fresh random salt.
- Signed HMAC-SHA256 bearer tokens with an eight-hour expiry.
- Role-aware API access; students can access only their own profile, applications, interview schedule, placement history and readiness endpoint.
- Disabled student accounts are rejected on subsequent API requests.
- Password changes increment the account token version, invalidating previous sessions.

### Admin workspace
- Dashboard totals and verified placement metrics.
- Student directory: create, search, edit, activate/deactivate and guarded delete.
- Recruiter/company directory: create, edit and guarded delete.
- Placement drives: create, update status, shortlist by eligibility/skill overlap and guarded delete.
- Application review and status updates.
- Interview scheduling, status updates and delete.
- Verified placement recording and delete.
- Announcements: publish, edit and archive.
- Placement reports and CSV export.

### Student workspace
- View company and placement-drive information.
- Apply to eligible drives; duplicate, closed, expired, branch-ineligible and CGPA-ineligible applications are rejected.
- Track application status, interviews and verified placement history.
- Update contact/profile details, skills and resume/LinkedIn/GitHub links.
- View announcements and career-readiness guidance.

### Career-readiness and shortlisting
- Transparent readiness score using CGPA and listed skills.
- Drive candidate shortlist based on branch, minimum CGPA and required-skill overlap.
- These are **rule-based decision-support tools, not an LLM, trained AI model, or automated hiring decision**. A human placement team must review candidates fairly.

## Requirements

- JDK 21 (set `JAVA_HOME` to the JDK 21 installation).
- Apache Maven 3.9+ (the project was previously run with Maven 3.10).
- Node.js 20+ and npm 10+.
- MySQL 8.x.
- Windows 10/11 for the supplied `.bat` launch scripts.

## Existing local defaults

| Setting | Default |
|---|---|
| MySQL database | `mlrit_placement_db` |
| MySQL host/port | `127.0.0.1:1306` |
| MySQL user | `mlrit_app` |
| Spring Boot API | `http://127.0.0.1:8080` |
| React/Vite | `http://localhost:5173` |

If your current working database uses different settings, keep those settings and override `DB_URL`, `DB_USERNAME` and `DB_PASSWORD`; do not reset or recreate your database just to match the defaults.

## Safe setup on Windows

### 1. Back up the existing database first

From CMD (adjust the database port/name if your local settings differ):

```bat
mysqldump --protocol=TCP -h 127.0.0.1 -P 1306 -u root -p mlrit_placement_db > mlrit_placement_backup.sql
```

Do not run a destructive database reset. Hibernate is configured with `ddl-auto=update`, so it adds/updates schema objects without dropping the existing tables. Still, keep the backup.

### 2. Configure database credentials

The optional `database-setup.sql` is for a MySQL root session and creates/grants the local `mlrit_app` account. It uses the documented development password `MlritApp#2026`; **do not run it if your existing app account already works**, because it resets that account's password.

If your existing DB password is different, open CMD and set it for the backend process:

```bat
set DB_URL=jdbc:mysql://127.0.0.1:1306/mlrit_placement_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
set DB_USERNAME=mlrit_app
set DB_PASSWORD=YOUR_EXISTING_MYSQL_PASSWORD
set APP_TOKEN_SECRET=replace-with-a-random-secret-at-least-32-characters-long
```

Use the actual URL, username, password and token secret already configured on your machine. Do not paste passwords into chat or commit them to source control.

### 3. Start the backend

```bat
cd backend
mvn clean test
mvn spring-boot:run
```

Open `http://127.0.0.1:8080/api/health`. A `200` response with `status: UP` confirms the API process is running; verify the Spring console also shows a successful MySQL connection.

### 4. Start the frontend in a second CMD window

```bat
cd frontend
npm ci
npm run dev
```

Open `http://localhost:5173`.

Alternatively, use `RUN-BACKEND.bat`, `RUN-FRONTEND.bat` or `START-ALL.bat` from the project root. Keep both server windows open. `CHECK-BACKEND.bat` checks the health endpoint, and `BACKUP-DATABASE.bat` creates a dated database backup.

## Demo sign-in accounts

These accounts are for a local demonstration only:

- Admin: `admin` / `Admin@123`
- Student: `22A91A0501` / `Student@123` (only if that seeded roll number exists in your database)

On first startup, the seeder creates a hashed admin account if missing and creates a student account for any existing student that has no account. Newly added students receive the initial password `Student@123`. **Change every demo/default password before entering real student information.** The token secret must also be replaced for any deployment.

## API overview

Except `/api/auth/login` and `/api/health`, endpoints require `Authorization: Bearer <token>`.

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/login` | Public |
| POST | `/api/auth/change-password` | Authenticated |
| GET | `/api/health` | Public |
| GET/POST/PUT/DELETE | `/api/students[/{id}]` | Admin; student can read/update own profile |
| PATCH | `/api/students/{id}/account-status` | Admin |
| GET/POST/PUT/DELETE | `/api/companies[/{id}]` | Authenticated read; Admin writes |
| GET/POST/PUT/DELETE | `/api/drives[/{id}]` | Authenticated read; Admin writes |
| POST | `/api/applications/{driveId}/{studentId}` | Student owns account |
| GET | `/api/applications` | Admin |
| GET | `/api/applications/student/{studentId}` | Own student / Admin |
| PATCH | `/api/applications/{id}/status` | Admin |
| GET/POST/PUT/DELETE | `/api/interviews[/{id}]` | Admin |
| GET | `/api/interviews/student/{studentId}` | Own student / Admin |
| GET/POST/PUT/DELETE | `/api/announcements[/{id}]` | Admin writes; audience-filtered reads |
| GET/POST/DELETE | `/api/placements[/{id}]` | Admin |
| GET | `/api/placements/student/{studentId}` | Own student / Admin |
| GET | `/api/dashboard` | Admin |
| GET | `/api/reports/placements` | Admin |
| GET | `/api/ai/readiness/{studentId}` | Own student / Admin |
| GET | `/api/ai/shortlist/{driveId}` | Admin |

## Verification checklist

1. Run `mvn clean test` in `backend` and `npm ci && npm run build` in `frontend`.
2. Start both servers and verify `/api/health` and the browser login page.
3. Sign in as Admin and Student.
4. Confirm a student token receives `403` on Admin-only endpoints and `401` after logout/password change/disablement when the token is reused.
5. Test student/company/drive create, edit and guarded delete; do not delete real records.
6. Apply as an eligible student; verify duplicate, closed, expired, wrong-branch and low-CGPA applications are rejected.
7. Update an application, schedule/update an interview, record a placement, publish/edit/archive an announcement and export the report.
8. Compare dashboard/report totals with the database and verify that `DEMO` placement rows are not counted.

See `FINAL-TEST-CHECKLIST.md` for detailed manual checks.

## Known integration work before production

- The readiness and shortlist logic is explainable heuristic scoring, not a trained model or LLM integration.
- Resume URLs/profile metadata are supported, but secure resume file upload, malware scanning, PDF/DOCX extraction and structured resume parsing are not included.
- Announcements are in-app only; no email/SMS/push provider is connected.
- No institution SSO, HR/recruiter external integration, production audit trail, rate limiting, deployment pipeline or formal privacy/security assessment is included.
- The application has not been tested against your exact Windows/MySQL instance from this build environment. Run the build and workflow checklist locally before treating it as finished.

This is a feature-complete academic project foundation, not a production-certified placement platform.
