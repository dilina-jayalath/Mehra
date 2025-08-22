# HR System (Spring Boot + MongoDB)

Simple HR system backend demonstrating Employee CRUD using Spring Boot 3 & MongoDB.

## Tech
- Spring Boot Web, Data MongoDB, Validation, Actuator
- MongoDB
- Lombok

## Run Locally
1. Start MongoDB (Docker):
   ```powershell
   docker run -d --name mongo -p 27017:27017 mongo:7
   ```
2. Package & run:
   ```powershell
   ./mvnw.cmd spring-boot:run
   ```

## REST Endpoints
| Method | Path | Description |
|--------|------|-------------|
| GET | /api/employees | List all |
| GET | /api/employees/{id} | Get one |
| POST | /api/employees | Create (JSON body) |
| PUT | /api/employees/{id} | Update |
| PATCH | /api/employees/{id}/deactivate | Deactivate |
| DELETE | /api/employees/{id} | Delete |

### Sample Create Payload
```json
{
  "firstName": "Alice",
  "lastName": "Smith",
  "email": "alice@example.com",
  "position": "Developer",
  "salary": 75000
}
```

## Health
Visit `/actuator/health`.

## Next Ideas
- Authentication & roles
- Pagination & filtering
- Department entity & relations
- Audit logging
- OpenAPI / Swagger UI
