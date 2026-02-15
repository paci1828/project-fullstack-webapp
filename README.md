# SubscriptionFlow - Running Instructions

## Prerequisites
- Java 21+
- Maven
- Node.js 18+
- Docker & Docker Compose

## 1. Start Database
Run MySQL and Adminer using Docker Compose:
```bash
docker-compose up -d
```
- MySQL will run on port `3306`.
- Adminer (DB UI) will be available at `http://localhost:8081`.
  - System: MySQL
  - Server: `mysql`
  - Username: `root`
  - Password: `root`
  - Database: `subscriptionflow`

## 2. Start Backend (Spring Boot)
Navigate to the `backend` directory and run:
```bash
cd backend
mvn spring-boot:run
```
- Server will start on `http://localhost:8080`.
- API Base URL: `http://localhost:8080/api/v1`.

## 3. Start Frontend (Next.js)
Navigate to the `frontend` directory and run:
```bash
cd frontend
npm run dev
```
- App will be available at `http://localhost:3000`.

## Testing the Application
1.  Go to `http://localhost:3000/register`.
2.  Create a new account (creates an Organization automatically).
3.  You will be redirected to Dashboard (not implemented yet) or Login.
4.  Check the Database/Adminer to see the new User and Organization.
