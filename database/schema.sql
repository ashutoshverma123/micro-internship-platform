-- ============================================================
-- MICRO-INTERNSHIP MARKETPLACE PLATFORM
-- Database Schema — MySQL 8.0+
-- ============================================================

CREATE DATABASE IF NOT EXISTS micro_internship_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE micro_internship_db;

-- ============================================================
-- 1. USERS — Core authentication table
-- ============================================================
CREATE TABLE users (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    email           VARCHAR(255) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    role            ENUM('STUDENT','EMPLOYER','ADMIN') NOT NULL,
    status          ENUM('ACTIVE','SUSPENDED','DEACTIVATED') NOT NULL DEFAULT 'ACTIVE',
    email_verified  BOOLEAN NOT NULL DEFAULT FALSE,
    profile_image   VARCHAR(500) DEFAULT NULL,
    last_login      TIMESTAMP NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_users_email (email),
    INDEX idx_users_role (role),
    INDEX idx_users_status (status)
) ENGINE=InnoDB;

-- ============================================================
-- 2. STUDENTS — Student profile details
-- ============================================================
CREATE TABLE students (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id             BIGINT NOT NULL UNIQUE,
    first_name          VARCHAR(100) NOT NULL,
    last_name           VARCHAR(100) NOT NULL,
    phone               VARCHAR(20) DEFAULT NULL,
    date_of_birth       DATE DEFAULT NULL,
    gender              ENUM('MALE','FEMALE','OTHER','PREFER_NOT_TO_SAY') DEFAULT NULL,
    college_name        VARCHAR(255) DEFAULT NULL,
    degree              VARCHAR(100) DEFAULT NULL,
    branch              VARCHAR(100) DEFAULT NULL,
    graduation_year     INT DEFAULT NULL,
    bio                 TEXT DEFAULT NULL,
    technical_skills    TEXT DEFAULT NULL,
    soft_skills         TEXT DEFAULT NULL,
    experience          TEXT DEFAULT NULL,
    projects            TEXT DEFAULT NULL,
    portfolio_url       VARCHAR(500) DEFAULT NULL,
    github_url          VARCHAR(500) DEFAULT NULL,
    linkedin_url        VARCHAR(500) DEFAULT NULL,
    resume_path         VARCHAR(500) DEFAULT NULL,
    location            VARCHAR(255) DEFAULT NULL,
    availability        ENUM('AVAILABLE','BUSY','NOT_AVAILABLE') DEFAULT 'AVAILABLE',
    profile_completion  INT NOT NULL DEFAULT 0,
    average_rating      DECIMAL(3,2) NOT NULL DEFAULT 0.00,
    total_ratings       INT NOT NULL DEFAULT 0,
    tasks_completed     INT NOT NULL DEFAULT 0,
    created_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_students_user (user_id),
    INDEX idx_students_availability (availability),
    INDEX idx_students_rating (average_rating)
) ENGINE=InnoDB;

-- ============================================================
-- 3. COMPANIES — Employer/startup profiles
-- ============================================================
CREATE TABLE companies (
    id                      BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id                 BIGINT NOT NULL UNIQUE,
    company_name            VARCHAR(255) NOT NULL,
    contact_person_name     VARCHAR(200) NOT NULL,
    phone                   VARCHAR(20) DEFAULT NULL,
    website                 VARCHAR(500) DEFAULT NULL,
    industry                VARCHAR(100) DEFAULT NULL,
    company_size            ENUM('1-10','11-50','51-200','201-500','500+') DEFAULT NULL,
    description             TEXT DEFAULT NULL,
    linkedin_page           VARCHAR(500) DEFAULT NULL,
    logo_path               VARCHAR(500) DEFAULT NULL,
    verification_doc_path   VARCHAR(500) DEFAULT NULL,
    verification_status     ENUM('PENDING','VERIFIED','REJECTED','UNVERIFIED') NOT NULL DEFAULT 'UNVERIFIED',
    verification_notes      TEXT DEFAULT NULL,
    verified_at             TIMESTAMP NULL,
    verified_by             BIGINT DEFAULT NULL,
    location                VARCHAR(255) DEFAULT NULL,
    average_rating_given    DECIMAL(3,2) NOT NULL DEFAULT 0.00,
    tasks_posted            INT NOT NULL DEFAULT 0,
    tasks_completed         INT NOT NULL DEFAULT 0,
    created_at              TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (verified_by) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_companies_user (user_id),
    INDEX idx_companies_verification (verification_status),
    INDEX idx_companies_name (company_name)
) ENGINE=InnoDB;

-- ============================================================
-- 4. CATEGORIES — Task categories
-- ============================================================
CREATE TABLE categories (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    slug        VARCHAR(100) NOT NULL UNIQUE,
    icon        VARCHAR(50) DEFAULT NULL,
    description TEXT DEFAULT NULL,
    is_active   BOOLEAN NOT NULL DEFAULT TRUE,
    sort_order  INT NOT NULL DEFAULT 0,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_categories_slug (slug),
    INDEX idx_categories_active (is_active)
) ENGINE=InnoDB;

-- ============================================================
-- 5. SKILLS — Master skill list
-- ============================================================
CREATE TABLE skills (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    category    VARCHAR(50) DEFAULT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_skills_name (name),
    INDEX idx_skills_category (category)
) ENGINE=InnoDB;

-- ============================================================
-- 6. TASKS — Posted micro-internship tasks
-- ============================================================
CREATE TABLE tasks (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    company_id      BIGINT NOT NULL,
    category_id     BIGINT DEFAULT NULL,
    title           VARCHAR(255) NOT NULL,
    description     TEXT NOT NULL,
    requirements    TEXT DEFAULT NULL,
    deliverables    TEXT DEFAULT NULL,
    budget          DECIMAL(10,2) NOT NULL,
    duration_days   INT NOT NULL DEFAULT 7,
    deadline        DATE NOT NULL,
    difficulty      ENUM('BEGINNER','INTERMEDIATE','ADVANCED','EXPERT') NOT NULL DEFAULT 'INTERMEDIATE',
    positions       INT NOT NULL DEFAULT 1,
    filled_positions INT NOT NULL DEFAULT 0,
    task_type       ENUM('REMOTE','ONSITE','HYBRID') NOT NULL DEFAULT 'REMOTE',
    visibility      ENUM('PUBLIC','PRIVATE','DRAFT') NOT NULL DEFAULT 'PUBLIC',
    status          ENUM('DRAFT','OPEN','IN_PROGRESS','COMPLETED','CLOSED','CANCELLED') NOT NULL DEFAULT 'DRAFT',
    attachments     TEXT DEFAULT NULL,
    views_count     INT NOT NULL DEFAULT 0,
    applications_count INT NOT NULL DEFAULT 0,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL,
    INDEX idx_tasks_company (company_id),
    INDEX idx_tasks_category (category_id),
    INDEX idx_tasks_status (status),
    INDEX idx_tasks_difficulty (difficulty),
    INDEX idx_tasks_deadline (deadline),
    INDEX idx_tasks_budget (budget),
    INDEX idx_tasks_created (created_at)
) ENGINE=InnoDB;

-- ============================================================
-- 7. TASK_SKILLS — Many-to-many tasks <-> skills
-- ============================================================
CREATE TABLE task_skills (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_id     BIGINT NOT NULL,
    skill_id    BIGINT NOT NULL,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE,
    UNIQUE KEY uk_task_skill (task_id, skill_id),
    INDEX idx_task_skills_task (task_id),
    INDEX idx_task_skills_skill (skill_id)
) ENGINE=InnoDB;

-- ============================================================
-- 8. APPLICATIONS — Student applications to tasks
-- ============================================================
CREATE TABLE applications (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_id             BIGINT NOT NULL,
    student_id          BIGINT NOT NULL,
    cover_letter        TEXT DEFAULT NULL,
    why_suitable        TEXT DEFAULT NULL,
    portfolio_links     TEXT DEFAULT NULL,
    resume_path         VARCHAR(500) DEFAULT NULL,
    availability_note   TEXT DEFAULT NULL,
    completion_plan     TEXT DEFAULT NULL,
    status              ENUM('PENDING','SHORTLISTED','SELECTED','REJECTED','WITHDRAWN','ASSIGNED') NOT NULL DEFAULT 'PENDING',
    employer_notes      TEXT DEFAULT NULL,
    applied_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    UNIQUE KEY uk_task_student (task_id, student_id),
    INDEX idx_applications_task (task_id),
    INDEX idx_applications_student (student_id),
    INDEX idx_applications_status (status)
) ENGINE=InnoDB;

-- ============================================================
-- 9. TASK_ASSIGNMENTS — Assigned student to task
-- ============================================================
CREATE TABLE task_assignments (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_id         BIGINT NOT NULL,
    student_id      BIGINT NOT NULL,
    application_id  BIGINT NOT NULL,
    status          ENUM('ASSIGNED','IN_PROGRESS','SUBMITTED','REVISION_REQUESTED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'ASSIGNED',
    start_date      DATE DEFAULT NULL,
    due_date        DATE DEFAULT NULL,
    completed_date  DATE DEFAULT NULL,
    employer_notes  TEXT DEFAULT NULL,
    progress        INT NOT NULL DEFAULT 0,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (application_id) REFERENCES applications(id) ON DELETE CASCADE,
    UNIQUE KEY uk_assignment_task_student (task_id, student_id),
    INDEX idx_assignments_task (task_id),
    INDEX idx_assignments_student (student_id),
    INDEX idx_assignments_status (status)
) ENGINE=InnoDB;

-- ============================================================
-- 10. SUBMISSIONS — Work submissions
-- ============================================================
CREATE TABLE submissions (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    assignment_id   BIGINT NOT NULL,
    student_id      BIGINT NOT NULL,
    description     TEXT NOT NULL,
    file_paths      TEXT DEFAULT NULL,
    links           TEXT DEFAULT NULL,
    documentation   TEXT DEFAULT NULL,
    notes           TEXT DEFAULT NULL,
    screenshots     TEXT DEFAULT NULL,
    status          ENUM('DRAFT','SUBMITTED','REVISION_REQUESTED','APPROVED','REJECTED') NOT NULL DEFAULT 'DRAFT',
    feedback        TEXT DEFAULT NULL,
    revision_count  INT NOT NULL DEFAULT 0,
    submitted_at    TIMESTAMP NULL,
    reviewed_at     TIMESTAMP NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (assignment_id) REFERENCES task_assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    INDEX idx_submissions_assignment (assignment_id),
    INDEX idx_submissions_student (student_id),
    INDEX idx_submissions_status (status)
) ENGINE=InnoDB;

-- ============================================================
-- 11. RATINGS — Employer ratings for students
-- ============================================================
CREATE TABLE ratings (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    assignment_id   BIGINT NOT NULL UNIQUE,
    task_id         BIGINT NOT NULL,
    student_id      BIGINT NOT NULL,
    company_id      BIGINT NOT NULL,
    rating          INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    feedback        TEXT DEFAULT NULL,
    recommendation  ENUM('HIGHLY_RECOMMEND','RECOMMEND','NEUTRAL','NOT_RECOMMEND') DEFAULT 'NEUTRAL',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (assignment_id) REFERENCES task_assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
    INDEX idx_ratings_student (student_id),
    INDEX idx_ratings_company (company_id)
) ENGINE=InnoDB;

-- ============================================================
-- 12. CERTIFICATES — Generated certificates
-- ============================================================
CREATE TABLE certificates (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    certificate_number  VARCHAR(50) NOT NULL UNIQUE,
    assignment_id       BIGINT NOT NULL UNIQUE,
    task_id             BIGINT NOT NULL,
    student_id          BIGINT NOT NULL,
    company_id          BIGINT NOT NULL,
    student_name        VARCHAR(200) NOT NULL,
    company_name        VARCHAR(255) NOT NULL,
    task_title          VARCHAR(255) NOT NULL,
    completion_date     DATE NOT NULL,
    qr_code             VARCHAR(500) DEFAULT NULL,
    pdf_path            VARCHAR(500) DEFAULT NULL,
    issued_by           BIGINT DEFAULT NULL,
    status              ENUM('GENERATED','DOWNLOADED','REVOKED') NOT NULL DEFAULT 'GENERATED',
    created_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (assignment_id) REFERENCES task_assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
    FOREIGN KEY (issued_by) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_certificates_student (student_id),
    INDEX idx_certificates_number (certificate_number)
) ENGINE=InnoDB;

-- ============================================================
-- 13. BOOKMARKS — Saved tasks
-- ============================================================
CREATE TABLE bookmarks (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    task_id     BIGINT NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_task_bookmark (user_id, task_id),
    INDEX idx_bookmarks_user (user_id)
) ENGINE=InnoDB;

-- ============================================================
-- 14. NOTIFICATIONS — User notifications
-- ============================================================
CREATE TABLE notifications (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    type        VARCHAR(50) NOT NULL,
    title       VARCHAR(255) NOT NULL,
    message     TEXT NOT NULL,
    link        VARCHAR(500) DEFAULT NULL,
    is_read     BOOLEAN NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_notifications_user (user_id),
    INDEX idx_notifications_read (user_id, is_read),
    INDEX idx_notifications_created (created_at)
) ENGINE=InnoDB;

-- ============================================================
-- 15. MESSAGES — In-app messaging
-- ============================================================
CREATE TABLE messages (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id       BIGINT NOT NULL,
    receiver_id     BIGINT NOT NULL,
    assignment_id   BIGINT DEFAULT NULL,
    subject         VARCHAR(255) DEFAULT NULL,
    content         TEXT NOT NULL,
    is_read         BOOLEAN NOT NULL DEFAULT FALSE,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (assignment_id) REFERENCES task_assignments(id) ON DELETE SET NULL,
    INDEX idx_messages_sender (sender_id),
    INDEX idx_messages_receiver (receiver_id),
    INDEX idx_messages_read (receiver_id, is_read)
) ENGINE=InnoDB;

-- ============================================================
-- 16. PASSWORD_RESET_TOKENS
-- ============================================================
CREATE TABLE password_reset_tokens (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    token       VARCHAR(255) NOT NULL UNIQUE,
    expires_at  TIMESTAMP NOT NULL,
    used        BOOLEAN NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_reset_tokens_token (token),
    INDEX idx_reset_tokens_user (user_id)
) ENGINE=InnoDB;

-- ============================================================
-- 17. REMEMBER_ME_TOKENS — Persistent login
-- ============================================================
CREATE TABLE remember_me_tokens (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    selector    VARCHAR(255) NOT NULL UNIQUE,
    validator   VARCHAR(255) NOT NULL,
    expires_at  TIMESTAMP NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_remember_selector (selector),
    INDEX idx_remember_user (user_id)
) ENGINE=InnoDB;

-- ============================================================
-- 18. ADMIN_LOGS — Admin action audit trail
-- ============================================================
CREATE TABLE admin_logs (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    admin_id    BIGINT NOT NULL,
    action      VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50) DEFAULT NULL,
    entity_id   BIGINT DEFAULT NULL,
    details     TEXT DEFAULT NULL,
    ip_address  VARCHAR(45) DEFAULT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (admin_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_admin_logs_admin (admin_id),
    INDEX idx_admin_logs_action (action),
    INDEX idx_admin_logs_created (created_at)
) ENGINE=InnoDB;

-- ============================================================
-- 19. ACTIVITY_LOGS — User activity tracking
-- ============================================================
CREATE TABLE activity_logs (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    action      VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50) DEFAULT NULL,
    entity_id   BIGINT DEFAULT NULL,
    details     TEXT DEFAULT NULL,
    ip_address  VARCHAR(45) DEFAULT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_activity_user (user_id),
    INDEX idx_activity_action (action),
    INDEX idx_activity_created (created_at)
) ENGINE=InnoDB;

-- ============================================================
-- 20. ANNOUNCEMENTS — Admin announcements
-- ============================================================
CREATE TABLE announcements (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    admin_id    BIGINT NOT NULL,
    title       VARCHAR(255) NOT NULL,
    content     TEXT NOT NULL,
    target_role ENUM('ALL','STUDENT','EMPLOYER') NOT NULL DEFAULT 'ALL',
    priority    ENUM('LOW','NORMAL','HIGH','URGENT') NOT NULL DEFAULT 'NORMAL',
    is_active   BOOLEAN NOT NULL DEFAULT TRUE,
    starts_at   TIMESTAMP NULL,
    expires_at  TIMESTAMP NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (admin_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_announcements_active (is_active),
    INDEX idx_announcements_target (target_role)
) ENGINE=InnoDB;

-- ============================================================
-- END OF SCHEMA
-- ============================================================
