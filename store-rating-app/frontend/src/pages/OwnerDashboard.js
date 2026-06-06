import React, { useEffect, useState } from 'react';
import { getOwnerDashboard } from '../services/api';
import { StarRating, SortableHeader, useSortFilter, Spinner } from '../components/shared';

export default function OwnerDashboard() {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getOwnerDashboard()
      .then(r => setData(r.data.data))
      .catch(() => setData(null))
      .finally(() => setLoading(false));
  }, []);

  const { sorted, sortField, sortDir, handleSort } = useSortFilter(data?.userRatings || []);

  if (loading) return <Spinner />;
  if (!data) return (
    <div className="empty-state">
      <div className="empty-icon">🏪</div>
      <p>No store assigned to your account. Contact an administrator.</p>
    </div>
  );

  return (
    <div>
      <div className="page-header">
        <h1>Store Dashboard</h1>
        <p>{data.storeName} · {data.storeAddress}</p>
      </div>

      <div className="stat-grid" style={{marginBottom: 28}}>
        <div className="stat-card">
          <div className="stat-icon">⭐</div>
          <div className="stat-label">Average Rating</div>
          <div className="stat-value" style={{color:'var(--yellow)'}}>
            {data.averageRating ? data.averageRating.toFixed(1) : '—'}
          </div>
        </div>
        <div className="stat-card">
          <div className="stat-icon">📊</div>
          <div className="stat-label">Total Ratings</div>
          <div className="stat-value">{data.totalRatings}</div>
        </div>
      </div>

      <div style={{marginBottom: 16}}>
        <StarRating value={Math.round(data.averageRating || 0)} readonly size="1.6rem" />
      </div>

      <div className="page-header" style={{marginBottom: 16}}>
        <h1 style={{fontSize:'1.2rem'}}>User Ratings</h1>
      </div>

      <div className="table-wrapper">
        <table>
          <thead>
            <tr>
              <SortableHeader label="User" field="userName" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
              <SortableHeader label="Email" field="userEmail" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
              <SortableHeader label="Rating" field="value" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
            </tr>
          </thead>
          <tbody>
            {sorted.length === 0 ? (
              <tr><td colSpan="3" style={{textAlign:'center', color:'var(--text3)', padding:'40px'}}>No ratings yet</td></tr>
            ) : sorted.map(r => (
              <tr key={r.id}>
                <td><strong>{r.userName}</strong></td>
                <td>{r.userEmail}</td>
                <td>
                  <div style={{display:'flex', alignItems:'center', gap:8}}>
                    <StarRating value={r.value} readonly size="0.9rem" />
                    <span style={{color:'var(--yellow)', fontWeight:700}}>{r.value}</span>
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
