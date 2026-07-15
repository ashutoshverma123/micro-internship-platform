/* ============================================================
   AUTH.JS — Authentication Page Scripts
   ============================================================ */

(function() {
    'use strict';

    // ── Password Visibility Toggle ─────────────────────────
    document.querySelectorAll('.toggle-password').forEach(toggle => {
        toggle.addEventListener('click', function() {
            const input = this.closest('.input-group').querySelector('input');
            const icon = this.querySelector('.material-symbols-rounded');

            if (input.type === 'password') {
                input.type = 'text';
                icon.textContent = 'visibility_off';
            } else {
                input.type = 'password';
                icon.textContent = 'visibility';
            }
        });
    });

    // ── Password Strength Meter ────────────────────────────
    const passwordInput = document.getElementById('password');
    const strengthBar = document.querySelector('.password-strength-bar');
    const strengthText = document.querySelector('.password-strength-text');

    if (passwordInput && strengthBar) {
        passwordInput.addEventListener('input', function() {
            const strength = calculatePasswordStrength(this.value);
            updateStrengthIndicator(strength);
        });
    }

    function calculatePasswordStrength(password) {
        let score = 0;

        if (password.length === 0) return { score: 0, label: '' };
        if (password.length >= 8) score++;
        if (password.length >= 12) score++;
        if (/[A-Z]/.test(password)) score++;
        if (/[a-z]/.test(password)) score++;
        if (/[0-9]/.test(password)) score++;
        if (/[^A-Za-z0-9]/.test(password)) score++;

        if (score <= 2) return { score: 1, label: 'Weak', class: 'weak' };
        if (score <= 3) return { score: 2, label: 'Fair', class: 'fair' };
        if (score <= 4) return { score: 3, label: 'Good', class: 'good' };
        return { score: 4, label: 'Strong', class: 'strong' };
    }

    function updateStrengthIndicator(strength) {
        if (!strengthBar || !strengthText) return;

        const segments = strengthBar.querySelectorAll('.password-strength-segment');
        segments.forEach((seg, i) => {
            seg.className = 'password-strength-segment';
            if (i < strength.score) {
                seg.classList.add(strength.class);
            }
        });

        strengthText.textContent = strength.label;
        strengthText.style.color = strength.score <= 1 ? 'var(--danger)' :
                                    strength.score <= 2 ? 'var(--warning)' :
                                    strength.score <= 3 ? 'var(--accent)' : 'var(--success)';
    }

    // ── Confirm Password Match ─────────────────────────────
    const confirmInput = document.getElementById('confirmPassword');

    if (confirmInput && passwordInput) {
        confirmInput.addEventListener('input', function() {
            const matchError = document.getElementById('passwordMatchError');
            if (this.value && this.value !== passwordInput.value) {
                this.classList.add('error');
                if (matchError) matchError.style.display = 'flex';
            } else {
                this.classList.remove('error');
                if (matchError) matchError.style.display = 'none';
            }
        });
    }

    // ── Client-Side Form Validation ────────────────────────
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');
    const forgotForm = document.getElementById('forgotPasswordForm');

    if (loginForm) {
        loginForm.addEventListener('submit', function(e) {
            const email = this.querySelector('#email');
            const password = this.querySelector('#password');
            let valid = true;

            clearErrors(this);

            if (!email.value.trim()) {
                showFieldError(email, 'Email is required');
                valid = false;
            } else if (!window.MicroIntern.validateEmail(email.value)) {
                showFieldError(email, 'Please enter a valid email');
                valid = false;
            }

            if (!password.value) {
                showFieldError(password, 'Password is required');
                valid = false;
            }

            if (!valid) {
                e.preventDefault();
            }
        });
    }

    if (registerForm) {
        registerForm.addEventListener('submit', function(e) {
            let valid = true;
            clearErrors(this);

            // Common fields
            const firstName = this.querySelector('#firstName');
            const lastName = this.querySelector('#lastName');
            const email = this.querySelector('#email');
            const password = this.querySelector('#password');
            const confirmPwd = this.querySelector('#confirmPassword');
            const phone = this.querySelector('#phone');

            if (firstName && !firstName.value.trim()) {
                showFieldError(firstName, 'First name is required');
                valid = false;
            }

            if (lastName && !lastName.value.trim()) {
                showFieldError(lastName, 'Last name is required');
                valid = false;
            }

            if (!email.value.trim()) {
                showFieldError(email, 'Email is required');
                valid = false;
            } else if (!window.MicroIntern.validateEmail(email.value)) {
                showFieldError(email, 'Please enter a valid email');
                valid = false;
            }

            if (!password.value) {
                showFieldError(password, 'Password is required');
                valid = false;
            } else if (password.value.length < 8) {
                showFieldError(password, 'Password must be at least 8 characters');
                valid = false;
            }

            if (confirmPwd && confirmPwd.value !== password.value) {
                showFieldError(confirmPwd, 'Passwords do not match');
                valid = false;
            }

            if (phone && phone.value.trim() && !window.MicroIntern.validatePhone(phone.value)) {
                showFieldError(phone, 'Please enter a valid phone number');
                valid = false;
            }

            // Employer-specific fields
            const companyName = this.querySelector('#companyName');
            if (companyName && !companyName.value.trim()) {
                showFieldError(companyName, 'Company name is required');
                valid = false;
            }

            // Terms checkbox
            const terms = this.querySelector('#agreeTerms');
            if (terms && !terms.checked) {
                window.MicroIntern.showToast({
                    type: 'warning',
                    title: 'Terms Required',
                    message: 'Please agree to the Terms of Service and Privacy Policy'
                });
                valid = false;
            }

            if (!valid) {
                e.preventDefault();
                // Scroll to first error
                const firstError = this.querySelector('.form-input.error');
                if (firstError) {
                    firstError.scrollIntoView({ behavior: 'smooth', block: 'center' });
                    firstError.focus();
                }
            }
        });
    }

    if (forgotForm) {
        forgotForm.addEventListener('submit', function(e) {
            const email = this.querySelector('#email');
            let valid = true;

            clearErrors(this);

            if (!email.value.trim()) {
                showFieldError(email, 'Email is required');
                valid = false;
            } else if (!window.MicroIntern.validateEmail(email.value)) {
                showFieldError(email, 'Please enter a valid email');
                valid = false;
            }

            if (!valid) {
                e.preventDefault();
            }
        });
    }

    // ── Validation Helpers ─────────────────────────────────
    function showFieldError(input, message) {
        input.classList.add('error');

        // Remove existing error
        const existing = input.parentElement.querySelector('.form-error');
        if (existing) existing.remove();

        const errorDiv = document.createElement('div');
        errorDiv.className = 'form-error';
        errorDiv.innerHTML = `<span class="material-symbols-rounded" style="font-size: 14px;">error</span> ${message}`;

        if (input.closest('.input-group')) {
            input.closest('.input-group').after(errorDiv);
        } else {
            input.after(errorDiv);
        }

        // Add shake animation
        input.style.animation = 'none';
        input.offsetHeight; // trigger reflow
        input.style.animation = 'shake 0.4s ease';
    }

    function clearErrors(form) {
        form.querySelectorAll('.form-input.error, .form-select.error, .form-textarea.error').forEach(input => {
            input.classList.remove('error');
        });
        form.querySelectorAll('.form-error').forEach(error => error.remove());
    }

    // Remove error state on input
    document.querySelectorAll('.form-input, .form-select, .form-textarea').forEach(input => {
        input.addEventListener('input', function() {
            this.classList.remove('error');
            const error = this.closest('.form-group')?.querySelector('.form-error');
            if (error) error.remove();
        });
    });

    // ── Shake Animation ────────────────────────────────────
    const style = document.createElement('style');
    style.textContent = `
        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            25% { transform: translateX(-8px); }
            50% { transform: translateX(8px); }
            75% { transform: translateX(-4px); }
        }
    `;
    document.head.appendChild(style);

    // ── Email Real-time Validation ─────────────────────────
    const emailInput = document.getElementById('email');
    if (emailInput) {
        emailInput.addEventListener('blur', function() {
            if (this.value.trim() && !window.MicroIntern.validateEmail(this.value)) {
                showFieldError(this, 'Please enter a valid email address');
            }
        });
    }

})();
