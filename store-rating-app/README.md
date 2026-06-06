# ⭐ RateStore — Store Rating Platform

Full-stack application built with **Spring Boot + MySQL + React**.

---

## 🗂 Project Structure

```
store-rating-app/
├── backend/          ← Spring Boot (Java 17)
│   ├── pom.xml
│   └── src/main/java/com/storerating/
│       ├── entity/       User, Store, Rating
│       ├── repository/   JPA Repositories
│       ├── dto/          Request/Response objects
│       ├── service/      Business logic
│       ├── controller/   REST endpoints
│       ├── security/     JWT + Spring Security
│       └── config/       SecurityConfig, DataInitializer
└── frontend/         ← React 18
    └── src/
        ├── pages/        All page components
        ├── components/   Shared UI (Table, Modal, Stars…)
        ├── context/      AuthContext
        └── services/     Axios API calls
```

---

## ⚙️ Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+
- Node.js 18+

---

## 🗄️ Database Setup

```sql
CREATE DATABASE store_rating_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Update credentials in `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=yourpassword
```

Tables are auto-created by Hibernate (`ddl-auto=update`).

---

## 🚀 Running the Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Server starts on **http://localhost:8080**

**Default Admin Account** (auto-seeded on first run):
- Email: `admin@storerating.com`
- Password: `Admin@123`

---

## 🖥️ Running the Frontend

```bash
cd frontend
npm install
npm start
```

App opens on **http://localhost:3000**

---

## 🔑 User Roles & Access

| Role         | Access |
|--------------|--------|
| **ADMIN**    | Dashboard stats · Add users/stores · View/filter all data |
| **USER**     | Browse stores · Submit/edit ratings · Change password |
| **STORE_OWNER** | View own store's ratings & average · Change password |

---

## 📋 API Endpoints

### Auth (Public)
| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/auth/login` | Login → returns JWT |
| POST | `/api/auth/register` | Register (USER role only) |
| PUT | `/api/auth/change-password` | Change own password |

### Admin (ADMIN only)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/admin/dashboard` | Total users/stores/ratings |
| POST | `/api/admin/users` | Create user (any role) |
| GET | `/api/admin/users?name=&email=&address=&role=` | List/filter users |
| GET | `/api/admin/users/{id}` | User detail (incl. store rating for owners) |
| POST | `/api/admin/stores` | Create store |
| GET | `/api/admin/stores?name=&address=` | List/filter stores |

### Stores (USER)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/stores?name=&address=` | Browse stores with user's own rating |
| POST | `/api/stores/ratings` | Submit or update rating (1–5) |

### Store Owner
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/store-owner/dashboard` | Average rating + list of raters |

---

## ✅ Form Validations

| Field | Rule |
|-------|------|
| Name | Min 20, Max 60 characters |
| Email | Standard email format |
| Address | Max 400 characters |
| Password | 8–16 chars · ≥1 uppercase · ≥1 special character |
| Rating | 1–5 integer |

---

## 🗃️ Database Schema

```
users
  id, name(60), email(100 unique), address(400), password, role(ADMIN/USER/STORE_OWNER)

stores
  id, name(60), email(100 unique), address(400), owner_id → users.id

ratings
  id, value(1-5), user_id → users.id, store_id → stores.id
  UNIQUE(user_id, store_id)  -- one rating per user per store
```

---

## 🔐 Security

- Stateless JWT authentication (24h expiry)
- BCrypt password hashing
- Role-based access via Spring Security `@PreAuthorize`
- CORS configured for `http://localhost:3000`

---

## 💡 Notes

- Normal users register themselves via the Register page
- Admin creates Store Owner users, then assigns them to stores
- A user can submit only one rating per store, but can update it
- All tables support ascending/descending sort on key columns
