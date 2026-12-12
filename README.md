# Rider Service

Microservice managing driver (rider) onboarding, vehicle registration, availability, and ride acceptance workflows for the ride-hailing platform.

## Tech Stack
- **Language:** Java
- **Framework:** Spring Boot, Spring Web, Spring Data JPA
- **Build Tool:** Maven

## Key Features
- Rider and vehicle registration (`RiderRegisterDto`, `VehicleRegisterDto`)
- Incoming ride request handling and ride acceptance (`AcceptRideDto`, `BookingAcceptDto`)
- Global exception handling (`RiderNotFoundException`, `GlobalExceptionHandler`)

## Running Locally
```bash
./mvnw spring-boot:run
