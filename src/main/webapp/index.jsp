<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Micro-Internship Marketplace — Connect with top startups, complete real-world tasks, earn certificates and build your career. Join thousands of students and startups today.">
    <meta name="keywords" content="micro internship, student internship, startup hiring, freelance tasks, certificates">
    <meta name="author" content="MicroIntern">
    <title>MicroIntern — Launch Your Career with Micro-Internships</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/landing.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>

    <!-- ═══════════════════════════════════════════════════════
         NAVIGATION
         ═══════════════════════════════════════════════════════ -->
    <nav class="landing-nav" id="mainNav">
        <div class="nav-inner">
            <a href="${pageContext.request.contextPath}/" class="nav-logo">
                <div class="nav-logo-icon">
                    <span class="material-symbols-rounded">rocket_launch</span>
                </div>
                <span class="nav-logo-text">Micro<span>Intern</span></span>
            </a>

            <div class="nav-links" id="navLinks">
                <a href="#features" class="nav-link">Features</a>
                <a href="#how-it-works" class="nav-link">How It Works</a>
                <a href="#stats" class="nav-link">Stats</a>
                <a href="#testimonials" class="nav-link">Testimonials</a>
                <a href="#faq" class="nav-link">FAQ</a>
            </div>

            <div class="nav-actions">
                <a href="${pageContext.request.contextPath}/login" class="btn btn-ghost">Log In</a>
                <a href="${pageContext.request.contextPath}/register" class="btn btn-primary">Get Started</a>
            </div>

            <button class="nav-toggle" id="navToggle" aria-label="Toggle navigation">
                <span></span>
                <span></span>
                <span></span>
            </button>
        </div>

        <!-- Mobile Nav -->
        <div class="nav-mobile" id="navMobile">
            <a href="#features" class="nav-link">Features</a>
            <a href="#how-it-works" class="nav-link">How It Works</a>
            <a href="#stats" class="nav-link">Stats</a>
            <a href="#testimonials" class="nav-link">Testimonials</a>
            <a href="#faq" class="nav-link">FAQ</a>
            <div class="nav-actions">
                <a href="${pageContext.request.contextPath}/login" class="btn btn-secondary w-full">Log In</a>
                <a href="${pageContext.request.contextPath}/register" class="btn btn-primary w-full">Get Started Free</a>
            </div>
        </div>
    </nav>

    <!-- ═══════════════════════════════════════════════════════
         HERO SECTION
         ═══════════════════════════════════════════════════════ -->
    <section class="hero" id="hero">
        <div class="hero-bg"></div>
        <div class="hero-shapes">
            <div class="hero-shape hero-shape-1"></div>
            <div class="hero-shape hero-shape-2"></div>
            <div class="hero-shape hero-shape-3"></div>
        </div>

        <div class="container hero-content">
            <div class="hero-text">
                <div class="hero-badge">
                    <span class="hero-badge-dot"></span>
                    <span>Platform is live — Join 10,000+ students</span>
                </div>

                <h1>
                    Launch Your Career with
                    <span class="gradient-text">Micro-Internships</span>
                </h1>

                <p class="hero-description">
                    Connect with innovative startups, complete real-world tasks, earn professional certificates, and build a portfolio that stands out. Your career journey starts here.
                </p>

                <div class="hero-cta">
                    <a href="${pageContext.request.contextPath}/register?role=student" class="btn btn-primary btn-lg">
                        <span class="material-symbols-rounded">school</span>
                        I'm a Student
                    </a>
                    <a href="${pageContext.request.contextPath}/register?role=employer" class="btn btn-secondary btn-lg">
                        <span class="material-symbols-rounded">business</span>
                        I'm a Startup
                    </a>
                </div>

                <div class="hero-stats">
                    <div class="hero-stat">
                        <div class="hero-stat-value" data-count="10000">10,000+</div>
                        <div class="hero-stat-label">Active Students</div>
                    </div>
                    <div class="hero-stat">
                        <div class="hero-stat-value" data-count="500">500+</div>
                        <div class="hero-stat-label">Verified Startups</div>
                    </div>
                    <div class="hero-stat">
                        <div class="hero-stat-value" data-count="95">95%</div>
                        <div class="hero-stat-label">Success Rate</div>
                    </div>
                </div>
            </div>

            <div class="hero-visual">
                <div class="hero-visual-card">
                    <div class="hero-visual-header">
                        <div class="hero-visual-dots">
                            <div class="hero-visual-dot"></div>
                            <div class="hero-visual-dot"></div>
                            <div class="hero-visual-dot"></div>
                        </div>
                        <span class="text-xs text-tertiary font-medium">Latest Opportunities</span>
                    </div>

                    <div class="hero-task-card">
                        <div class="hero-task-title">Build a Responsive Landing Page</div>
                        <div class="hero-task-meta">
                            <span>TechVenture Labs</span>
                            <span>•</span>
                            <span class="hero-task-budget">₹5,000</span>
                            <span>•</span>
                            <span>7 days</span>
                        </div>
                        <div class="hero-task-tags">
                            <span class="tag tag-primary">HTML5</span>
                            <span class="tag tag-primary">CSS3</span>
                            <span class="tag tag-primary">JS</span>
                        </div>
                    </div>

                    <div class="hero-task-card">
                        <div class="hero-task-title">React Native Mobile App Prototype</div>
                        <div class="hero-task-meta">
                            <span>InnovateTech</span>
                            <span>•</span>
                            <span class="hero-task-budget">₹15,000</span>
                            <span>•</span>
                            <span>14 days</span>
                        </div>
                        <div class="hero-task-tags">
                            <span class="tag tag-primary">React Native</span>
                            <span class="tag tag-primary">TypeScript</span>
                        </div>
                    </div>

                    <div class="hero-task-card">
                        <div class="hero-task-title">Customer Churn Prediction Model</div>
                        <div class="hero-task-meta">
                            <span>DataDriven Inc.</span>
                            <span>•</span>
                            <span class="hero-task-budget">₹8,000</span>
                            <span>•</span>
                            <span>10 days</span>
                        </div>
                        <div class="hero-task-tags">
                            <span class="tag tag-primary">Python</span>
                            <span class="tag tag-primary">ML</span>
                        </div>
                    </div>
                </div>

                <!-- Floating cards -->
                <div class="hero-float-card hero-float-card-1">
                    <div class="hero-float-icon" style="background: var(--success-light); color: var(--success);">
                        <span class="material-symbols-rounded">verified</span>
                    </div>
                    <div>
                        <div class="font-semibold text-sm" style="color: var(--text-primary);">Certificate Earned!</div>
                        <div class="text-xs text-tertiary">Web Development Task</div>
                    </div>
                </div>

                <div class="hero-float-card hero-float-card-2">
                    <div class="hero-float-icon" style="background: var(--primary-100); color: var(--primary);">
                        <span class="material-symbols-rounded">star</span>
                    </div>
                    <div>
                        <div class="font-semibold text-sm" style="color: var(--text-primary);">⭐ 4.9 Rating</div>
                        <div class="text-xs text-tertiary">From TechVenture Labs</div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         FEATURES SECTION
         ═══════════════════════════════════════════════════════ -->
    <section class="features" id="features">
        <div class="container">
            <div class="section-header scroll-animate">
                <span class="section-badge">
                    <span class="material-symbols-rounded" style="font-size: 16px;">auto_awesome</span>
                    Features
                </span>
                <h2 class="section-title">Everything You Need to <span class="gradient-text">Succeed</span></h2>
                <p class="section-description">
                    From skill-based opportunities to professional certificates — we provide all the tools you need to launch your career.
                </p>
            </div>

            <div class="features-grid">
                <div class="feature-card scroll-animate delay-1">
                    <div class="feature-icon feature-icon-1">
                        <span class="material-symbols-rounded">work</span>
                    </div>
                    <h3 class="feature-title">Skill-Based Tasks</h3>
                    <p class="feature-desc">Browse and apply for micro-internships matched to your skills. Work on real projects from innovative startups.</p>
                </div>

                <div class="feature-card scroll-animate delay-2">
                    <div class="feature-icon feature-icon-2">
                        <span class="material-symbols-rounded">workspace_premium</span>
                    </div>
                    <h3 class="feature-title">Earn Certificates</h3>
                    <p class="feature-desc">Get verified certificates upon task completion. Each certificate includes a unique QR code for authenticity verification.</p>
                </div>

                <div class="feature-card scroll-animate delay-3">
                    <div class="feature-icon feature-icon-3">
                        <span class="material-symbols-rounded">paid</span>
                    </div>
                    <h3 class="feature-title">Get Paid</h3>
                    <p class="feature-desc">Earn money while building experience. Transparent budgets, no hidden fees. Get rewarded for quality work.</p>
                </div>

                <div class="feature-card scroll-animate delay-1">
                    <div class="feature-icon feature-icon-4">
                        <span class="material-symbols-rounded">trending_up</span>
                    </div>
                    <h3 class="feature-title">Build Your Portfolio</h3>
                    <p class="feature-desc">Showcase completed projects, ratings, and certificates. Build a professional profile that stands out to employers.</p>
                </div>

                <div class="feature-card scroll-animate delay-2">
                    <div class="feature-icon feature-icon-5">
                        <span class="material-symbols-rounded">groups</span>
                    </div>
                    <h3 class="feature-title">Startup Hiring</h3>
                    <p class="feature-desc">Startups post tasks and find talented students. Review profiles, check skill matches, and hire the best candidates.</p>
                </div>

                <div class="feature-card scroll-animate delay-3">
                    <div class="feature-icon feature-icon-6">
                        <span class="material-symbols-rounded">star_rate</span>
                    </div>
                    <h3 class="feature-title">Ratings & Reviews</h3>
                    <p class="feature-desc">Transparent rating system builds trust. Students earn ratings, and employers build reputation through quality task postings.</p>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         HOW IT WORKS
         ═══════════════════════════════════════════════════════ -->
    <section class="how-it-works" id="how-it-works">
        <div class="container">
            <div class="section-header scroll-animate">
                <span class="section-badge">
                    <span class="material-symbols-rounded" style="font-size: 16px;">route</span>
                    How It Works
                </span>
                <h2 class="section-title">Start Your Journey in <span class="gradient-text">4 Simple Steps</span></h2>
                <p class="section-description">
                    Getting started is easy. Create your profile, find opportunities, complete tasks, and earn recognition.
                </p>
            </div>

            <div class="steps">
                <div class="step scroll-animate delay-1">
                    <div class="step-number">1</div>
                    <div class="step-icon">📝</div>
                    <h3 class="step-title">Create Profile</h3>
                    <p class="step-desc">Sign up and build your professional profile with skills, education, and portfolio.</p>
                </div>

                <div class="step scroll-animate delay-2">
                    <div class="step-number">2</div>
                    <div class="step-icon">🔍</div>
                    <h3 class="step-title">Browse & Apply</h3>
                    <p class="step-desc">Explore tasks that match your skills and apply with a compelling cover letter.</p>
                </div>

                <div class="step scroll-animate delay-3">
                    <div class="step-number">3</div>
                    <div class="step-icon">💻</div>
                    <h3 class="step-title">Complete Task</h3>
                    <p class="step-desc">Work on real projects, submit your deliverables, and get feedback from employers.</p>
                </div>

                <div class="step scroll-animate delay-4">
                    <div class="step-number">4</div>
                    <div class="step-icon">🏆</div>
                    <h3 class="step-title">Earn & Grow</h3>
                    <p class="step-desc">Receive ratings, certificates, and payment. Build your reputation and career.</p>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         STATISTICS
         ═══════════════════════════════════════════════════════ -->
    <section class="stats-section" id="stats">
        <div class="container">
            <div class="stats-grid">
                <div class="stat-card scroll-animate delay-1">
                    <span class="stat-icon">🎓</span>
                    <div class="stat-value"><span class="counter" data-target="10000">0</span>+</div>
                    <div class="stat-label">Active Students</div>
                </div>

                <div class="stat-card scroll-animate delay-2">
                    <span class="stat-icon">🏢</span>
                    <div class="stat-value"><span class="counter" data-target="500">0</span>+</div>
                    <div class="stat-label">Verified Startups</div>
                </div>

                <div class="stat-card scroll-animate delay-3">
                    <span class="stat-icon">✅</span>
                    <div class="stat-value"><span class="counter" data-target="25000">0</span>+</div>
                    <div class="stat-label">Tasks Completed</div>
                </div>

                <div class="stat-card scroll-animate delay-4">
                    <span class="stat-icon">⭐</span>
                    <div class="stat-value"><span class="counter" data-target="95">0</span>%</div>
                    <div class="stat-label">Success Rate</div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         TESTIMONIALS
         ═══════════════════════════════════════════════════════ -->
    <section class="testimonials" id="testimonials">
        <div class="container">
            <div class="section-header scroll-animate">
                <span class="section-badge">
                    <span class="material-symbols-rounded" style="font-size: 16px;">format_quote</span>
                    Testimonials
                </span>
                <h2 class="section-title">Loved by <span class="gradient-text">Students & Startups</span></h2>
                <p class="section-description">
                    Don't just take our word for it. Here's what our community has to say.
                </p>
            </div>

            <div class="testimonials-grid">
                <div class="testimonial-card scroll-animate delay-1">
                    <div class="testimonial-stars">★★★★★</div>
                    <p class="testimonial-text">
                        "MicroIntern helped me land my first real-world project. The certificate I earned boosted my resume and I got an internship at a top tech company!"
                    </p>
                    <div class="testimonial-author">
                        <div class="testimonial-avatar">A</div>
                        <div>
                            <div class="testimonial-name">Arjun Sharma</div>
                            <div class="testimonial-role">B.Tech CS, IIT Delhi</div>
                        </div>
                    </div>
                </div>

                <div class="testimonial-card scroll-animate delay-2">
                    <div class="testimonial-stars">★★★★★</div>
                    <p class="testimonial-text">
                        "As a startup founder, finding talented students for short-term projects was always a challenge. MicroIntern made it incredibly easy to post tasks and hire quality talent."
                    </p>
                    <div class="testimonial-author">
                        <div class="testimonial-avatar">P</div>
                        <div>
                            <div class="testimonial-name">Priya Patel</div>
                            <div class="testimonial-role">CEO, TechVenture Labs</div>
                        </div>
                    </div>
                </div>

                <div class="testimonial-card scroll-animate delay-3">
                    <div class="testimonial-stars">★★★★★</div>
                    <p class="testimonial-text">
                        "I completed 5 micro-internships in my final year. The practical experience and certificates were invaluable during my placement interviews. Highly recommend!"
                    </p>
                    <div class="testimonial-author">
                        <div class="testimonial-avatar">R</div>
                        <div>
                            <div class="testimonial-name">Rahul Verma</div>
                            <div class="testimonial-role">B.Tech IT, NIT Trichy</div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         FAQ SECTION
         ═══════════════════════════════════════════════════════ -->
    <section class="faq" id="faq">
        <div class="container">
            <div class="section-header scroll-animate">
                <span class="section-badge">
                    <span class="material-symbols-rounded" style="font-size: 16px;">help</span>
                    FAQ
                </span>
                <h2 class="section-title">Frequently Asked <span class="gradient-text">Questions</span></h2>
                <p class="section-description">
                    Find answers to common questions about how MicroIntern works.
                </p>
            </div>

            <div class="faq-grid">
                <div class="faq-item scroll-animate delay-1">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        What is a micro-internship?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            A micro-internship is a short-term, paid, professional project that typically lasts 1-4 weeks. Unlike traditional internships, micro-internships are task-based and focused on delivering specific outcomes. They're perfect for building real-world experience while studying.
                        </p>
                    </div>
                </div>

                <div class="faq-item scroll-animate delay-2">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        How do I get started as a student?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            Simply click "Get Started," create your student profile with your skills, education, and portfolio. Then browse available tasks, apply with a cover letter, and wait for the employer to review your application. Once selected, complete the task and earn your certificate!
                        </p>
                    </div>
                </div>

                <div class="faq-item scroll-animate delay-3">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        How does the certificate verification work?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            Each certificate generated on MicroIntern includes a unique certificate number and a QR code. Anyone can scan the QR code or enter the certificate number on our verification page to confirm its authenticity, including the student name, company, task details, and completion date.
                        </p>
                    </div>
                </div>

                <div class="faq-item scroll-animate delay-4">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        How can my startup post tasks?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            Register as an employer, complete your company profile, and submit verification documents. Once verified by our admin team, you can post tasks with details like budget, deadline, required skills, and deliverables. You'll receive applications from talented students to review and select.
                        </p>
                    </div>
                </div>

                <div class="faq-item scroll-animate delay-5">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        Is there a fee to use the platform?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            MicroIntern is completely free for students. Startups can post tasks for free during the launch period. We believe in removing barriers for both students and startups to connect and grow together.
                        </p>
                    </div>
                </div>

                <div class="faq-item scroll-animate">
                    <button class="faq-question" onclick="toggleFaq(this)">
                        What happens if my work is rejected?
                        <span class="material-symbols-rounded faq-chevron">expand_more</span>
                    </button>
                    <div class="faq-answer">
                        <p class="faq-answer-text">
                            If the employer requests revisions, you'll receive specific feedback and can resubmit your work. Our platform supports multiple revision rounds. If there's a dispute, our admin team can mediate. We encourage open communication between students and employers throughout the task.
                        </p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         CTA SECTION
         ═══════════════════════════════════════════════════════ -->
    <section class="cta-section">
        <div class="container">
            <div class="cta-content scroll-animate">
                <h2 class="cta-title">Ready to Start Your Journey?</h2>
                <p class="cta-description">
                    Join thousands of students and startups already building the future together. Create your free account today.
                </p>
                <div class="cta-buttons">
                    <a href="${pageContext.request.contextPath}/register?role=student" class="btn btn-white btn-lg">
                        <span class="material-symbols-rounded">school</span>
                        Join as Student
                    </a>
                    <a href="${pageContext.request.contextPath}/register?role=employer" class="btn btn-outline-white btn-lg">
                        <span class="material-symbols-rounded">business</span>
                        Register Startup
                    </a>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════════════════════════════════════════════════════
         FOOTER
         ═══════════════════════════════════════════════════════ -->
    <footer class="landing-footer">
        <div class="container">
            <div class="footer-grid">
                <div class="footer-brand">
                    <a href="${pageContext.request.contextPath}/" class="nav-logo">
                        <div class="nav-logo-icon">
                            <span class="material-symbols-rounded">rocket_launch</span>
                        </div>
                        <span class="nav-logo-text">Micro<span>Intern</span></span>
                    </a>
                    <p class="footer-brand-desc">
                        Connecting talented students with innovative startups through short-term, paid micro-internships. Build skills, earn certificates, and launch your career.
                    </p>
                    <div class="footer-social">
                        <a href="#" aria-label="Twitter">𝕏</a>
                        <a href="#" aria-label="LinkedIn">in</a>
                        <a href="#" aria-label="GitHub">⌨</a>
                        <a href="#" aria-label="Instagram">📷</a>
                    </div>
                </div>

                <div class="footer-column">
                    <h4 class="footer-column-title">For Students</h4>
                    <div class="footer-links">
                        <a href="${pageContext.request.contextPath}/register?role=student">Create Account</a>
                        <a href="#">Browse Tasks</a>
                        <a href="#">How It Works</a>
                        <a href="#">Student Resources</a>
                        <a href="#">Success Stories</a>
                    </div>
                </div>

                <div class="footer-column">
                    <h4 class="footer-column-title">For Startups</h4>
                    <div class="footer-links">
                        <a href="${pageContext.request.contextPath}/register?role=employer">Register Company</a>
                        <a href="#">Post a Task</a>
                        <a href="#">Find Talent</a>
                        <a href="#">Pricing</a>
                        <a href="#">Startup Resources</a>
                    </div>
                </div>

                <div class="footer-column">
                    <h4 class="footer-column-title">Company</h4>
                    <div class="footer-links">
                        <a href="#">About Us</a>
                        <a href="#">Contact</a>
                        <a href="#">Blog</a>
                        <a href="#">Careers</a>
                        <a href="#">Press</a>
                    </div>
                </div>
            </div>

            <div class="footer-bottom">
                <span>&copy; 2026 MicroIntern. All rights reserved.</span>
                <div class="footer-bottom-links">
                    <a href="#">Privacy Policy</a>
                    <a href="#">Terms of Service</a>
                    <a href="#">Cookie Policy</a>
                </div>
            </div>
        </div>
    </footer>

    <!-- Toast Container -->
    <div class="toast-container" id="toastContainer"></div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
