import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { login } from '../services/api';
import { Alert } from '../components/shared';

export default function LoginPage({ onShowRegister }) {
  const [form, setForm] = useState({ email: '', password: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { loginUser } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(''); setLoading(true);
    try {
      const res = await login(form);
      const data = res.data.data;
      loginUser(data);
      const routes = { ADMIN: '/admin/dashboard', USER: '/stores', STORE_OWNER: '/owner/dashboard' };
      navigate(routes[data.role] || '/stores');
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed');
    } finally { setLoading(false); }
  };

  return (
    <div className="auth-page">
      <div className="auth-card">
        <div className="auth-logo">
          <h1>⭐ RateStore</h1>
          <p>Store Rating Platform</p>
        </div>
        <h2>Welcome back</h2>
        <p className="subtitle">Sign in to your account</p>
        <Alert type="error" message={error} />
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Email Address</label>
            <input
              type="email" className="form-control" placeholder="you@example.com"
              value={form.email} onChange={e => setForm({...form, email: e.target.value})} required
            />
          </div>
          <div className="form-group">
            <label>Password</label>
            <input
              type="password" className="form-control" placeholder="••••••••"
              value={form.password} onChange={e => setForm({...form, password: e.target.value})} required
            />
          </div>
          <button type="submit" className="btn btn-primary w-full" disabled={loading}>
            {loading ? 'Signing in...' : 'Sign In →'}
          </button>
        </form>
        <div className="auth-footer">
          Don't have an account?{' '}
          <button onClick={onShowRegister}>Create one</button>
        </div>
        <div className="auth-footer" style={{marginTop: 8, fontSize: '0.78rem', color: 'var(--text3)'}}>
          Admin: admin@storerating.com / Admin@123
        </div>
      </div>
    </div>
  );
}
