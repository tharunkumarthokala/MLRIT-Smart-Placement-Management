# Project build status

## Implemented in this source package

- React Admin and Student portals.
- Spring Boot REST API and MySQL/JPA persistence.
- Password hashing, signed expiring bearer tokens, role/ownership checks, account-disable checks and password-change token invalidation.
- CRUD workflows for students, companies, drives, interviews, announcements and placement records; application review/status updates.
- Drive eligibility validation, duplicate-application prevention and guarded deletes.
- Placement dashboard/report calculations that exclude records explicitly marked `DEMO`.
- CSV export with spreadsheet-formula prefix protection.
- Windows launch, health-check and database-backup scripts.
- Security unit tests for password hashing and token claims.

## Checks performed while preparing this package

- React JSX and Vite configuration parsed successfully with Babel's parser.
- Java source was passed through the JDK compiler's parser; no Java syntax diagnostics were found.
- A full Maven compile/test could not be run here because Maven and the Spring dependency cache are not available in this build environment.
- A full Vite production build could not be completed here because the uploaded Windows `node_modules` tree does not contain the Linux Rollup native optional package. The package includes the lockfile; run `npm ci` on Windows to install the correct Windows native dependency and then `npm run build`.
- The final workflow still needs to be tested against the user's own Windows/MySQL instance. Follow `FINAL-TEST-CHECKLIST.md`.

## Not included / external configuration required

- A trained AI model or LLM API integration.
- Secure resume file upload, malware scanning and PDF/DOCX parsing.
- Email, SMS or push notifications.
- Institution SSO, production audit trail, rate limiting, deployment automation and formal security/privacy certification.

Do not describe the current readiness score as an AI prediction or use demo records as verified institutional placement statistics.
