/* ============================================================
   MAIN.JS — Global Scripts
   MicroIntern Marketplace Platform
   ============================================================ */

(function() {
    'use strict';

    // ── Navbar Scroll Effect ───────────────────────────────
    const nav = document.getElementById('mainNav');
    if (nav) {
        window.addEventListener('scroll', () => {
            nav.classList.toggle('scrolled', window.scrollY > 20);
        });
    }

    // ── Mobile Navigation Toggle ───────────────────────────
    const navToggle = document.getElementById('navToggle');
    const navMobile = document.getElementById('navMobile');

    if (navToggle && navMobile) {
        navToggle.addEventListener('click', () => {
            navToggle.classList.toggle('active');
            navMobile.classList.toggle('active');
            document.body.style.overflow = navMobile.classList.contains('active') ? 'hidden' : '';
        });

        // Close mobile nav when clicking a link
        navMobile.querySelectorAll('.nav-link').forEach(link => {
            link.addEventListener('click', () => {
                navToggle.classList.remove('active');
                navMobile.classList.remove('active');
                document.body.style.overflow = '';
            });
        });
    }

    // ── Smooth Scrolling ───────────────────────────────────
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function(e) {
            const targetId = this.getAttribute('href');
            if (targetId === '#') return;

            const target = document.querySelector(targetId);
            if (target) {
                e.preventDefault();
                const offset = 80;
                const position = target.getBoundingClientRect().top + window.scrollY - offset;
                window.scrollTo({ top: position, behavior: 'smooth' });
            }
        });
    });

    // ── Scroll-Triggered Animations ────────────────────────
    const scrollElements = document.querySelectorAll('.scroll-animate');

    if (scrollElements.length > 0) {
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add('in-view');
                    observer.unobserve(entry.target);
                }
            });
        }, {
            threshold: 0.1,
            rootMargin: '0px 0px -50px 0px'
        });

        scrollElements.forEach(el => observer.observe(el));
    }

    // ── Animated Counters ──────────────────────────────────
    const counters = document.querySelectorAll('.counter');

    if (counters.length > 0) {
        const counterObserver = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    const counter = entry.target;
                    const target = parseInt(counter.getAttribute('data-target'));
                    animateCounter(counter, target);
                    counterObserver.unobserve(counter);
                }
            });
        }, { threshold: 0.5 });

        counters.forEach(counter => counterObserver.observe(counter));
    }

    function animateCounter(element, target) {
        const duration = 2000;
        const start = 0;
        const startTime = performance.now();

        function update(currentTime) {
            const elapsed = currentTime - startTime;
            const progress = Math.min(elapsed / duration, 1);
            // Ease out cubic
            const eased = 1 - Math.pow(1 - progress, 3);
            const current = Math.floor(eased * (target - start) + start);
            element.textContent = current.toLocaleString();

            if (progress < 1) {
                requestAnimationFrame(update);
            } else {
                element.textContent = target.toLocaleString();
            }
        }

        requestAnimationFrame(update);
    }

    // ── FAQ Toggle ─────────────────────────────────────────
    window.toggleFaq = function(button) {
        const faqItem = button.closest('.faq-item');
        const isActive = faqItem.classList.contains('active');

        // Close all other FAQs
        document.querySelectorAll('.faq-item.active').forEach(item => {
            if (item !== faqItem) {
                item.classList.remove('active');
            }
        });

        faqItem.classList.toggle('active', !isActive);
    };

    // ── Toast Notification System ──────────────────────────
    window.MicroIntern = window.MicroIntern || {};

    window.MicroIntern.showToast = function(options) {
        const container = document.getElementById('toastContainer');
        if (!container) return;

        const { type = 'info', title = '', message = '', duration = 5000 } = options;

        const icons = {
            success: 'check_circle',
            danger: 'error',
            warning: 'warning',
            info: 'info'
        };

        const toast = document.createElement('div');
        toast.className = `toast toast-${type}`;
        toast.innerHTML = `
            <span class="material-symbols-rounded toast-icon">${icons[type] || 'info'}</span>
            <div class="toast-content">
                <div class="toast-title">${escapeHtml(title)}</div>
                ${message ? `<div class="toast-message">${escapeHtml(message)}</div>` : ''}
            </div>
            <button class="toast-close" onclick="this.closest('.toast').remove()">
                <span class="material-symbols-rounded">close</span>
            </button>
        `;

        container.appendChild(toast);

        if (duration > 0) {
            setTimeout(() => {
                toast.style.opacity = '0';
                toast.style.transform = 'translateX(100%)';
                toast.style.transition = 'all 0.3s ease';
                setTimeout(() => toast.remove(), 300);
            }, duration);
        }
    };

    // ── CSRF Token Utility ─────────────────────────────────
    window.MicroIntern.getCSRFToken = function() {
        const meta = document.querySelector('meta[name="csrf-token"]');
        return meta ? meta.getAttribute('content') : '';
    };

    // ── AJAX Helper ────────────────────────────────────────
    window.MicroIntern.ajax = function(options) {
        const { url, method = 'GET', data = null, headers = {} } = options;

        const defaultHeaders = {
            'X-Requested-With': 'XMLHttpRequest'
        };

        const csrfToken = window.MicroIntern.getCSRFToken();
        if (csrfToken && method !== 'GET') {
            defaultHeaders['X-CSRF-Token'] = csrfToken;
        }

        return fetch(url, {
            method: method,
            headers: { ...defaultHeaders, ...headers },
            body: data,
            credentials: 'same-origin'
        }).then(response => {
            if (!response.ok) throw new Error(`HTTP ${response.status}`);
            const contentType = response.headers.get('content-type');
            if (contentType && contentType.includes('application/json')) {
                return response.json();
            }
            return response.text();
        });
    };

    // ── Dropdown Toggle ────────────────────────────────────
    document.addEventListener('click', function(e) {
        const dropdownToggle = e.target.closest('[data-dropdown-toggle]');

        if (dropdownToggle) {
            e.preventDefault();
            const dropdown = dropdownToggle.closest('.dropdown');
            if (dropdown) {
                // Close other dropdowns
                document.querySelectorAll('.dropdown.open').forEach(d => {
                    if (d !== dropdown) d.classList.remove('open');
                });
                dropdown.classList.toggle('open');
            }
            return;
        }

        // Close dropdowns when clicking outside
        if (!e.target.closest('.dropdown')) {
            document.querySelectorAll('.dropdown.open').forEach(d => d.classList.remove('open'));
        }
    });

    // ── Modal Handling ─────────────────────────────────────
    window.MicroIntern.openModal = function(modalId) {
        const overlay = document.getElementById(modalId);
        if (overlay) {
            overlay.classList.add('active');
            document.body.style.overflow = 'hidden';
        }
    };

    window.MicroIntern.closeModal = function(modalId) {
        const overlay = document.getElementById(modalId);
        if (overlay) {
            overlay.classList.remove('active');
            document.body.style.overflow = '';
        }
    };

    // Close modal on overlay click
    document.querySelectorAll('.modal-overlay').forEach(overlay => {
        overlay.addEventListener('click', function(e) {
            if (e.target === this) {
                this.classList.remove('active');
                document.body.style.overflow = '';
            }
        });
    });

    // ── Button Ripple Effect ───────────────────────────────
    document.querySelectorAll('.btn').forEach(btn => {
        btn.addEventListener('click', function(e) {
            const rect = this.getBoundingClientRect();
            const ripple = document.createElement('span');
            const size = Math.max(rect.width, rect.height);

            ripple.style.cssText = `
                position: absolute;
                width: ${size}px;
                height: ${size}px;
                border-radius: 50%;
                background: rgba(255,255,255,0.3);
                transform: translate(-50%, -50%) scale(0);
                left: ${e.clientX - rect.left}px;
                top: ${e.clientY - rect.top}px;
                animation: ripple 0.6s ease-out;
                pointer-events: none;
            `;

            this.appendChild(ripple);
            setTimeout(() => ripple.remove(), 600);
        });
    });

    // ── Confirm Dialog ─────────────────────────────────────
    window.MicroIntern.confirm = function(options) {
        return new Promise((resolve) => {
            const { title = 'Are you sure?', message = '', confirmText = 'Confirm', cancelText = 'Cancel', type = 'danger' } = options;

            const overlay = document.createElement('div');
            overlay.className = 'modal-overlay active';
            overlay.innerHTML = `
                <div class="modal" style="max-width: 420px;">
                    <div class="modal-body" style="padding: var(--space-8); text-align: center;">
                        <div style="width: 64px; height: 64px; border-radius: 50%; background: var(--${type}-light, var(--danger-light)); display: flex; align-items: center; justify-content: center; margin: 0 auto var(--space-5); font-size: 28px;">
                            <span class="material-symbols-rounded" style="color: var(--${type}, var(--danger));">warning</span>
                        </div>
                        <h3 style="margin-bottom: var(--space-2);">${escapeHtml(title)}</h3>
                        <p style="margin-bottom: var(--space-6);">${escapeHtml(message)}</p>
                        <div style="display: flex; gap: var(--space-3); justify-content: center;">
                            <button class="btn btn-secondary" id="confirmCancel">${escapeHtml(cancelText)}</button>
                            <button class="btn btn-${type}" id="confirmAction">${escapeHtml(confirmText)}</button>
                        </div>
                    </div>
                </div>
            `;

            document.body.appendChild(overlay);

            overlay.querySelector('#confirmCancel').addEventListener('click', () => {
                overlay.remove();
                resolve(false);
            });

            overlay.querySelector('#confirmAction').addEventListener('click', () => {
                overlay.remove();
                resolve(true);
            });

            overlay.addEventListener('click', (e) => {
                if (e.target === overlay) {
                    overlay.remove();
                    resolve(false);
                }
            });
        });
    };

    // ── Form Validation Helpers ────────────────────────────
    window.MicroIntern.validateEmail = function(email) {
        return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
    };

    window.MicroIntern.validatePhone = function(phone) {
        return /^[\+]?[0-9\-\s]{10,15}$/.test(phone);
    };

    window.MicroIntern.validateUrl = function(url) {
        try {
            new URL(url);
            return true;
        } catch {
            return false;
        }
    };

    // ── Utility: HTML Escape ───────────────────────────────
    function escapeHtml(str) {
        if (!str) return '';
        const div = document.createElement('div');
        div.textContent = str;
        return div.innerHTML;
    }

    window.MicroIntern.escapeHtml = escapeHtml;

    // ── Utility: Format Date ───────────────────────────────
    window.MicroIntern.formatDate = function(dateStr) {
        const d = new Date(dateStr);
        return d.toLocaleDateString('en-IN', { year: 'numeric', month: 'short', day: 'numeric' });
    };

    // ── Utility: Format Currency ───────────────────────────
    window.MicroIntern.formatCurrency = function(amount) {
        return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(amount);
    };

    // ── Utility: Debounce ──────────────────────────────────
    window.MicroIntern.debounce = function(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            clearTimeout(timeout);
            timeout = setTimeout(() => func.apply(this, args), wait);
        };
    };

    // ── Notification Badge Updater ─────────────────────────
    window.MicroIntern.updateNotificationBadge = function() {
        const badge = document.getElementById('notifBadge');
        if (!badge) return;

        window.MicroIntern.ajax({ url: window.contextPath + '/api/notifications/unread-count' })
            .then(data => {
                const count = parseInt(data);
                badge.textContent = count;
                badge.style.display = count > 0 ? 'flex' : 'none';
            })
            .catch(() => { /* silent fail */ });
    };

    // Store context path for AJAX calls
    const scripts = document.querySelectorAll('script[src]');
    if (scripts.length > 0) {
        const src = scripts[scripts.length - 1].getAttribute('src');
        const match = src.match(/(.*)\/assets/);
        window.contextPath = match ? match[1] : '';
    }

    // ── Sidebar Toggle (Dashboard) ─────────────────────────
    window.MicroIntern.toggleSidebar = function() {
        const sidebar = document.getElementById('sidebar');
        const overlay = document.getElementById('sidebarOverlay');
        if (sidebar) {
            sidebar.classList.toggle('collapsed');
            if (overlay) overlay.classList.toggle('active');
        }
    };

    // ── Loading State Helper ───────────────────────────────
    window.MicroIntern.setLoading = function(button, loading) {
        if (loading) {
            button.dataset.originalText = button.innerHTML;
            button.classList.add('btn-loading');
            button.disabled = true;
        } else {
            button.innerHTML = button.dataset.originalText || button.innerHTML;
            button.classList.remove('btn-loading');
            button.disabled = false;
        }
    };

    console.log('%c🚀 MicroIntern Platform', 'color: #2563EB; font-size: 20px; font-weight: bold;');
    console.log('%cBuilt with ❤️ for Students & Startups', 'color: #64748B; font-size: 12px;');

})();
