The MLRIT Campus Placement Management System is a full-stack web application developed using Java, Spring Boot, React, and MySQL. It provides separate dashboards for administrators and students. Administrators can manage students, companies, placement drives, applications, interviews, announcements, and verified placement records. Students can explore placement opportunities, apply for eligible drives, track applications, view interview schedules, and update their profiles. The application also includes rule-based career-readiness scoring, candidate shortlisting, and placement report generation. Its main purpose is to make campus recruitment more organized, efficient, transparent, and accessible.
The MLRIT Campus Placement Management System is a full-stack web application developed to digitize campus recruitment activities.

The main objective is to simplify and automate the placement process for students and placement administrators.

The application follows a client-server architecture.

The frontend is developed using React 18 and Vite 5.

The backend is developed using Java 21 and Spring Boot 3.4.

MySQL 8 is used as the relational database.

Spring Data JPA and Hibernate are used for database operations.

Maven is used for backend dependency management and project builds.

The application supports two primary roles: Administrator and Student.

Authentication is implemented using secure password hashing and signed bearer tokens.

Passwords are hashed using PBKDF2-HMAC-SHA256 with randomly generated salts.

Authentication tokens are signed using HMAC-SHA256.

Each authentication token has an eight-hour expiration period.

Role-based access control restricts access to authorized resources.

Administrators can access and manage all authorized placement-related information.

Students can access only their own permitted information.

The Admin Dashboard displays student, company, drive, and verified placement statistics.

The Student Management module allows administrators to create, search, update, activate, and deactivate student accounts.

The Company Management module maintains recruiter and company information.

The Placement Drive Management module allows administrators to create and manage recruitment drives.

Administrators can configure academic eligibility requirements for placement drives.

The application evaluates student eligibility based on branch and minimum CGPA.

The Shortlisting module identifies eligible candidates using academic criteria and skill overlap.

The Application Management module allows students to apply for eligible placement drives.

Duplicate applications are prevented by application validation.

Applications for closed or expired drives are rejected.

Branch-ineligible and low-CGPA applications are also rejected.

Administrators can review applications and update their statuses.

The Interview Management module allows administrators to schedule and manage interviews.

Students can view their interview schedules and track interview status.

The Placement Management module allows administrators to record verified placement information.

Students can view their verified placement history.

Legacy placement records marked DEMO are excluded from official placement reports and metrics.

The Announcement Management module allows administrators to publish, edit, and archive announcements.

Students can view announcements relevant to their audience.

The Career Readiness module calculates a transparent readiness score using CGPA and listed technical skills.

The readiness and shortlisting features use rule-based logic rather than trained AI or LLM technology.

The Reports module generates placement statistics and supports CSV export.

REST APIs connect the React frontend with the Spring Boot backend.

All protected API requests require a valid bearer authentication token.

The database stores information about students, companies, placement drives, applications, interviews, and placements.

The demo seeder creates sample students, companies, and drives only when their respective tables are empty.

The seeder does not generate synthetic placement offers.

Hibernate uses the ddl-auto=update configuration to update database schemas without intentionally dropping existing tables.

The backend runs on http://127.0.0.1:8080.

The React frontend runs on http://localhost:5173.

Backend testing is performed using mvn clean test.

Frontend production build verification is performed using npm run build.

The project improves placement management through centralized data, eligibility validation, recruitment tracking, and reporting.

Overall, the system provides an academic foundation for transparent, organized, and efficient campus placement management.
