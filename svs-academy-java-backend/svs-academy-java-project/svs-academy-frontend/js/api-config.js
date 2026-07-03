// ====================================================================
// API CONFIG — points the front-end at your Java (Spring Boot) backend.
// Change API_BASE_URL to wherever you deploy the backend
// (e.g. "https://api.yourdomain.com" once it's live).
// ====================================================================
const API_BASE_URL = "http://localhost:8080/api";

// ---- tiny auth/session helpers (replace Firebase Auth's role) -------
const Session = {
  getToken()   { return localStorage.getItem('svs_token'); },
  getRole()    { return localStorage.getItem('svs_role'); },
  getName()    { return localStorage.getItem('svs_name'); },
  getEmail()   { return localStorage.getItem('svs_email'); },
  isLoggedIn() { return !!this.getToken(); },
  save(auth) {
    localStorage.setItem('svs_token', auth.token);
    localStorage.setItem('svs_role', auth.role);
    localStorage.setItem('svs_name', auth.name);
    localStorage.setItem('svs_email', auth.email);
  },
  clear() {
    localStorage.removeItem('svs_token');
    localStorage.removeItem('svs_role');
    localStorage.removeItem('svs_name');
    localStorage.removeItem('svs_email');
  }
};

// ---- fetch wrapper: adds base URL, JSON headers, and the auth token -
async function api(path, { method = 'GET', body, auth = true } = {}) {
  const headers = { 'Content-Type': 'application/json' };
  if (auth && Session.getToken()) {
    headers['Authorization'] = 'Bearer ' + Session.getToken();
  }

  const res = await fetch(API_BASE_URL + path, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined
  });

  let data = null;
  try { data = await res.json(); } catch (_) { /* empty body, e.g. DELETE */ }

  if (!res.ok) {
    const message = (data && (data.message || Object.values(data)[0])) || 'Something went wrong.';
    throw new Error(message);
  }
  return data;
}
