# Deployment — Backend (Railway)

The backend is deployed to [Railway](https://railway.app) via GitHub Actions
([.github/workflows/deploy.yml](.github/workflows/deploy.yml)). Every push to `main`
builds + tests with Gradle, then `railway up` ships the Docker image. Pull requests
run the build/test job only.

## One-time setup

### 1. MongoDB Atlas (database)

1. Create a free **M0** cluster at <https://www.mongodb.com/atlas>.
2. Create a database user and copy the connection string (the SRV URI).
3. Under **Network Access**, allow Railway to connect — easiest is `0.0.0.0/0`
   (or restrict to Railway's egress IPs).
4. Append the database name, e.g.
   `mongodb+srv://USER:PASS@cluster0.xxxxx.mongodb.net/dottutor?retryWrites=true&w=majority`

### 2. Railway project

1. Create a project at <https://railway.app> and add an **empty service** (e.g.
   `dottutor-backend`). Railway builds from the repo's [Dockerfile](Dockerfile).
2. Generate a **project token**: Project → Settings → Tokens.
3. Set the service **Variables** (below).

### 3. GitHub configuration (repo: `DOTWAJU/dotTutorBknd`)

| Type     | Name                    | Value                                  |
| -------- | ----------------------- | -------------------------------------- |
| Secret   | `RAILWAY_TOKEN`         | The Railway project token              |
| Variable | `RAILWAY_SERVICE_NAME`  | The service name, e.g. `dottutor-backend` |

(Settings → Secrets and variables → Actions.)

## Railway environment variables

| Variable                   | Required | Example / notes                                              |
| -------------------------- | -------- | ----------------------------------------------------------- |
| `MONGODB_URI`              | ✅       | Atlas SRV connection string (see above)                     |
| `APP_JWT_SECRET`           | ✅       | Random string ≥ 32 bytes — generate with `openssl rand -base64 48` |
| `APP_CORS_ALLOWED_ORIGINS` | ✅       | Your Cloudflare Pages URL(s), comma-separated, e.g. `https://dottutor.pages.dev` |
| `APP_JWT_EXPIRATION_MS`    | ⬜       | Defaults to `86400000` (24h)                                |
| `APP_SEED_ENABLED`         | ⬜       | Set `false` after the first boot to stop re-seeding demo data |
| `PORT`                     | auto     | Injected by Railway; the app binds to it automatically       |

## Notes

- **Port:** Railway injects `PORT`; `application.yml` binds to `${PORT:${SERVER_PORT:8080}}`.
- **Health check:** `GET /actuator/health` is public — set it as the Railway healthcheck path.
- **CORS:** `APP_CORS_ALLOWED_ORIGINS` **must** include the exact frontend origin or the
  browser will block requests.
- **First deploy:** deploy the backend first, copy its public Railway URL, then set that as
  the frontend's `VITE_API_URL`.
