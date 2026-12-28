# Hospital Appointment API

## Description
A Spring Boot REST API for managing hospital appointments between patients and doctors.

## Technologies Used
- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Validation
- Maven
- JUnit 5
- MockMvc

## Features
- Create new appointments
- View all appointments
- Search appointments by ID
- Filter appointments by patient ID
- Update appointments
- Delete appointments
- Input validation
- Global exception handling
- CORS configuration

## Concepts
- REST API
- MVC Architecture
- Dependency Injection
- Exception Handling
- Bean Validation
- HTTP Methods and Status Codes

## Testing
- Unit and integration testing
- MockMvc API testing
- Invalid input testing
- Missing appointment testing

Run tests:

```bash
./mvnw clean test
```

## How to Run

```bash
./mvnw spring-boot:run
```

API Base URL:

```text
http://localhost:8080/api/appointments
```

## Author
Sanjay Ganesh S.