-- ============================================================
-- MICRO-INTERNSHIP MARKETPLACE PLATFORM
-- Seed Data
-- ============================================================

USE micro_internship_db;

-- ============================================================
-- Default Admin Account
-- Password: admin123 (BCrypt hash)
-- ============================================================
INSERT INTO users (email, password_hash, role, status, email_verified)
VALUES ('admin@microintern.com', '$2a$12$LJ3m4ys3PxGCSbEig0gJ7urSNXBMPhCyRe10BGSE1Ql3lypXiQzOW', 'ADMIN', 'ACTIVE', TRUE);

-- ============================================================
-- Categories
-- ============================================================
INSERT INTO categories (name, slug, icon, description, sort_order) VALUES
('Web Development',      'web-development',      'code',         'Frontend, backend, and full-stack web development tasks', 1),
('Mobile Development',   'mobile-development',    'smartphone',   'iOS, Android, and cross-platform mobile app development', 2),
('UI/UX Design',         'ui-ux-design',          'palette',      'User interface design, prototyping, and user research', 3),
('Data Science',         'data-science',           'bar_chart',    'Data analysis, machine learning, and AI tasks', 4),
('Digital Marketing',    'digital-marketing',      'campaign',     'SEO, social media, content marketing, and advertising', 5),
('Content Writing',      'content-writing',        'edit',         'Blog posts, copywriting, technical writing, and documentation', 6),
('Graphic Design',       'graphic-design',         'brush',        'Logo design, branding, illustrations, and visual content', 7),
('Video Production',     'video-production',       'videocam',     'Video editing, animation, and motion graphics', 8),
('Cloud & DevOps',       'cloud-devops',           'cloud',        'AWS, Azure, Docker, CI/CD, and infrastructure tasks', 9),
('Cybersecurity',        'cybersecurity',          'security',     'Security auditing, penetration testing, and compliance', 10),
('Database Management',  'database-management',    'storage',      'Database design, optimization, and administration', 11),
('Research & Analysis',  'research-analysis',      'search',       'Market research, competitor analysis, and academic research', 12);

-- ============================================================
-- Skills
-- ============================================================
INSERT INTO skills (name, category) VALUES
-- Programming Languages
('Java', 'Programming'), ('Python', 'Programming'), ('JavaScript', 'Programming'),
('TypeScript', 'Programming'), ('C++', 'Programming'), ('C#', 'Programming'),
('PHP', 'Programming'), ('Ruby', 'Programming'), ('Go', 'Programming'),
('Swift', 'Programming'), ('Kotlin', 'Programming'), ('Rust', 'Programming'),

-- Web Technologies
('HTML5', 'Web'), ('CSS3', 'Web'), ('React', 'Web'), ('Angular', 'Web'),
('Vue.js', 'Web'), ('Node.js', 'Web'), ('Express.js', 'Web'),
('Spring Boot', 'Web'), ('Django', 'Web'), ('Flask', 'Web'),
('Laravel', 'Web'), ('Next.js', 'Web'), ('Tailwind CSS', 'Web'),

-- Mobile
('React Native', 'Mobile'), ('Flutter', 'Mobile'), ('Android SDK', 'Mobile'),
('iOS Development', 'Mobile'), ('Xamarin', 'Mobile'),

-- Database
('MySQL', 'Database'), ('PostgreSQL', 'Database'), ('MongoDB', 'Database'),
('Redis', 'Database'), ('Firebase', 'Database'), ('Oracle DB', 'Database'),

-- Cloud & DevOps
('AWS', 'Cloud'), ('Azure', 'Cloud'), ('Google Cloud', 'Cloud'),
('Docker', 'Cloud'), ('Kubernetes', 'Cloud'), ('Jenkins', 'Cloud'),
('Git', 'Cloud'), ('CI/CD', 'Cloud'),

-- Data Science
('Machine Learning', 'Data Science'), ('Deep Learning', 'Data Science'),
('TensorFlow', 'Data Science'), ('PyTorch', 'Data Science'),
('Pandas', 'Data Science'), ('NumPy', 'Data Science'),
('Data Visualization', 'Data Science'), ('R', 'Data Science'),

-- Design
('Figma', 'Design'), ('Adobe XD', 'Design'), ('Photoshop', 'Design'),
('Illustrator', 'Design'), ('Sketch', 'Design'), ('UI Design', 'Design'),
('UX Research', 'Design'), ('Wireframing', 'Design'),

-- Marketing
('SEO', 'Marketing'), ('Google Analytics', 'Marketing'),
('Social Media Marketing', 'Marketing'), ('Content Strategy', 'Marketing'),
('Email Marketing', 'Marketing'), ('PPC Advertising', 'Marketing'),

-- Soft Skills
('Communication', 'Soft Skill'), ('Teamwork', 'Soft Skill'),
('Problem Solving', 'Soft Skill'), ('Leadership', 'Soft Skill'),
('Time Management', 'Soft Skill'), ('Critical Thinking', 'Soft Skill'),
('Presentation', 'Soft Skill'), ('Project Management', 'Soft Skill');

-- ============================================================
-- Demo Student Account
-- Password: student123
-- ============================================================
INSERT INTO users (email, password_hash, role, status, email_verified)
VALUES ('student@demo.com', '$2a$12$LJ3m4ys3PxGCSbEig0gJ7urSNXBMPhCyRe10BGSE1Ql3lypXiQzOW', 'STUDENT', 'ACTIVE', TRUE);

INSERT INTO students (user_id, first_name, last_name, phone, college_name, degree, branch, graduation_year, bio, technical_skills, soft_skills, location, availability, profile_completion)
VALUES (
    (SELECT id FROM users WHERE email = 'student@demo.com'),
    'Arjun', 'Sharma', '+91-9876543210',
    'IIT Delhi', 'B.Tech', 'Computer Science', 2026,
    'Passionate full-stack developer with experience in building scalable web applications. Interested in AI/ML and cloud computing.',
    'Java,Python,JavaScript,React,Node.js,MySQL,Git,Docker',
    'Communication,Teamwork,Problem Solving,Leadership',
    'New Delhi, India', 'AVAILABLE', 75
);

-- ============================================================
-- Demo Employer Account
-- Password: employer123
-- ============================================================
INSERT INTO users (email, password_hash, role, status, email_verified)
VALUES ('employer@demo.com', '$2a$12$LJ3m4ys3PxGCSbEig0gJ7urSNXBMPhCyRe10BGSE1Ql3lypXiQzOW', 'EMPLOYER', 'ACTIVE', TRUE);

INSERT INTO companies (user_id, company_name, contact_person_name, phone, website, industry, company_size, description, verification_status, location)
VALUES (
    (SELECT id FROM users WHERE email = 'employer@demo.com'),
    'TechVenture Labs', 'Priya Patel', '+91-9876543211',
    'https://techventurelabs.com', 'Technology', '11-50',
    'We are a fast-growing tech startup focused on building innovative SaaS products. We love working with talented students and giving them real-world experience.',
    'VERIFIED', 'Bangalore, India'
);

-- ============================================================
-- Demo Tasks
-- ============================================================
INSERT INTO tasks (company_id, category_id, title, description, requirements, deliverables, budget, duration_days, deadline, difficulty, positions, status, visibility)
VALUES
(
    (SELECT id FROM companies WHERE company_name = 'TechVenture Labs'),
    (SELECT id FROM categories WHERE slug = 'web-development'),
    'Build a Responsive Landing Page',
    'We need a modern, responsive landing page for our new SaaS product. The page should follow our brand guidelines and include hero section, features, pricing, and contact form.',
    'Strong HTML/CSS skills, JavaScript proficiency, experience with responsive design, familiarity with modern UI frameworks.',
    'Complete HTML/CSS/JS source code, responsive across all devices, optimized images, clean code with documentation.',
    5000.00, 7, DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'INTERMEDIATE', 2, 'OPEN', 'PUBLIC'
),
(
    (SELECT id FROM companies WHERE company_name = 'TechVenture Labs'),
    (SELECT id FROM categories WHERE slug = 'mobile-development'),
    'Develop a React Native Mobile App Prototype',
    'Create a working prototype for our food delivery mobile application. The app should include user registration, restaurant listing, menu browsing, and cart functionality.',
    'React Native experience, JavaScript/TypeScript, API integration skills, understanding of mobile UX patterns.',
    'Working React Native app with screens, navigation, and basic functionality. Source code on GitHub.',
    15000.00, 14, DATE_ADD(CURDATE(), INTERVAL 45 DAY), 'ADVANCED', 1, 'OPEN', 'PUBLIC'
),
(
    (SELECT id FROM companies WHERE company_name = 'TechVenture Labs'),
    (SELECT id FROM categories WHERE slug = 'data-science'),
    'Customer Churn Prediction Model',
    'Analyze our customer data and build a machine learning model to predict customer churn. Provide actionable insights and recommendations.',
    'Python, Pandas, Scikit-learn, data visualization, statistical analysis, experience with classification models.',
    'Jupyter notebook with analysis, trained model, performance metrics, and a summary report with recommendations.',
    8000.00, 10, DATE_ADD(CURDATE(), INTERVAL 35 DAY), 'ADVANCED', 1, 'OPEN', 'PUBLIC'
),
(
    (SELECT id FROM companies WHERE company_name = 'TechVenture Labs'),
    (SELECT id FROM categories WHERE slug = 'ui-ux-design'),
    'Design a Dashboard UI Kit',
    'Design a comprehensive UI kit for our analytics dashboard. Should include components for charts, tables, forms, navigation, and data cards.',
    'Figma proficiency, understanding of design systems, experience with dashboard/data visualization design.',
    'Figma file with complete UI kit, component library, style guide, and responsive variants.',
    6000.00, 10, DATE_ADD(CURDATE(), INTERVAL 25 DAY), 'INTERMEDIATE', 2, 'OPEN', 'PUBLIC'
),
(
    (SELECT id FROM companies WHERE company_name = 'TechVenture Labs'),
    (SELECT id FROM categories WHERE slug = 'content-writing'),
    'Write Technical Blog Posts',
    'Write 5 technical blog posts about cloud computing, DevOps practices, and modern web development. Each post should be 1500-2000 words.',
    'Strong technical writing skills, understanding of cloud/DevOps/web dev topics, SEO knowledge, ability to explain complex concepts simply.',
    '5 blog posts in Markdown format, SEO-optimized, with relevant images and code snippets.',
    3000.00, 14, DATE_ADD(CURDATE(), INTERVAL 40 DAY), 'BEGINNER', 3, 'OPEN', 'PUBLIC'
);

-- Add skills to tasks
INSERT INTO task_skills (task_id, skill_id)
SELECT t.id, s.id FROM tasks t, skills s
WHERE t.title = 'Build a Responsive Landing Page' AND s.name IN ('HTML5', 'CSS3', 'JavaScript', 'Tailwind CSS');

INSERT INTO task_skills (task_id, skill_id)
SELECT t.id, s.id FROM tasks t, skills s
WHERE t.title = 'Develop a React Native Mobile App Prototype' AND s.name IN ('React Native', 'JavaScript', 'TypeScript');

INSERT INTO task_skills (task_id, skill_id)
SELECT t.id, s.id FROM tasks t, skills s
WHERE t.title = 'Customer Churn Prediction Model' AND s.name IN ('Python', 'Machine Learning', 'Pandas', 'Data Visualization');

INSERT INTO task_skills (task_id, skill_id)
SELECT t.id, s.id FROM tasks t, skills s
WHERE t.title = 'Design a Dashboard UI Kit' AND s.name IN ('Figma', 'UI Design', 'Wireframing');

INSERT INTO task_skills (task_id, skill_id)
SELECT t.id, s.id FROM tasks t, skills s
WHERE t.title = 'Write Technical Blog Posts' AND s.name IN ('Content Strategy', 'SEO');

-- ============================================================
-- END OF SEED DATA
-- ============================================================
