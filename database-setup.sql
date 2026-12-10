-- Run as MySQL root. This matches the project's local defaults.
-- Existing databases and tables are preserved.
CREATE DATABASE IF NOT EXISTS mlrit_placement_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'mlrit_app'@'localhost' IDENTIFIED BY 'MlritApp#2026';
ALTER USER 'mlrit_app'@'localhost' IDENTIFIED BY 'MlritApp#2026';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES ON mlrit_placement_db.* TO 'mlrit_app'@'localhost';
CREATE USER IF NOT EXISTS 'mlrit_app'@'127.0.0.1' IDENTIFIED BY 'MlritApp#2026';
ALTER USER 'mlrit_app'@'127.0.0.1' IDENTIFIED BY 'MlritApp#2026';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES ON mlrit_placement_db.* TO 'mlrit_app'@'127.0.0.1';
FLUSH PRIVILEGES;
