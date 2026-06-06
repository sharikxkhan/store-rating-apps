import React, { useState } from 'react';
import { changePassword } from '../services/api';
import { Alert } from '../components/shared';

const PASS_REGEX = /^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,16}$/;

export default function ChangePasswordPage() {
  const [form, setForm] = useState({ oldPassword: '', newPassword: '', confirm: '' });
  const [errors, setErrors] = useState({});
  const [alert, setAlert] = useState({ type: '', message: '' });
  const [loading, setLoading] = useState(false);

  const validate = () => {
    const e = {};
    if (!form.oldPassword) e.oldPassword = 'Required';
    if (!PASS_REGEX.test(form.newPassword)) e.newPassword = 'Password: 8-16 chars, 1 uppercase, 1 special character';
    if (form.newPassword !== form.confirm) e.confirm = 'Passwords do not match';
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;
    setLoading(true); setAlert({ type: '', message: '' });
    try {
      await changePassword({ oldPassword: form.oldPassword, newPassword: form.newPassword });
      setAlert({ type: 'success', message: 'Password changed successfully!' });
      setForm({ oldPassword: '', newPassword: '', confirm: '' });
    } catch (err) {
      setAlert({ type: 'error', message: err.response?.data?.message || 'Failed to change password' });
    } finally { setLoading(false); }
  };

  const ff = (field) => ({
    value: form[field],
    onChange: e => setForm({...form, [field]: e.target.value}),
    className: `form-control${errors[field] ? ' error' : ''}`
  });

  return (
    <div>
      <div className="page-header">
        <h1>Change Password</h1>
        <p>Update your account password</p>
      </div>
      <div className="card" style={{maxWidth: 480}}>
        <Alert type={alert.type} message={alert.message} />
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Current Password</label>
            <input type="password" placeholder="••••••••" {...ff('oldPassword')} />
            {errors.oldPassword && <p className="form-error">{errors.oldPassword}</p>}
          </div>
          <div className="form-group">
            <label>New Password</label>
            <input type="password" placeholder="8-16 chars, uppercase + special char" {...ff('newPassword')} />
            {errors.newPassword && <p className="form-error">{errors.newPassword}</p>}
          </div>
          <div className="form-group">
            <label>Confirm New Password</label>
            <input type="password" placeholder="Repeat new password" {...ff('confirm')} />
            {errors.confirm && <p className="form-error">{errors.confirm}</p>}
          </div>
          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Updating...' : 'Update Password'}
          </button>
        </form>
      </div>
    </div>
  );
}
