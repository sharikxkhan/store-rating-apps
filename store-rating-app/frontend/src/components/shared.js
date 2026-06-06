import React, { useState } from 'react';

// ---- Star Rating ----
export const StarRating = ({ value, onChange, readonly = false, size = '1rem' }) => {
  const [hover, setHover] = useState(0);
  return (
    <div className="stars">
      {[1,2,3,4,5].map(s => (
        <span
          key={s}
          className={`star${(hover || value) >= s ? ' filled' : ''}${readonly ? ' readonly' : ''}`}
          style={{ fontSize: size }}
          onClick={() => !readonly && onChange && onChange(s)}
          onMouseEnter={() => !readonly && setHover(s)}
          onMouseLeave={() => !readonly && setHover(0)}
        >★</span>
      ))}
    </div>
  );
};

// ---- Badge ----
export const RoleBadge = ({ role }) => {
  const map = {
    ADMIN: ['badge badge-admin', 'Admin'],
    USER: ['badge badge-user', 'User'],
    STORE_OWNER: ['badge badge-owner', 'Store Owner'],
  };
  const [cls, label] = map[role] || ['badge', role];
  return <span className={cls}>{label}</span>;
};

// ---- SortableHeader ----
export const SortableHeader = ({ label, field, sortField, sortDir, onSort }) => {
  const isActive = sortField === field;
  return (
    <th className={isActive ? 'sorted' : ''} onClick={() => onSort(field)}>
      {label} {isActive ? (sortDir === 'asc' ? ' ↑' : ' ↓') : ' ↕'}
    </th>
  );
};

// ---- Spinner ----
export const Spinner = () => (
  <div className="loading"><div className="spinner"></div> Loading...</div>
);

// ---- Alert ----
export const Alert = ({ type = 'error', message }) =>
  message ? <div className={`alert alert-${type}`}>
    {type === 'error' ? '⚠' : '✓'} {message}
  </div> : null;

// ---- Modal ----
export const Modal = ({ title, onClose, children, footer }) => (
  <div className="modal-overlay" onClick={e => e.target === e.currentTarget && onClose()}>
    <div className="modal">
      <div className="modal-header">
        <h3>{title}</h3>
        <button className="modal-close" onClick={onClose}>✕</button>
      </div>
      {children}
      {footer && <div className="modal-footer">{footer}</div>}
    </div>
  </div>
);

// ---- useSortAndFilter hook ----
export const useSortFilter = (data) => {
  const [sortField, setSortField] = useState('');
  const [sortDir, setSortDir] = useState('asc');

  const handleSort = (field) => {
    if (sortField === field) setSortDir(d => d === 'asc' ? 'desc' : 'asc');
    else { setSortField(field); setSortDir('asc'); }
  };

  const sorted = [...(data || [])].sort((a, b) => {
    if (!sortField) return 0;
    const av = a[sortField] ?? '';
    const bv = b[sortField] ?? '';
    return sortDir === 'asc'
      ? String(av).localeCompare(String(bv))
      : String(bv).localeCompare(String(av));
  });

  return { sorted, sortField, sortDir, handleSort };
};
