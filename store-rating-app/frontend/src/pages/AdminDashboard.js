import React, { useEffect, useState } from 'react';
import { getAdminDashboard } from '../services/api';
import { Spinner } from '../components/shared';

export default function AdminDashboard() {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getAdminDashboard()
      .then(r => setData(r.data.data))
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <Spinner />;

  return (
    <div>
      <div className="page-header">
        <h1>Admin Dashboard</h1>
        <p>Platform overview & statistics</p>
      </div>
      <div className="stat-grid">
        <div className="stat-card">
          <div className="stat-icon">👥</div>
          <div className="stat-label">Total Users</div>
          <div className="stat-value">{data?.totalUsers ?? 0}</div>
        </div>
        <div className="stat-card">
          <div className="stat-icon">🏪</div>
          <div className="stat-label">Total Stores</div>
          <div className="stat-value">{data?.totalStores ?? 0}</div>
        </div>
        <div className="stat-card">
          <div className="stat-icon">⭐</div>
          <div className="stat-label">Total Ratings</div>
          <div className="stat-value">{data?.totalRatings ?? 0}</div>
        </div>
      </div>
      <div className="card">
        <h3 style={{ fontFamily: 'Syne', marginBottom: 12, fontSize: '1rem' }}>Quick Actions</h3>
        <div style={{ display: 'flex', gap: 12, flexWrap: 'wrap' }}>
          <a href="/admin/users" className="btn btn-secondary">👥 Manage Users</a>
          <a href="/admin/stores" className="btn btn-secondary">🏪 Manage Stores</a>
        </div>
      </div>
    </div>
  );
}
