import React, { useState } from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext';
import Layout from './components/Layout';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import AdminDashboard from './pages/AdminDashboard';
import AdminUsersPage from './pages/AdminUsersPage';
import AdminStoresPage from './pages/AdminStoresPage';
import StoresPage from './pages/StoresPage';
import OwnerDashboard from './pages/OwnerDashboard';
import ChangePasswordPage from './pages/ChangePasswordPage';
import './index.css';

function AuthGate() {
  const [view, setView] = useState('login'); // 'login' | 'register'
  const { user, loading } = useAuth();

  if (loading) return <div style={{display:'flex',alignItems:'center',justifyContent:'center',height:'100vh',color:'var(--text3)'}}>Loading...</div>;

  if (user) {
    return (
      <Layout>
        <Routes>
          {/* Admin Routes */}
          <Route path="/admin/dashboard" element={<AdminDashboard />} />
          <Route path="/admin/users" element={<AdminUsersPage />} />
          <Route path="/admin/stores" element={<AdminStoresPage />} />

          {/* User Routes */}
          <Route path="/stores" element={<StoresPage />} />

          {/* Owner Routes */}
          <Route path="/owner/dashboard" element={<OwnerDashboard />} />

          {/* Shared */}
          <Route path="/change-password" element={<ChangePasswordPage />} />

          {/* Default redirect based on role */}
          <Route path="*" element={
            <Navigate to={
              user.role === 'ADMIN' ? '/admin/dashboard' :
              user.role === 'STORE_OWNER' ? '/owner/dashboard' :
              '/stores'
            } replace />
          } />
        </Routes>
      </Layout>
    );
  }

  if (view === 'register') return <RegisterPage onShowLogin={() => setView('login')} />;
  return <LoginPage onShowRegister={() => setView('register')} />;
}

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <AuthGate />
      </BrowserRouter>
    </AuthProvider>
  );
}
