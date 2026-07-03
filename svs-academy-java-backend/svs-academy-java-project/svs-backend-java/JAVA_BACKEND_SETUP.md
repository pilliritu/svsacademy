# SVS Academy — Backend Setup Guide (Java / Spring Boot)

This project's backend has been rebuilt in **Java (Spring Boot)**. Firebase is
no longer used anywhere in the front-end. The backend gives you:

- ✅ Student sign up & login (passwords hashed with BCrypt, never stored in plain text)
- ✅ **A full login activity log** — every login attempt (successful or failed) is
  recorded with student name/email, timestamp, IP address, and browser/device.
- ✅ Admin dashboard APIs to see **every student's details and their login history**
  (last login time, IP, total logins) — exactly what you asked for.
- ✅ Admin login (separate from students)
- ✅ Teachers, Live Classes, Recordings, Inquiries — same features as before, now backed by a real SQL database instead of Firestore.

---

## 1. Project layout

```
svs-backend-java/              ← the new Java backend (Spring Boot, Maven)
  pom.xml
  src/main/java/com/svsacademy/
    SvsAcademyApplication.java
    config/       (security, JWT, CORS, admin auto-seeding)
    model/        (Student, Admin, LoginHistory, Teacher, LiveClass, Recording, Inquiry)
    repository/   (Spring Data JPA repositories)
    dto/          (request/response objects)
    service/      (business logic incl. login-history recording)
    controller/   (REST endpoints)
  src/main/resources/application.properties

svs-academy-frontend/          ← your original website, updated to call the Java API
  ...same pages as before (login.html, signup.html, admin.html, etc.)
  js/api-config.js             ← replaces the old js/firebase-config.js
```

## 2. Requirements

- **Java 17+** (`java -version` to check)
- **Maven** (`mvn -version` to check) — or use your IDE's built-in Maven support
- No separate database server needed to try it out — it uses a local H2 file database
  by default (`./data/svsacademy.mv.db`), so it just works out of the box.

## 3. Run the backend

```bash
cd svs-backend-java
mvn spring-boot:run
```

The first time it starts, it prints a seeded admin login to the console:

```
email:    admin@svsacademy.com
password: Admin@123
```

Use that to log in on `admin.html`. **Change it** by editing
`app.admin.seed-email` / `app.admin.seed-password` in
`src/main/resources/application.properties` before the first run (or just
change the admin's password directly in the database afterwards).

The API is now running at `http://localhost:8080`.

## 4. Run the front-end

Open `svs-academy-frontend/js/api-config.js` and confirm `API_BASE_URL`
points at your backend (default `http://localhost:8080/api` is correct for
local testing). Then open `index.html` with VS Code's Live Server extension,
same as before.

Try it out:
1. Go to `signup.html` and create a student account.
2. Go to `login.html` and log in with it.
3. Go to `admin.html`, log in with the seeded admin account, and open the
   **Students & Login Activity** and **🔑 Login Activity** sections — you'll
   see the student's profile, their last login time, IP address, and a full
   log of every login attempt across the whole site.

## 5. Switching to a real database (MySQL) for production

By default this uses H2 (a file-based database) so you can try it with zero
setup. Before deploying for real:

1. Install MySQL (or use a managed MySQL/Postgres from your host).
2. In `application.properties`, comment out the H2 block and uncomment the
   MySQL block, filling in your database username/password.
3. Restart the app — Hibernate will create the tables automatically
   (`spring.jpa.hibernate.ddl-auto=update`).

## 6. Deploying

- The backend can be deployed to any Java hosting (Render, Railway, an EC2/VM,
  a VPS with `java -jar`, etc.). Build a runnable jar with:
  ```bash
  mvn clean package
  java -jar target/svs-backend.jar
  ```
- Update `app.cors.allowed-origins` in `application.properties` to include
  your deployed front-end domain, and update `API_BASE_URL` in
  `js/api-config.js` to your deployed backend's URL.
- **Change `app.jwt.secret`** to a long random string before deploying anywhere public.
- Keep the front-end static files hosted the same way as before (Netlify Drop, GitHub Pages, etc.) — only the API calls changed.

## 7. API reference (quick summary)

| Method | Endpoint                              | Who         | What |
|--------|----------------------------------------|-------------|------|
| POST   | `/api/auth/signup`                     | public      | Student creates an account |
| POST   | `/api/auth/login`                      | public      | Student login — **also logs the attempt** |
| POST   | `/api/auth/admin-login`                | public      | Admin login |
| POST   | `/api/public/inquiries`                | public      | Contact form submission |
| GET    | `/api/student/live-classes`            | student     | Dashboard: live classes |
| GET    | `/api/student/recordings`              | student     | Dashboard: recordings |
| GET    | `/api/admin/students`                  | admin       | **All students + last login + total logins** |
| GET    | `/api/admin/students/{id}/logins`      | admin       | Full login history for one student |
| GET    | `/api/admin/logins`                    | admin       | **Every login attempt, site-wide, newest first** |
| DELETE | `/api/admin/students/{id}`             | admin       | Remove a student |
| GET/POST/DELETE | `/api/admin/teachers`, `/live-classes`, `/recordings` | admin | Manage content |
| GET/PUT/DELETE  | `/api/admin/inquiries`                                | admin | View/manage contact form leads |
| GET    | `/api/admin/stats`                     | admin       | Dashboard summary numbers |

All admin/student endpoints require the `Authorization: Bearer <token>` header
that you get back from the login endpoints (the front-end already handles this for you via `js/api-config.js`).

## 8. Notes / things you may want next

- Inquiries currently store name/phone/course (matches the original admin
  table columns). If you'd like the contact form's `email` and `message`
  fields saved too, that's a quick addition — just ask.
- Passwords are hashed with BCrypt; nothing is ever stored or logged in plain text.
- If you outgrow a single server, this same code runs fine behind a load
  balancer since auth is stateless JWT (no server-side session storage).
