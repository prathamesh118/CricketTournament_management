/* =============================================
   Cricket Tournament System - app.js
   Global API helpers, Toast, Modal utilities
   ============================================= */

const API = 'http://localhost:8080';

/* ── Fetch wrappers ─────────────────────────── */
async function apiGet(path) {
  const res = await fetch(`${API}${path}`);
  if (!res.ok) throw new Error(`GET ${path} failed: ${res.status}`);
  return res.json();
}

async function apiPost(path, body) {
  const res = await fetch(`${API}${path}`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });
  return res.json();
}

async function apiPut(path, body) {
  const res = await fetch(`${API}${path}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });
  return res.json();
}

async function apiDelete(path) {
  const res = await fetch(`${API}${path}`, { method: 'DELETE' });
  return res.json();
}

/* ── Toast ──────────────────────────────────── */
function showToast(msg, type = 'success') {
  const t = document.getElementById('toast');
  if (!t) return;
  t.textContent = msg;
  t.className = type;
  t.style.display = 'block';
  setTimeout(() => { t.style.display = 'none'; }, 3200);
}

/* ── Modal helpers ──────────────────────────── */
function openModal(id)  { document.getElementById(id).classList.add('open'); }
function closeModal(id) { document.getElementById(id).classList.remove('open'); }

/* ── Active nav link ────────────────────────── */
document.addEventListener('DOMContentLoaded', () => {
  const links = document.querySelectorAll('.sidebar nav a');
  links.forEach(a => {
    if (a.href === window.location.href) a.classList.add('active');
  });
});

/* ── Status badge helper ────────────────────── */
function statusBadge(status) {
  const map = {
    UPCOMING:  'badge-blue',
    ONGOING:   'badge-yellow',
    COMPLETED: 'badge-green',
    SCHEDULED: 'badge-blue',
    LIVE:      'badge-yellow',
    ABANDONED: 'badge-gray',
    GROUP:     'badge-blue',
    FINAL:     'badge-red',
    SEMI_FINAL:'badge-yellow',
    QUALIFIER: 'badge-gray'
  };
  const cls = map[status] || 'badge-gray';
  return `<span class="badge ${cls}">${status || '—'}</span>`;
}

/* ── Role badge ─────────────────────────────── */
function roleBadge(role) {
  const map = {
    BATSMAN:       'badge-blue',
    BOWLER:        'badge-green',
    ALL_ROUNDER:   'badge-yellow',
    WICKET_KEEPER: 'badge-red'
  };
  const cls = map[role] || 'badge-gray';
  const label = (role || '').replace('_', ' ');
  return `<span class="badge ${cls}">${label}</span>`;
}

/* ── Confirm delete ─────────────────────────── */
function confirmDelete(msg) {
  return window.confirm(msg || 'Are you sure you want to delete this record?');
}

/* ── Populate <select> from API ─────────────── */
async function populateSelect(selectId, endpoint, valField, labelField) {
  const sel = document.getElementById(selectId);
  if (!sel) return;
  try {
    const data = await apiGet(endpoint);
    sel.innerHTML = `<option value="">-- Select --</option>`;
    data.forEach(item => {
      sel.innerHTML += `<option value="${item[valField]}">${item[labelField]}</option>`;
    });
  } catch (e) {
    console.error('populateSelect error:', e);
  }
}
