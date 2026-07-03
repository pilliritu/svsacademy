// ===== SVS Academy — Shared Script =====

// Mobile nav toggle
document.addEventListener('DOMContentLoaded', () => {
  const hamburger = document.querySelector('.hamburger');
  const navLinks = document.querySelector('.nav-links');
  if (hamburger && navLinks) {
    hamburger.addEventListener('click', () => navLinks.classList.toggle('open'));
  }

  // Highlight active nav link
  const path = location.pathname.split('/').pop() || 'index.html';
  document.querySelectorAll('.nav-links a').forEach(a => {
    if (a.getAttribute('href') === path) a.classList.add('active');
  });

  // Dark mode toggle (persisted)
  const themeBtn = document.querySelector('#themeToggle');
  const saved = localStorage.getItem('svs-theme');
  if (saved === 'dark') document.documentElement.setAttribute('data-theme', 'dark');
  if (themeBtn) {
    updateThemeIcon();
    themeBtn.addEventListener('click', () => {
      const isDark = document.documentElement.getAttribute('data-theme') === 'dark';
      if (isDark) {
        document.documentElement.removeAttribute('data-theme');
        localStorage.setItem('svs-theme', 'light');
      } else {
        document.documentElement.setAttribute('data-theme', 'dark');
        localStorage.setItem('svs-theme', 'dark');
      }
      updateThemeIcon();
    });
  }
  function updateThemeIcon() {
    const isDark = document.documentElement.getAttribute('data-theme') === 'dark';
    themeBtn.textContent = isDark ? '☀️' : '🌙';
  }

  // FAQ accordion
  document.querySelectorAll('.faq-q').forEach(q => {
    q.addEventListener('click', () => {
      q.parentElement.classList.toggle('open');
    });
  });

  // Generic form handler (demo only — wire to real backend API)
  document.querySelectorAll('form[data-demo-form]').forEach(form => {
    form.addEventListener('submit', (e) => {
      e.preventDefault();
      const msgBox = form.querySelector('.form-msg');
      if (msgBox) {
        msgBox.textContent = '✅ Thank you! Your submission was received (demo mode — connect a backend to make this live).';
        msgBox.style.display = 'block';
      } else {
        alert('Thank you! Your submission was received (demo mode).');
      }
      form.reset();
    });
  });

  // OTP demo flow on registration/login pages
  const sendOtpBtn = document.querySelector('#sendOtpBtn');
  if (sendOtpBtn) {
    sendOtpBtn.addEventListener('click', () => {
      const otpGroup = document.querySelector('#otpGroup');
      sendOtpBtn.textContent = 'OTP Sent ✓';
      sendOtpBtn.disabled = true;
      if (otpGroup) otpGroup.style.display = 'block';
    });
  }
});
