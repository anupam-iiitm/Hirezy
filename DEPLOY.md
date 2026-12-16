# Deploying Hirezy user-service for free (no credit card)

Stack: **Neon** (free Postgres, no card, no expiry) + **Render web service** (free Docker hosting, created manually, not via Blueprint).

> Render's Blueprint (`render.yaml`) and Render's own Postgres may ask for a card. The manual web-service route below does not need them.

## 1. Database on Neon
1. Sign up at https://neon.com (GitHub login works) and create a project, e.g. `hirezy`, region close to you (e.g. Singapore).
2. Open **Connect** and copy the connection details. Neon shows something like
   `postgresql://<user>:<password>@<host>/<dbname>?sslmode=require`
3. From it, note:
   - `DB_URL` = `jdbc:postgresql://<host>/<dbname>?sslmode=require`
   - `DB_USERNAME` = `<user>`
   - `DB_PASSWORD` = `<password>`

## 2. App on Render
1. Sign up at https://render.com with GitHub and allow access to the `Hirezy` repo.
2. **New -> Web Service** -> pick `anupam-iiitm/Hirezy`.
3. Settings:
   - Branch: `hirezy`
   - Language / Runtime: **Docker**
   - Root Directory: `job-portal-system`
   - Dockerfile Path: `./Dockerfile` (relative to the root directory)
   - Instance type: **Free**
   - Health check path: `/`
4. Environment variables: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` from step 1.
5. **Create Web Service**. The first build takes a few minutes; then open
   `https://<service-name>.onrender.com/` -- it should reply
   `Job Portal User Services------ROLE_JOB_SEEKER`.

Notes
- Free Render services sleep after ~15 min idle; the next request takes about a minute to wake.
- Pushes to the `hirezy` branch redeploy automatically.

## Running locally
```
cd job-portal-system
copy .env.example .env   # then set DB_PASSWORD
docker compose up -d --build
```
App: http://localhost:5001/
