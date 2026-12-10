# MLRIT Placement Management - Verification Checklist

A Vite `ready` message confirms only the React development server. A successful Spring Boot startup confirms the API connected during startup, but neither proves that every user workflow works.

## Build and database safety
- [ ] Back up `mlrit_placement_db` before applying schema updates.
- [ ] Confirm MySQL is listening on the configured host/port.
- [ ] Run `mvn clean test` in `backend`.
- [ ] Run `npm ci` and `npm run build` in `frontend`.
- [ ] Start Spring Boot and verify `/api/health` and the MySQL connection log.
- [ ] Start Vite and open `http://localhost:5173`.

## Authentication and authorization
- [ ] Admin and Student can sign in.
- [ ] Invalid credentials return 401.
- [ ] Missing, expired, disabled-account and password-changed tokens return 401.
- [ ] Student calling an Admin-only endpoint returns 403.
- [ ] Student A cannot read/update Student B's profile or applications.
- [ ] Password change requires the current password and invalidates the previous token.

## Admin workflows
- [ ] Create, search, edit, activate/deactivate and guarded-delete a student.
- [ ] Create, edit and guarded-delete an unreferenced company.
- [ ] Create, edit status and guarded-delete an unreferenced drive.
- [ ] Review applications and update application status.
- [ ] Schedule, update and delete an interview.
- [ ] Record and delete a placement record.
- [ ] Publish, edit and archive an announcement.
- [ ] Generate an eligibility/skill-overlap shortlist and inspect the explanation.
- [ ] Export the placement CSV and open it in Excel.

## Student workflows
- [ ] View drives and eligibility criteria.
- [ ] Apply to an eligible open drive.
- [ ] Confirm duplicate, expired, closed, wrong-branch and low-CGPA applications are rejected.
- [ ] Track application status and interview schedules.
- [ ] Update contact/profile information and resume/profile links.
- [ ] View announcements and readiness guidance.

## Data quality and deployment
- [ ] Verify all metrics against SQL queries.
- [ ] Confirm synthetic students/companies/drives are replaced or clearly labelled.
- [ ] Confirm older `DEMO` placement rows are excluded from verified placement metrics.
- [ ] Change all demo passwords and set a unique `APP_TOKEN_SECRET`.
- [ ] Use HTTPS, secret management, backups, access logging, rate limiting and a privacy/security review before production use.

## Explicit limitations
- AI readiness/shortlisting is a rule-based heuristic, not a trained AI/LLM model.
- Secure resume upload, malware scanning and PDF/DOCX extraction are not included.
- No external email/SMS/push provider is configured.
- The local Windows/MySQL workflow still needs to be verified by running this checklist on the target machine.
