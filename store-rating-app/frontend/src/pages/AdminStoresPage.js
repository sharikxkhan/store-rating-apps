import React, { useEffect, useState, useCallback } from 'react';
import { getAdminStores, createStore, getAdminUsers } from '../services/api';
import { SortableHeader, Spinner, Alert, Modal, useSortFilter, StarRating } from '../components/shared';

const EMPTY_FORM = { name: '', email: '', address: '', ownerId: '' };

export default function AdminStoresPage() {
  const [stores, setStores] = useState([]);
  const [owners, setOwners] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({ name: '', address: '' });
  const [showCreate, setShowCreate] = useState(false);
  const [form, setForm] = useState(EMPTY_FORM);
  const [formErrors, setFormErrors] = useState({});
  const [formAlert, setFormAlert] = useState('');
  const [creating, setCreating] = useState(false);

  const { sorted, sortField, sortDir, handleSort } = useSortFilter(stores);

  const fetchStores = useCallback(() => {
    setLoading(true);
    getAdminStores(filters)
      .then(r => setStores(r.data.data || []))
      .finally(() => setLoading(false));
  }, [filters]);

  useEffect(() => { fetchStores(); }, [fetchStores]);

  useEffect(() => {
    getAdminUsers({ role: 'STORE_OWNER' }).then(r => setOwners(r.data.data || []));
  }, []);

  const validate = () => {
    const e = {};
    if (form.name.length < 4 || form.name.length > 60) e.name = 'Name must be 4–60 characters';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) e.email = 'Invalid email';
    if (form.address.length > 400) e.address = 'Max 400 characters';
    setFormErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleCreate = async (e) => {
    e.preventDefault();
    if (!validate()) return;
    setCreating(true); setFormAlert('');
    try {
      await createStore({ ...form, ownerId: form.ownerId || null });
      setShowCreate(false);
      setForm(EMPTY_FORM);
      fetchStores();
    } catch (err) {
      setFormAlert(err.response?.data?.message || 'Failed to create store');
    } finally { setCreating(false); }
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
          <h1>Stores</h1>
          <p>Manage all registered stores</p>
        </div>
        <button className="btn btn-primary" onClick={() => setShowCreate(true)}>+ Add Store</button>
      </div>

      <div className="filter-bar">
        {['name','address'].map(f => (
          <div className="form-group" key={f}>
            <label>{f.charAt(0).toUpperCase()+f.slice(1)}</label>
            <input className="form-control" placeholder={`Filter by ${f}`}
              value={filters[f]} onChange={e => setFilters({...filters, [f]: e.target.value})} />
          </div>
        ))}
      </div>

      {loading ? <Spinner /> : (
        <div className="table-wrapper">
          <table>
            <thead>
              <tr>
                <SortableHeader label="Name" field="name" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <SortableHeader label="Email" field="email" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <SortableHeader label="Address" field="address" sortField={sortField} sortDir={sortDir} onSort={handleSort} />
                <th>Rating</th>
                <th>Owner</th>
              </tr>
            </thead>
            <tbody>
              {sorted.length === 0 ? (
                <tr><td colSpan="5" style={{textAlign:'center', color:'var(--text3)', padding:'40px'}}>No stores found</td></tr>
              ) : sorted.map(s => (
                <tr key={s.id}>
                  <td><strong>{s.name}</strong></td>
                  <td>{s.email}</td>
                  <td style={{maxWidth:180, overflow:'hidden', textOverflow:'ellipsis', whiteSpace:'nowrap'}}>{s.address}</td>
                  <td>
                    <div style={{display:'flex', alignItems:'center', gap:6}}>
                      <StarRating value={Math.round(s.averageRating||0)} readonly size="0.85rem" />
                      <span style={{color:'var(--yellow)', fontWeight:700, fontSize:'0.85rem'}}>
                        {s.averageRating ? s.averageRating.toFixed(1) : '—'}
                      </span>
                    </div>
                  </td>
                  <td>{s.ownerName || <span style={{color:'var(--text3)'}}>Unassigned</span>}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {showCreate && (
        <Modal title="Add New Store" onClose={() => { setShowCreate(false); setForm(EMPTY_FORM); setFormErrors({}); setFormAlert(''); }}
          footer={<>
            <button className="btn btn-secondary" onClick={() => setShowCreate(false)}>Cancel</button>
            <button className="btn btn-primary" onClick={handleCreate} disabled={creating}>{creating ? 'Creating...' : 'Create Store'}</button>
          </>}>
          <Alert type="error" message={formAlert} />
          <div className="form-group">
            <label>Store Name</label>
            <input type="text" placeholder="Min 4, Max 60 characters" {...ff('name')} />
            {formErrors.name && <p className="form-error">{formErrors.name}</p>}
          </div>
          <div className="form-group">
            <label>Email</label>
            <input type="email" placeholder="store@example.com" {...ff('email')} />
            {formErrors.email && <p className="form-error">{formErrors.email}</p>}
          </div>
          <div className="form-group">
            <label>Address</label>
            <textarea rows="2" placeholder="Max 400 characters" {...ff('address')} style={{resize:'none'}} />
            {formErrors.address && <p className="form-error">{formErrors.address}</p>}
          </div>
          <div className="form-group">
            <label>Assign Owner (Optional)</label>
            <select {...ff('ownerId')}>
              <option value="">— No Owner —</option>
              {owners.map(o => <option key={o.id} value={o.id}>{o.name}</option>)}
            </select>
          </div>
        </Modal>
      )}
    </div>
  );
}
