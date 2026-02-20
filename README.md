# ComponentCatalog – Computer Components & Reviews (University Project)

University full‑stack project for managing a **catalog of computer components** and (in the JPA profile) **user reviews**.

- **Backend (Java / Gradle)**: multi-module project; Spring Boot REST API + MySQL (plus optional desktop + servlet webapp modules).
- **Frontend (React / Vite / TypeScript)**: SPA that consumes the REST API to list/create/update/delete components and manage reviews.

## Repository structure

```
backend/
  krim2255/                 # Gradle multi-project build
    krim2255-backend/       # Core/domain + persistence helpers (non-Spring)
    krim2255-spring/        # Spring Boot REST API (used by the React SPA)
    krim2255-desktop/       # Desktop UI (Java application)
    krim2255-web/           # Servlet WAR for external Tomcat
    createdatabase.sql      # MySQL schema bootstrap

frontend/
  krim2255/                 # Vite + React SPA
```

## Tech stack

- **Backend**: Java, Gradle, Spring Boot, Spring Web, Spring Data JPA (profile-dependent), MySQL
- **Frontend**: React, TypeScript, Vite, MUI, TanStack Query, Axios, i18next

## Prerequisites

- **Java**: JDK **21+** 
- **Node.js**: 18+ recommended
- **MySQL**: local instance if using the backend DB profiles

## Quick start (recommended path: Spring REST API + React SPA)

### 1) Create the database (MySQL)

Run the SQL script from:

- [backend/krim2255/createdatabase.sql](backend/krim2255/createdatabase.sql)

It creates a database named `components_database` and a `components` table.

Default credentials used by the backend configs:

- user: `root`
- password: `root`

Adjust these in the Spring profile config if your local setup differs.

### 2) Start the backend (Spring Boot)

From the backend Gradle root:

```powershell
cd backend/krim2255
./gradlew.bat :krim2255-spring:bootRun
```

By default, the Spring module activates the `jpa` profile (see `application.yaml`).
Spring Boot defaults to port **8080**, which matches the frontend’s current API base URL.

To override the active profile:

```powershell
./gradlew.bat :krim2255-spring:bootRun --args='--spring.profiles.active=jpa'
```

### 3) Start the frontend (Vite dev server)

```powershell
cd frontend/krim2255
npm install
npm run dev
```

## API overview (Spring module)

Base URL (local): `http://localhost:8080`

### Components

- `GET /components`
- `GET /components?inStock=true|false`
- `GET /components/{id}`
- `POST /components`
- `PUT /components/{id}`
- `DELETE /components/{id}`

### Reviews (JPA profile only)

The review controller is annotated with `@Profile("jpa")`, so these routes are available only when
the Spring app runs with the `jpa` profile:

- `GET /components/{componentId}/reviews`
- `POST /components/{componentId}/reviews`
- `GET /components/{componentId}/reviews/{reviewId}`
- `DELETE /components/{componentId}/reviews/{reviewId}`

## Configuration notes

### Spring profiles

Spring profiles live under:

- [backend/krim2255/krim2255-spring/src/main/resources/](backend/krim2255/krim2255-spring/src/main/resources/)
  - application.yaml (defaults to `jpa`)
  - application-jpa.yaml
  - application-jdbc.yaml
  - application-mem.yaml

Notes:

- `jpa` profile uses MySQL database `components_database` and enables Hibernate DDL auto-update.
- `jdbc` profile currently points to `jdbc:mysql://localhost/db_components` (different DB name).
  If you want to use `jdbc`, either create that database as well or update the URL to match your DB.
- `mem` profile disables datasource/JPA autoconfiguration.

### Frontend API base URL

The SPA currently calls the backend at:

- [frontend/krim2255/src/api/common.api.ts](frontend/krim2255/src/api/common.api.ts) → `http://localhost:8080/components`

If you change backend host/port/context path, update it there.

### Firebase / PWA

The frontend includes Firebase Cloud Messaging + PWA config.
Firebase configuration is currently in source ([frontend/krim2255/src/firebase.ts](frontend/krim2255/src/firebase.ts)). For a real
deployment, you typically replace those values with your own project config.

## Other backend modules (optional)

### Desktop UI

Runs the desktop application (module entrypoint is configured in Gradle):

```powershell
cd backend/krim2255
./gradlew.bat :krim2255-desktop:run
```

### Servlet webapp (WAR) + external Tomcat

Build the WAR:

```powershell
cd backend/krim2255
./gradlew.bat :krim2255-web:war
```

Deploy to Tomcat using the provided Gradle task (requires `CATALINA_HOME`):

```powershell
$env:CATALINA_HOME = 'C:\path\to\apache-tomcat'
./gradlew.bat :krim2255-web:deploy
```

## Useful commands

### Backend

```powershell
cd backend/krim2255
./gradlew.bat build
./gradlew.bat test
```

### Frontend

```powershell
cd frontend/krim2255
npm run lint
npm run build
npm run preview
```

## Common issues

- **MySQL connection fails**: verify MySQL is running, DB exists, and credentials in the active Spring profile match.
- **Reviews endpoints 404**: run Spring with `--spring.profiles.active=jpa`.
- **CORS**: controllers are configured with `@CrossOrigin(origins = "*")` for local development.
