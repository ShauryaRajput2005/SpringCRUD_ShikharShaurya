# Student CRUD Spring Boot + React App - COMPLETE ✅

## Backend & Frontend fully implemented!

**Features:**
- JDBC CRUD on students table (manual SQL, no ORM)
- Layered: Model -> Repository (JdbcTemplate) -> Service -> Controller
- REST APIs: POST/PUT/GET/DELETE /students*
- CORS for React dev server
- Auto table creation via schema.sql
- React UI ready with full CRUD

**To Run:**

1. **Backend:**
   ```
   cd student-app
   .\mvnw.cmd clean spring-boot:run
   ```
   - DB init runs
   - APIs: http://localhost:8080/students

2. **Frontend (new terminal):**
   ```
   cd student-ui
   npm run dev
   ```
   - UI: http://localhost:5173
   - Full CRUD works!

**Test APIs (curl):**
```
curl -X POST http://localhost:8080/students -H "Content-Type: application/json" -d "{\"name\":\"John\",\"email\":\"john@example.com\",\"course\":\"Math\"}"
curl http://localhost:8080/students
```

**Notes:**
- Postgres DB 'studentdb' required (you confirmed created)
- Java 21, Spring Boot 4.0.6

Project complete!

