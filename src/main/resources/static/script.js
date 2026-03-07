/**
 * script.js – EduPortal shared utilities
 * Loaded by all pages for common functionality.
 */

// ─── API base (empty = same origin) ───
const EDU_API = '';

// ─── Auth helpers ───
function getToken()  { return localStorage.getItem('edutoken') || ''; }
function getRole()   { return localStorage.getItem('edurole')  || ''; }
function getEmail()  { return localStorage.getItem('eduemail') || ''; }
function isLoggedIn(){ return !!getToken(); }

function authFetch(url, opts = {}) {
  opts.headers = Object.assign({ 'Authorization': 'Bearer ' + getToken() }, opts.headers || {});
  return fetch(EDU_API + url, opts);
}

function logout() {
  localStorage.clear();
  window.location.href = '/login.html';
}

// ─── Toast notification ───
function showToast(msg, type = 'info') {
  let container = document.getElementById('toastContainer');
  if (!container) {
    container = document.createElement('div');
    container.id = 'toastContainer';
    container.className = 'toast-container';
    document.body.appendChild(container);
  }
  const t = document.createElement('div');
  t.className = `toast toast-${type}`;
  t.textContent = msg;
  container.appendChild(t);
  setTimeout(() => t.remove(), 4500);
}

// ─── Modal helpers ───
function openModal(id)  { document.getElementById(id)?.classList.add('open');    }
function closeModal(id) { document.getElementById(id)?.classList.remove('open'); }

// Close modal on backdrop click
document.addEventListener('click', e => {
  if (e.target.classList.contains('modal-backdrop')) {
    e.target.classList.remove('open');
  }
});

// ─── Formatting / escaping ───
function formatDate(d) {
  if (!d) return '—';
  return new Date(d).toLocaleDateString(undefined, { year:'numeric', month:'short', day:'numeric' });
}

function escHtml(str) {
  return String(str || '')
    .replace(/&/g,'&amp;')
    .replace(/</g,'&lt;')
    .replace(/>/g,'&gt;')
    .replace(/"/g,'&quot;');
}
