# Access Request App

This repository contains a simple full-stack exercise with:

- Backend: Spring Boot + Java + JPA/Hibernate + H2 in-memory database
- Frontend: a lightweight HTML/JavaScript UI that calls the backend API

## Backend

From the backend folder:

```bash
mvn spring-boot:run
```

The API will be available at:
- POST http://localhost:8080/api/request
- GET http://localhost:8080/api/requests

## Frontend

From the frontend folder:

```bash
python -m http.server 4200
```

Then open http://localhost:4200.

## Notes

- The backend stores requests in an H2 in-memory database.
- Validation rejects empty account, entitlement, or justification values.
- The UI shows a friendly error message if submission fails.
