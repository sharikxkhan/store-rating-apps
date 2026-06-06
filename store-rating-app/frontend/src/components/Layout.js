import React from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const NAV = {
  ADMIN: [
    { icon: '▦', label: 'Dashboard', path: '/admin/dashboard' },
    { icon: '🏪', label: 'Stores', path: '/admin/stores' },
    { icon: '👥', label: 'Users', path: '/admin/users' },
  ],
  USER: [
    { icon: '🏪', label: 'Stores', path: '/stores' },
    { icon: '🔑', label: 'Change Password', path: '/change-password' },
  ],
  STORE_OWNER: [
    { icon: '▦', label: 'Dashboard', path: '/owner/dashboard' },
    { icon: '🔑', label: 'Change Password', path: '/change-password' },
  ],
};

export default function Layout({ children }) {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const navItems = NAV[user?.role] || [];
  const initials = user?.name?.split(' ').map(w => w[0]).join('').slice(0, 2).toUpperCase();

  return (
    <div className="app-layout">
      <aside className="sidebar">
        <div className="sidebar-logo">
          <h2>⭐ RateStore</h2>
          <p>Platform</p>
        </div>
        <nav className="sidebar-nav">
          {navItems.map(item => (
            <button
              key={item.path}
              className={`nav-item${location.pathname === item.path ? ' active' : ''}`}
              onClick={() => navigate(item.path)}
            >
              <span className="nav-icon">{item.icon}</span>
              {item.label}
            </button>
          ))}
        </nav>
        <div className="sidebar-footer">
          <div className="user-pill">
            <div className="avatar">{initials}</div>
            <div className="user-info">
              <div className="user-name">{user?.name}</div>
              <div className="user-role">{user?.role?.toLowerCase().replace('_', ' ')}</div>
            </div>
          </div>
          <button className="nav-item btn-danger w-full" onClick={logout}>
            <span className="nav-icon">→</span> Sign Out
          </button>
        </div>
      </aside>
      <main className="main-content">{children}</main>
    </div>
  );
}
