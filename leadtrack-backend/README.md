# LeadTrack – Mini CRM

A simple **Lead Management System** built with:

| Layer | Technology |
|-------|-----------|
| Frontend | HTML + CSS + JavaScript (single file) |
| Backend | Java 17 + Spring Boot 3 |
| Database | H2 in-memory (swap to MySQL/PostgreSQL easily) |
| ORM | Spring Data JPA / Hibernate |

---

## 📁 Project Structure

```
leadtrack-backend/
├── pom.xml
└── src/main/
    ├── java/com/leadtrack/
    │   ├── LeadTrackApplication.java       ← Entry point
    │   ├── model/
    │   │   ├── Lead.java                   ← JPA Entity
    │   │   ├── LeadStatus.java             ← Enum: NEW, CONTACTED, CONVERTED
    │   │   └── LeadDTO.java                ← Request/Response DTO
    │   ├── repository/
    │   │   └── LeadRepository.java         ← JPA Repository (CRUD + queries)
    │   ├── service/
    │   │   └── LeadService.java            ← Business logic
    │   └── controller/
    │       ├── LeadController.java         ← REST API endpoints
    │       └── GlobalExceptionHandler.java ← Clean error responses
    └── resources/
        └── application.properties          ← Config (port, DB, JPA)
```

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps
```bash
cd leadtrack-backend
mvn spring-boot:run
```

Server starts at: **http://localhost:8080**

### Open the Frontend
Just open `index.html` in your browser (double-click or drag into Chrome).

> The frontend works standalone using `localStorage`.
> To connect it to the Spring Boot backend, replace `localStorage` with `fetch()` calls (see API section below).

---

## 🔌 REST API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/leads` | Create a new lead |
| `GET` | `/api/leads` | Get all leads |
| `GET` | `/api/leads/{id}` | Get one lead |
| `PUT` | `/api/leads/{id}` | Update a lead (full) |
| `PATCH` | `/api/leads/{id}/status` | Update status only |
| `PATCH` | `/api/leads/{id}/notes` | Add/update notes |
| `DELETE` | `/api/leads/{id}` | Delete a lead |
| `GET` | `/api/leads/stats` | Dashboard stats |

---

### Example Requests

**Create a Lead**
```http
POST /api/leads
Content-Type: application/json

{
  "name":   "Ravi Kumar",
  "email":  "ravi@gmail.com",
  "source": "Website",
  "status": "NEW",
  "notes":  "Interested in the premium plan"
}
```

**Update Status Only**
```http
PATCH /api/leads/1/status
Content-Type: application/json

{ "status": "CONTACTED" }
```

**Add Notes**
```http
PATCH /api/leads/1/notes
Content-Type: application/json

{ "notes": "Had a call today. Follow up on Friday." }
```

**Get Stats**
```http
GET /api/leads/stats

Response:
{
  "total": 5,
  "new": 2,
  "contacted": 2,
  "converted": 1
}
```

---

## 🗄️ H2 Database Console

While the app is running, open:  
**http://localhost:8080/h2-console**

| Field | Value |
|-------|-------|
| JDBC URL | `jdbc:h2:mem:leadtrackdb` |
| Username | `sa` |
| Password | *(leave blank)* |

---

## 🔄 Switch to MySQL (Production)

1. Replace H2 dependency in `pom.xml`:
```xml
<dependency>
  <groupId>com.mysql</groupId>
  <artifactId>mysql-connector-j</artifactId>
</dependency>
```

2. Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/leadtrack
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

---

## 📚 Concepts Used

| Concept | Where |
|---------|-------|
| `@Entity` / `@Table` | `Lead.java` – maps class to DB table |
| `@Id` / `@GeneratedValue` | Auto-increment primary key |
| `@Enumerated` | Stores enum as string in DB |
| `@PrePersist` / `@PreUpdate` | Auto-set timestamps |
| `JpaRepository` | Free CRUD methods + custom queries |
| `@Service` | Business logic layer |
| `@RestController` | REST API layer |
| `@CrossOrigin` | Allow browser to call the API |
| `@Valid` | Input validation |
| `@RestControllerAdvice` | Global error handling |
| DTO pattern | Separates API from entity |
