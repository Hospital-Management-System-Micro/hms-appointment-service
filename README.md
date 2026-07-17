# hms-appointment-service

Appointments and Slot Locking.

## Entity Relationship Diagram (Local Domain)

```mermaid
erDiagram
    APPOINTMENT ||--|| SLOT : occupies
```

## Setup Instructions
1. Navigate to this directory.
2. Run `mvn clean install`.
3. Start via `mvn spring-boot:run` or docker-compose.
