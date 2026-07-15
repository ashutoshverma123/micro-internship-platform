# MicroIntern - Micro-Internship Marketplace

MicroIntern is a web-based marketplace designed to connect students with startups/employers through short-term, paid micro-internships. This platform allows students to gain real-world experience and build their portfolios, while employers can outsource bite-sized projects to eager talent.

---

## 🚀 Features

### For Students
- **Browse & Search Tasks:** Search micro-internships by categories, skills, or payment amount.
- **Bookmarks & Applications:** Save tasks of interest and submit applications with custom proposals.
- **Student Dashboard:** Track application statuses (applied, accepted, completed) and active task assignments.
- **Submissions & Feedback:** Submit work deliverables directly through the platform and receive ratings/reviews from employers.
- **Certificates:** Earn auto-generated certificates upon successful completion of tasks.

### For Employers / Startups
- **Post Micro-Internships:** Define scope, requirements, duration, and stipends for short-term tasks.
- **Manage Applicants:** Review student profiles, resumes, and project proposals to select the best fit.
- **Track Assignments:** Monitor active tasks, review student submissions, and mark tasks as completed.
- **Ratings & Reviews:** Provide constructive feedback and ratings to student freelancers.

### System & Security
- **Authentication & Authorization:** Secure signup and login for students, employers, and administrators.
- **CSRF & XSS Protection:** Built-in security filters to protect forms and sanitize user inputs.
- **Database Connection Pooling:** Optimized database performance using a custom database connection pool.

---

## 🛠️ Tech Stack

- **Backend:** Java Servlets, JSP (JavaServer Pages), JSTL (JSP Standard Tag Library)
- **Database:** MySQL
- **Build Tool:** Maven
- **Server:** Apache Tomcat (Embedded Tomcat 7 via Maven plugin for development)
- **Frontend:** Vanilla HTML, CSS, JavaScript (Responsive layout with curated CSS design systems)

---

## 📋 Prerequisites

Before running the application, make sure you have:
1. **Java Development Kit (JDK) 11** installed.
2. **Apache Maven** installed.
3. **MySQL Server** installed and running locally.

---

## ⚙️ Setup & Installation

### 1. Database Setup
Log into your MySQL server and run the provided SQL scripts in the `database` folder to initialize the schema and seed mock data:

```bash
# Create database and tables
mysql -u root -p < database/schema.sql

# Seed initial data (categories, sample users, tasks, and reviews)
mysql -u root -p < database/seed_data.sql
```

### 2. Configuration
Copy the configuration template to create your active properties file:
1. Go to `src/main/resources/`
2. Duplicate `db.properties.example` and rename the copy to `db.properties`.
3. Update the database credentials (`db.username` and `db.password`) to match your local MySQL configuration:

```properties
db.username=your_mysql_username
db.password=your_mysql_password
```

### 3. Run Locally
You can run the web application using the embedded Tomcat server via Maven. Execute the following command from the root directory of the project:

```bash
mvn tomcat7:run
```

Once started, the application will be accessible at:
👉 **[http://localhost:8080/micro-internship](http://localhost:8080/micro-internship)**

---

## 📂 Project Structure

```text
├── database/                   # SQL scripts for database schema and seed data
│   ├── schema.sql
│   └── seed_data.sql
├── src/
│   └── main/
│       ├── java/               # Java source code
│       │   └── com/microintern/
│       │       ├── controller/ # Servlets managing HTTP requests
│       │       ├── dao/        # Data Access Objects (MySQL integration)
│       │       ├── filter/     # Security and encoding filters (CSRF, XSS)
│       │       ├── listener/   # Servlet context lifecycle listeners
│       │       ├── model/      # Plain Old Java Objects (POJOs) representing DB tables
│       │       └── util/       # Utility classes (DB connection pool, password hashing)
│       ├── resources/          # Configuration resources (db.properties)
│       └── webapp/             # Web assets and views
│           ├── assets/         # CSS, JS, and image assets
│           └── WEB-INF/        # Secure web configuration and JSP views
│               ├── views/      # JSP templates (Student, Employer, Admin views)
│               └── web.xml     # Deployment descriptor
├── pom.xml                     # Maven project specification & dependencies
└── README.md                   # Project documentation
```

---

## 🔒 Security Measures
- **Password Hashing:** Uses BCrypt encryption to hash passwords securely before storing them in the database.
- **Session Management:** Restricts access to student, employer, and admin areas using custom Java Filters (`AuthenticationFilter`).
- **CSRF Token Verification:** Protects state-modifying actions via standard token validation rules.
- **XSS Sanitization:** Sanitizes HTML input parameters to mitigate Cross-Site Scripting threats.
