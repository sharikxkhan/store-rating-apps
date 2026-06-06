import React, { useState } from 'react';
import { Alert } from '../components/shared';
import { register } from '../services/api';

const PASS_REGEX = /^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,16}$/;

export default function RegisterPage({ onShowLogin }) {
  const [form, setForm] = useState({ name: '', email: '', address: '', password: '' });
  const [errors, setErrors] = useState({});
  const [alert, setAlert] = useState({ type: '', message: '' });
  const [loading, setLoading] = useState(false);

  const validate = () => {
    const e = {};
    if (form.name.length < 4 || form.name.length > 60) e.name = 'Name must be 4–60 characters';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) e.email = 'Invalid email';
    if (form.address.length > 400) e.address = 'Max 400 characters';
    if (!PASS_REGEX.test(form.password)) e.password = 'Password: 8-16 chars, 1 uppercase, 1 special character';
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleSubmit = async (ev) => {
    ev.preventDefault();
    if (!validate()) return;
    setLoading(true); setAlert({ type: '', message: '' });
    try {
      await register(form);
      setAlert({ type: 'success', message: 'Account created! Please sign in.' });
      setForm({ name: '', email: '', address: '', password: '' });
      setTimeout(onShowLogin, 1500);
    } catch (err) {
      setAlert({ type: 'error', message: err.response?.data?.message || 'Registration failed' });
    } finally { setLoading(false); }
  };

  const f = (field) => ({
    value: form[field],
    onChange: e => setForm({...form, [field]: e.target.value}),
    className: `form-control${errors[field] ? ' error' : ''}`
  });

  return (
    <div className="auth-page">
      <div className="auth-card">
        <div className="auth-logo">
          <h1>⭐ RateStore</h1>
          <p>Store Rating Platform</p>
        </div>
        <h2>Create account</h2>
        <p className="subtitle">Join the platform as a normal user</p>
        <Alert type={alert.type} message={alert.message} />
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Full Name</label>
            <input type="text" placeholder="Your full name (4–60 chars)" {...f('name')} required />
            {errors.name && <p className="form-error">{errors.name}</p>}
          </div>
          <div className="form-group">
            <label>Email Address</label>
            <input type="email" placeholder="you@example.com" {...f('email')} required />
            {errors.email && <p className="form-error">{errors.email}</p>}
          </div>
          <div className="form-group">
            <label>Address</label>
            <textarea rows="2" placeholder="Your address (max 400 chars)" {...f('address')} required style={{resize:'none'}} />
            {errors.address && <p className="form-error">{errors.address}</p>}
          </div>
          <div className="form-group">
            <label>Password</label>
            <input type="password" placeholder="8-16 chars, uppercase + special" {...f('password')} required />
            {errors.password && <p className="form-error">{errors.password}</p>}
          </div>
          <button type="submit" className="btn btn-primary w-full" disabled={loading}>
            {loading ? 'Creating account...' : 'Create Account →'}
          </button>
        </form>
        <div className="auth-footer">
          Already have an account? <button onClick={onShowLogin}>Sign in</button>
        </div>
      </div>
    </div>
  );
}
