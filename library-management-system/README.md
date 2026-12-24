# Library Management System

An original full-stack implementation inspired by a Java/Spring Boot + React library-management tutorial series.

## Stack

- Java 21
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA / Hibernate
- MySQL
- React + Vite
- Redux Toolkit
- React Router
- Axios
- Tailwind CSS

## Included features

- Register/login with JWT
- Role-aware backend security (`USER`, `ADMIN`)
- Book catalog, search and inventory
- Genre hierarchy
- Borrow / return / renew
- Reservation queue
- Automatic overdue fine calculation on read/return
- Wishlist
- Reviews and ratings (verified borrowers)
- Subscription plans
- Admin statistics
- Razorpay-ready payment endpoint placeholder
- Docker Compose for MySQL

## Run

### 1. Database

```bash
docker compose up -d mysql
```

### 2. Backend

```bash
cd backend
./mvnw spring-boot:run
```

Or with Maven installed:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

Default admin seeded on first run:

- email: `admin@library.local`
- password: `Admin@123`

Change these credentials immediately for any real deployment.

### 3. Frontend

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

## Environment

Backend values can be changed in `backend/src/main/resources/application.yml`.

Frontend API base URL can be changed using:

```env
VITE_API_URL=http://localhost:8080/api
```

## Main API routes

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/books`
- `GET /api/books/{id}`
- `POST /api/admin/books`
- `PUT /api/admin/books/{id}`
- `DELETE /api/admin/books/{id}`
- `POST /api/loans/borrow/{bookId}`
- `POST /api/loans/{loanId}/return`
- `POST /api/loans/{loanId}/renew`
- `POST /api/reservations/{bookId}`
- `GET /api/reservations/me`
- `POST /api/wishlist/{bookId}`
- `GET /api/wishlist`
- `POST /api/reviews/{bookId}`
- `GET /api/reviews/book/{bookId}`
- `GET /api/subscriptions/plans`
- `POST /api/subscriptions/{planId}`
- `GET /api/admin/stats`

## Note

This is newly written source code and is not a copy of the tutorial creator's private/unpublished repository.
