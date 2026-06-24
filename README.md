# dot tutor — Backend

REST API backend for the **dot tutor** tutoring platform. It serves the
[dot tutor React frontend](https://github.com/DOTWAJU/) — auth, tutors, students,
bookings, assignments, helpdesk, tutor requests, payments and an admin console.

## Tech stack

- **Java 21** (Temurin)
- **Spring Boot 3.5** — Web, Security, Validation
- **Spring Data MongoDB**
- **JWT** auth ([jjwt](https://github.com/jwtk/jjwt) 0.12, HS256)
- **Gradle** (wrapper included — no local Gradle needed)

## Prerequisites

- JDK 21 on the `PATH`
- A running **MongoDB** (defaults to `mongodb://localhost:27017/dottutor`)

## Running locally

```bash
# Linux/macOS
./gradlew bootRun

# Windows
gradlew.bat bootRun
```

Or build a runnable jar:

```bash
./gradlew bootJar
java -jar build/libs/backend-0.0.1-SNAPSHOT.jar
```

The API starts on http://localhost:8080. On first start, a seeder creates the
20 subjects and the three demo accounts below (idempotent — safe to re-run).

## Configuration

All settings have sensible defaults and can be overridden with environment variables
(see [`application.yml`](src/main/resources/application.yml)):

| Variable                    | Default                                   | Description                               |
| --------------------------- | ----------------------------------------- | ----------------------------------------- |
| `MONGODB_URI`               | `mongodb://localhost:27017/dottutor`      | MongoDB connection string                 |
| `SERVER_PORT`               | `8080`                                    | HTTP port                                 |
| `APP_JWT_SECRET`            | dev secret (**change in production**)     | HS256 signing key (≥ 32 bytes)            |
| `APP_JWT_EXPIRATION_MS`     | `86400000` (24h)                          | Token lifetime in milliseconds            |
| `APP_CORS_ALLOWED_ORIGINS`  | `http://localhost:5173,http://localhost:3000` | Comma-separated allowed frontend origins |
| `APP_SEED_ENABLED`          | `true`                                    | Seed demo data on startup                 |

## Demo accounts

| Role    | Email                   | Password     |
| ------- | ----------------------- | ------------ |
| Student | student@dot-tutor.com   | student123   |
| Tutor   | tutor@dot-tutor.com     | tutor123     |
| Admin   | admin@dot-tutor.com     | admin123     |

## Authentication

Obtain a token from `POST /api/auth/login`, then send it on protected requests:

```
Authorization: Bearer <token>
```

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"student@dot-tutor.com","password":"student123"}'
```

## API overview

### Auth (public)
| Method | Path                          | Description                       |
| ------ | ----------------------------- | --------------------------------- |
| POST   | `/api/auth/register/student`  | Register a student                |
| POST   | `/api/auth/register/tutor`    | Register a tutor (pending review) |
| POST   | `/api/auth/login`             | Log in, returns a JWT             |
| GET    | `/api/auth/me`                | Current user (authenticated)      |

### Subjects & Tutors (public reads)
| Method | Path                          | Description                       |
| ------ | ----------------------------- | --------------------------------- |
| GET    | `/api/subjects`               | List subjects                     |
| GET    | `/api/subjects/{name}/tutors` | Tutors teaching a subject         |
| GET    | `/api/tutors`                 | List approved tutors              |
| GET    | `/api/tutors/{id}`            | Tutor by id                       |

### Profiles (authenticated)
| Method | Path                  | Description                       |
| ------ | --------------------- | --------------------------------- |
| GET    | `/api/students/me`    | My student profile                |
| PUT    | `/api/students/me`    | Update my student profile         |
| GET    | `/api/tutors/me`      | My tutor profile                  |
| PUT    | `/api/tutors/me`      | Update my tutor profile           |

### Bookings (student)
`GET /api/bookings` · `POST /api/bookings` · `GET /api/bookings/{id}` ·
`POST /api/bookings/{id}/complete?date=` · `DELETE /api/bookings/{id}`

### Assignments
`GET /api/assignments` (role-aware) · `POST /api/assignments` (tutor) ·
`GET /api/assignments/{id}` · `POST /api/assignments/{id}/submit` (student) ·
`POST /api/assignments/{id}/grade` (tutor)

### Helpdesk tickets
`GET /api/tickets` · `POST /api/tickets` · `GET /api/tickets/{id}` ·
`PUT /api/tickets/{id}/status?status=` · `POST /api/tickets/{id}/respond`

### Tutor requests (student → admin)
`GET /api/tutor-requests` · `POST /api/tutor-requests` · `GET /api/tutor-requests/{id}`

### Payments (student)
`GET /api/payments` · `POST /api/payments` · `GET /api/payments/{id}`

### Admin (ROLE_ADMIN only)
| Method | Path                                | Description                  |
| ------ | ----------------------------------- | ---------------------------- |
| GET    | `/api/admin/students`               | All students                 |
| GET    | `/api/admin/tutors`                 | All tutors                   |
| GET    | `/api/admin/tutors/pending`         | Pending tutor applications   |
| POST   | `/api/admin/tutors/{id}/approve`    | Approve a tutor              |
| POST   | `/api/admin/tutors/{id}/reject`     | Reject a tutor               |
| GET    | `/api/admin/tutor-requests`         | All tutor requests           |
| PUT    | `/api/admin/tutor-requests/{id}`    | Update request status        |
| GET    | `/api/admin/tickets`                | All helpdesk tickets         |
| GET    | `/api/admin/analytics`              | Platform counts & revenue    |

## Project structure

```
src/main/java/com/dottutor/backend/
├── auth/         Registration, login, JWT issuance
├── security/     JwtService, auth filter, user details, current-user helper
├── config/       Security/CORS config, data seeder
├── common/       Shared models + global exception handling
├── user/         User identity + Role
├── student/      Student profiles
├── tutor/        Tutor profiles (BasicInfo + AcademicInfo)
├── subject/      Subject catalogue
├── booking/      Lesson bookings
├── assignment/   Assignments, submissions, grading
├── helpdesk/     Support tickets
├── tutorrequest/ Tutor-matching requests
├── payment/      Payments
└── admin/        Admin operations + analytics
```

## Tests

```bash
./gradlew test
```

Unit tests cover JWT issuance/validation and run without MongoDB. Build with
`./gradlew build`.

## Notes

- Passwords are hashed with BCrypt; the JWT secret and Mongo URI should be set via
  environment variables in any non-local environment.
- File uploads (CVs, assignment files) are modelled as references (`FileRef`); wire up
  object storage (e.g. S3/GridFS) before using them in production.
