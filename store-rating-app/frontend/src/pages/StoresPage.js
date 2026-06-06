import React, { useEffect, useState, useCallback } from 'react';
import { getStores, submitRating } from '../services/api';
import { StarRating, Spinner, Alert } from '../components/shared';

export default function StoresPage() {
  const [stores, setStores] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({ name: '', address: '' });
  const [ratingStore, setRatingStore] = useState(null);
  const [ratingValue, setRatingValue] = useState(0);
  const [submitting, setSubmitting] = useState(false);
  const [alert, setAlert] = useState({ type: '', message: '' });

  const fetchStores = useCallback(() => {
    setLoading(true);
    getStores(filters)
      .then(r => setStores(r.data.data || []))
      .finally(() => setLoading(false));
  }, [filters]);

  useEffect(() => { fetchStores(); }, [fetchStores]);

  const openRating = (store) => {
    setRatingStore(store);
    setRatingValue(store.userRating || 0);
    setAlert({ type: '', message: '' });
  };

  const handleSubmit = async () => {
    if (!ratingValue) return setAlert({ type: 'error', message: 'Please select a rating' });
    setSubmitting(true);
    try {
      await submitRating({ storeId: ratingStore.id, value: ratingValue });
      setAlert({ type: 'success', message: 'Rating submitted!' });
      setTimeout(() => { setRatingStore(null); fetchStores(); }, 1000);
    } catch (err) {
      setAlert({ type: 'error', message: err.response?.data?.message || 'Failed to submit' });
    } finally { setSubmitting(false); }
  };

  return (
    <div>
      <div className="page-header">
        <h1>Stores</h1>
        <p>Browse and rate stores on the platform</p>
      </div>

      {/* Search Bar */}
      <div className="filter-bar" style={{marginBottom: 24}}>
        <div className="form-group">
          <label>Search by Name</label>
          <input className="form-control" placeholder="Store name..."
            value={filters.name} onChange={e => setFilters({...filters, name: e.target.value})} />
        </div>
        <div className="form-group">
          <label>Search by Address</label>
          <input className="form-control" placeholder="Location..."
            value={filters.address} onChange={e => setFilters({...filters, address: e.target.value})} />
        </div>
      </div>

      {loading ? <Spinner /> : stores.length === 0 ? (
        <div className="empty-state">
          <div className="empty-icon">🏪</div>
          <p>No stores found</p>
        </div>
      ) : (
        <div className="stores-grid">
          {stores.map(store => (
            <div key={store.id} className="store-card">
              <div className="store-card-header">
                <div className="store-icon">🏪</div>
                {store.userRating && (
                  <span className="user-rating-tag">My rating: {store.userRating}★</span>
                )}
              </div>
              <h3>{store.name}</h3>
              <p className="store-address">📍 {store.address}</p>
              <div className="store-rating-row">
                <div className="avg-rating">
                  <StarRating value={Math.round(store.averageRating || 0)} readonly size="0.9rem" />
                  <span className="num">{store.averageRating ? store.averageRating.toFixed(1) : 'No ratings'}</span>
                </div>
                <button className="btn btn-primary btn-sm" onClick={() => openRating(store)}>
                  {store.userRating ? '✏ Edit' : '⭐ Rate'}
                </button>
              </div>
            </div>
          ))}
        </div>
      )}

      {/* Rating Modal */}
      {ratingStore && (
        <div className="modal-overlay" onClick={e => e.target === e.currentTarget && setRatingStore(null)}>
          <div className="modal" style={{maxWidth: 360}}>
            <div className="modal-header">
              <h3>{ratingStore.userRating ? 'Update Rating' : 'Rate Store'}</h3>
              <button className="modal-close" onClick={() => setRatingStore(null)}>✕</button>
            </div>
            <p style={{color:'var(--text2)', fontSize:'0.875rem', marginBottom:20}}>{ratingStore.name}</p>
            <Alert type={alert.type} message={alert.message} />
            <div style={{textAlign:'center', margin:'20px 0'}}>
              <StarRating value={ratingValue} onChange={setRatingValue} size="2.5rem" />
              <p style={{color:'var(--text3)', fontSize:'0.78rem', marginTop:8}}>
                {ratingValue ? ['', 'Terrible', 'Poor', 'Average', 'Good', 'Excellent'][ratingValue] : 'Click to rate'}
              </p>
            </div>
            <div className="modal-footer">
              <button className="btn btn-secondary" onClick={() => setRatingStore(null)}>Cancel</button>
              <button className="btn btn-primary" onClick={handleSubmit} disabled={submitting || !ratingValue}>
                {submitting ? 'Submitting...' : 'Submit Rating'}
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
