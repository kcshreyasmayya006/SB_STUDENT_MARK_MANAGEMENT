# Student Mark Management System

A Spring Boot + Spring Data JPA + MySQL CRUD and reporting application with a Bootstrap/JavaScript frontend.

## Requirements
- Java 17 (JDK)
- Spring Tools Suite 4 (STS) or Eclipse with Spring Tools
- MySQL Server 8.x
- Maven (STS can use the bundled Maven integration)
- Internet connection for the Bootstrap CDN used by the page

## 1. Create the database
Start MySQL and execute:

```sql
CREATE DATABASE student_mark_db;
```

The application connects with MySQL username `root` and a blank password by default. If your MySQL credentials differ, edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Hibernate creates/updates the `student_marks` table automatically (`spring.jpa.hibernate.ddl-auto=update`).

## 2. Import into Spring Tools
1. Extract the ZIP file.
2. Open Spring Tools Suite.
3. Select **File -> Import -> Maven -> Existing Maven Projects**.
4. Browse to the extracted `StudentMarkManagementSystem` folder.
5. Select the project and click **Finish**.
6. Wait for Maven dependencies to download.
7. Ensure MySQL is running and the database credentials are correct.
8. Right-click `StudentMarkManagementApplication.java` -> **Run As -> Spring Boot App**.

Open **http://localhost:8080/** in your browser.

## REST API
Base URL: `http://localhost:8080/api/v1/marks`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/marks` | List all records |
| GET | `/api/v1/marks/{id}` | Get one record |
| POST | `/api/v1/marks` | Create a record |
| PUT | `/api/v1/marks/{id}` | Update a record |
| DELETE | `/api/v1/marks/{id}` | Delete a record |
| GET | `/api/v1/marks/reports/threshold?minMarks=40` | Marks greater than or equal to threshold |
| GET | `/api/v1/marks/reports/subject?subject=Mathematics` | Case-insensitive subject report |
| GET | `/api/v1/marks/reports/top?limit=5` | Top N marks, descending |

### Example POST body
```json
{
  "studentName": "Aarav",
  "subject": "Mathematics",
  "marks": 88,
  "examDate": "2026-11-30"
}
```

## Validation
- Student name and subject cannot be blank.
- Marks must be an integer from 0 through 100.
- Exam date is required.
- Report threshold must be 0–100.
- Top scorer limit must be 1–100.
- Invalid requests return HTTP 400 with a JSON `error` message.

## Implementation note
Dynamic Top-N is implemented using Spring Data `Pageable` with `findAllByOrderByMarksDesc(PageRequest.of(0, limit))`. Spring Data's `Top`/`First` derived-query keyword uses a fixed number in the method name; `Pageable` is the appropriate way to make the requested N configurable at runtime.
