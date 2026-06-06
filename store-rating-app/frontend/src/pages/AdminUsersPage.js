import React, { useEffect, useState, useCallback } from 'react';
import { getAdminUsers, createUser, getAdminUserById } from '../services/api';
import { RoleBadge, SortableHeader, Spinner, Alert, Modal, useSortFilter, StarRating } from '../components/shared';

const PASS_REGEX = /^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,16}$/;
const EMPTY_FORM = { name: '', email: '', address: '', password: '', role: 'USER' };

export default function AdminUsersPage() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({ name: '', email: '', address: '', role: '' });
  const [showCreate, setShowCreate] = useState(false);
  const [form, setForm] = useState(EMPTY_FORM);
  const [formErrors, setFormErrors] = useState({});
  const [formAlert, setFormAlert] = useState('');
  const [creating, setCreating] = useState(false);
  const [detailUser, setDetailUser] = useState(null);

  const { sorted, sortField, sortDir, handleSort } = useSortFilter(users);

  const fetchUsers = useCallback(() => {
    setLoading(true);
    getAdminUsers(filters)
      .then(r => setUsers(r.data.data || []))
      .finally(() => setLoading(false));
  }, [filters]);

  useEffect(() => { fetchUsers(); }, [fetchUsers]);

  const validate = () => {
    const e = {};
    if (form.name.length < 4 || form.name.length > 60) e.name = 'Name must be 4–60 characters';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) e.email = 'Invalid email';
    if (form.address.length > 400) e.address = 'Max 400 characters';
    if (!PASS_REGEX.test(form.password)) e.password = 'Password: 8-16 chars, 1 uppercase, 1 special char';
    setFormErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleCreate = async (e) => {
    e.preventDefault();
    if (!validate()) return;
    setCreating(true); setFormAlert('');
    try {
      await createUser(form);
      setShowCreate(false);
      setForm(EMPTY_FORM);
      fetchUsers();
    } catch (err) {
      setFormAlert(err.response?.data?.message || 'Failed to create user');
    } finally { setCreating(false); }
  };

  const openDetail = async (id) => {
    const r = await getAdminUserById(id);
    setDetailUser(r.data.data);
  };

  const ff = (field) => ({
    value: form[field],
    onChange: e => setForm({...form, [field]: e.target.value}),
    className: `form-control${formErrors[field] ? ' error' : ''}`
  });

  return (
    <div>
      <div className="page-header flex items-center justify-between">
        <div>
          <h1>Users</h1>
          <p>Manage all users on the platform</p>
        </div>
        <button className="btn btn-primary" onClick={() => setShowCreate(true)}>+ Add User</button>
      </div>

      {/* Filters */}
      <div className="filter-bar">
        {['name','email','address'].map(f => (
          <div className="form-group" key={f}>
            <label>{f.charAt(0).toUpperCase()+f.slice(1)}</label>
            <input className="form-control" placeholder={`Filter by ${f}`}
              value={filters[f]} onChange={e => setFilters({...filters, [f]: e.target.value})} />
          </div>
        ))}
        <div className="form-group">
          <label>Role</label>
          <select className="form-control" value={filters.role} onChange={e => setFilters({...filters, role: e.target.value})}>
            <option value="">All Roles</option>
            <option value="ADMIN">Admin</option>
            <option value="USER">User</option>
            <option value="STORE_OWNER">Store Owner</option>
          </select>
        </div>
      </div>

      {loading ? <Spinner /> : (
        <div className="table-wrapper">
          <table>
            <thead>
              <tr>
                <SortableHeader label="Name" field="name" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <SortableHeader label="Email" field="email" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <SortableHeader label="Address" field="address" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <SortableHeader label="Role" field="role" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {sorted.length === 0 ? (
                <tr><td colSpan="5" style={{textAlign:'center', color:'var(--text3)', padding:'40px'}}>No users found</td></tr>
              ) : sorted.map(u => (
                <tr key={u.id}>
                  <td><strong>{u.name}</strong></td>
                  <td>{u.email}</td>
                  <td style={{maxWidth:200, overflow:'hidden', textOverflow:'ellipsis', whiteSpace:'nowrap'}}>{u.address}</td>
                  <td><RoleBadge role={u.role} /></td>
                  <td>
                    <button className="btn btn-secondary btn-sm" onClick={() => openDetail(u.id)}>View</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {/* Create User Modal */}
      {showCreate && (
        <Modal title="Add New User" onClose={() => { setShowCreate(false); setForm(EMPTY_FORM); setFormErrors({}); setFormAlert(''); }}
          footer={<>
            <button className="btn btn-secondary" onClick={() => setShowCreate(false)}>Cancel</button>
            <button className="btn btn-primary" onClick={handleCreate} disabled={creating}>{creating ? 'Creating...' : 'Create User'}</button>
          </>}>
          <Alert type="error" message={formAlert} />
          <div className="form-group">
            <label>Full Name</label>
            <input type="text" placeholder="Min 4, Max 60 characters" {...ff('name')} />
            {formErrors.name && <p className="form-error">{formErrors.name}</p>}
          </div>
          <div className="form-group">
            <label>Email</label>
            <input type="email" placeholder="user@example.com" {...ff('email')} />
            {formErrors.email && <p className="form-error">{formErrors.email}</p>}
          </div>
          <div className="form-group">
            <label>Address</label>
            <textarea rows="2" placeholder="Max 400 characters" {...ff('address')} style={{resize:'none'}} />
            {formErrors.address && <p className="form-error">{formErrors.address}</p>}
          </div>
          <div className="form-group">
            <label>Password</label>
            <input type="password" placeholder="8-16 chars, uppercase + special char" {...ff('password')} />
            {formErrors.password && <p className="form-error">{formErrors.password}</p>}
          </div>
          <div className="form-group">
            <label>Role</label>
            <select {...ff('role')}>
              <option value="USER">User</option>
              <option value="ADMIN">Admin</option>
              <option value="STORE_OWNER">Store Owner</option>
            </select>
          </div>
        </Modal>
      )}

      {/* Detail Modal */}
      {detailUser && (
        <Modal title="User Details" onClose={() => setDetailUser(null)}
          footer={<button className="btn btn-secondary" onClick={() => setDetailUser(null)}>Close</button>}>
          <div style={{display:'flex', flexDirection:'column', gap:14}}>
            {[['Name', detailUser.name], ['Email', detailUser.email], ['Address', detailUser.address]].map(([l, v]) => (
              <div key={l}>
                <p style={{fontSize:'0.72rem', textTransform:'uppercase', letterSpacing:'0.06em', color:'var(--text3)', marginBottom:3}}>{l}</p>
                <p style={{color:'var(--text)', fontSize:'0.9rem'}}>{v}</p>
              </div>
            ))}
            <div>
              <p style={{fontSize:'0.72rem', textTransform:'uppercase', letterSpacing:'0.06em', color:'var(--text3)', marginBottom:3}}>Role</p>
              <RoleBadge role={detailUser.role} />
            </div>
            {detailUser.role === 'STORE_OWNER' && (
              <div>
                <p style={{fontSize:'0.72rem', textTransform:'uppercase', letterSpacing:'0.06em', color:'var(--text3)', marginBottom:3}}>Store Rating</p>
                <div style={{display:'flex', alignItems:'center', gap:8}}>
                  <StarRating value={Math.round(detailUser.storeRating || 0)} readonly />
                  <span style={{color:'var(--yellow)', fontWeight:700}}>{detailUser.storeRating ? detailUser.storeRating.toFixed(1) : 'N/A'}</span>
                </div>
              </div>
            )}
          </div>
        </Modal>
      )}
    </div>
  );
}
