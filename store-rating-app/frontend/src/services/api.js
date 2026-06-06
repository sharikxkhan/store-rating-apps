import axios from 'axios';

const API = axios.create({ baseURL: '/api' });

API.interceptors.request.use(config => {
  const token = localStorage.getItem('token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

API.interceptors.response.use(
  res => res,
  err => {
    if (err.response?.status === 401) {
      localStorage.clear();
      window.location.href = '/login';
    }
    return Promise.reject(err);
  }
);

// Auth
export const login = (data) => API.post('/auth/login', data);
export const register = (data) => API.post('/auth/register', data);
export const changePassword = (data) => API.put('/auth/change-password', data);

// Admin
export const getAdminDashboard = () => API.get('/admin/dashboard');
export const createUser = (data) => API.post('/admin/users', data);
export const getAdminUsers = (params) => API.get('/admin/users', { params });
export const getAdminUserById = (id) => API.get(`/admin/users/${id}`);
export const createStore = (data) => API.post('/admin/stores', data);
export const getAdminStores = (params) => API.get('/admin/stores', { params });

// Stores (Normal User)
export const getStores = (params) => API.get('/stores', { params });
export const submitRating = (data) => API.post('/stores/ratings', data);

// Store Owner
export const getOwnerDashboard = () => API.get('/store-owner/dashboard');

export default API;
