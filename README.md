# Library Seat Reservation System

## Description

The Library Seat Reservation System helps users find and reserve study seats in a library quickly and easily.
Instead of searching for an available place manually, users can view libraries, check available seats, and book a seat for a specific date and time.
The application helps libraries organize seat usage and prevents two users from booking the same seat at the same time.
Users can also view their own reservations, update booking times, or cancel a reservation when they no longer need it.
This makes the reservation process clearer, faster, and more reliable for both students and library staff.
The goal of the project is to create a simple and practical reservation system that improves the library experience.

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Bearer Authentication
- MySQL
- Hibernate
- Maven
- Talend API Tester
- IntelliJ IDEA

---

## Main Features

- User registration
- User login with JWT token
- Bearer Authentication
- View current logged-in user
- View all libraries
- View seats of a specific library
- Create seat reservations
- Update reservation date and time
- Cancel reservations
- View current user's reservations
- Prevent overlapping reservations
- Error handling for unavailable API URLs
- Error handling for invalid library, seat, and reservation data
- JPA inheritance with Seat as parent class and StudySeat / ComputerSeat as child classes

---

## Requirements

- A User can create an account.
- A User can log in and receive a JWT token.
- A User can access their own profile.
- A User can access all libraries.
- A User can access available seats in a library.
- A User can reserve a seat.
- A User can update an existing reservation.
- A User can cancel a reservation.
- A User can access their own reservations.
- A User cannot reserve an already reserved seat.
- A User cannot create overlapping reservations for the same seat.
- A User cannot access another user's reservations directly.
- A Library contains multiple seats.
- A Seat belongs to one Library.
- A Reservation belongs to one User.
- A Reservation belongs to one Seat.
- The system stores reservation date, start time, and end time.
- The system shows reservation status.
- The system shows seat availability.
- The system shows error messages for unavailable API URLs.
- The system shows error messages for invalid reservations.
- The system uses MySQL as the database.
- The system uses Bearer Authentication with Spring Security.

---

## Controllers and Routes Structure

### Authentication Controller

| Method | Route | Description | Auth Required |
|---|---|---|---|
| POST | `/auth/register` | Register a new user and return a JWT token | No |
| POST | `/auth/login` | Login with email and password and return a JWT token | No |

### User Controller

| Method | Route | Description | Auth Required |
|---|---|---|---|
| GET | `/users/me` | Get the currently logged-in user information | Yes |
| GET | `/users/me/reservations` | Get reservations of the currently logged-in user | Yes |

### Library Controller

| Method | Route | Description | Auth Required |
|---|---|---|---|
| GET | `/libraries` | Get all libraries | Yes |
| GET | `/libraries/{id}/seats` | Get all seats of a specific library | Yes |

### Reservation Controller

| Method | Route | Description | Auth Required |
|---|---|---|---|
| POST | `/reservations` | Create a new seat reservation | Yes |
| PATCH | `/reservations/{id}` | Update an existing reservation date or time | Yes |
| DELETE | `/reservations/{id}` | Cancel an existing reservation | Yes |

---

## API Examples

### Register User

`POST /auth/register`

Data IN:

```json
{
  "name": "Hadi",
  "email": "hadi@test.com",
  "password": "123456"
}
```

Data OUT:

```json
{
  "accessToken": "jwt-token",
  "tokenType": "Bearer"
}
```

Possible Error:

```json
{
  "status": 409,
  "message": "Email already exists"
}
```

---

### Login User

`POST /auth/login`

Data IN:

```json
{
  "email": "hadi@test.com",
  "password": "123456"
}
```

Data OUT:

```json
{
  "accessToken": "jwt-token",
  "tokenType": "Bearer"
}
```

---

### Get Current User

`GET /users/me`

Header:

```text
Authorization: Bearer token
```

Data OUT:

```json
{
  "id": 1,
  "name": "Hadi",
  "email": "hadi@test.com"
}
```

---

### Get All Libraries

`GET /libraries`

Header:

```text
Authorization: Bearer token
```

Data OUT:

```json
[
  {
    "id": 1,
    "name": "Central Library",
    "location": "Main Street 10",
    "openTime": "08:00:00",
    "closeTime": "20:00:00"
  },
  {
    "id": 2,
    "name": "Science Library",
    "location": "Campus Road 5",
    "openTime": "09:00:00",
    "closeTime": "18:00:00"
  }
]
```

Possible Error:

```json
{
  "status": 404,
  "message": "No libraries found"
}
```

---

### Get Seats by Library

`GET /libraries/{id}/seats`

Example:

`GET /libraries/1/seats`

Header:

```text
Authorization: Bearer token
```

Data OUT:

```json
[
  {
    "id": 1,
    "seatNumber": "A1",
    "floor": 1,
    "available": true,
    "seatType": "StudySeat"
  },
  {
    "id": 2,
    "seatNumber": "A2",
    "floor": 1,
    "available": true,
    "seatType": "StudySeat"
  },
  {
    "id": 3,
    "seatNumber": "C1",
    "floor": 2,
    "available": true,
    "seatType": "ComputerSeat"
  }
]
```

Possible Error:

```json
{
  "status": 404,
  "message": "Library not found"
}
```

---

### Create Reservation

`POST /reservations`

Header:

```text
Authorization: Bearer token
Content-Type: application/json
```

Data IN:

```json
{
  "userId": 1,
  "seatId": 2,
  "reservationDate": "2026-06-04",
  "startTime": "10:00:00",
  "endTime": "12:00:00"
}
```

Data OUT:

```json
{
  "id": 2,
  "libraryName": "Central Library",
  "seatNumber": "A2",
  "reservationDate": "2026-06-04",
  "startTime": "10:00:00",
  "endTime": "12:00:00",
  "status": "ACTIVE"
}
```

Possible Error:

```json
{
  "status": 409,
  "message": "Seat is already reserved"
}
```

Possible Error:

```json
{
  "status": 404,
  "message": "Seat not found"
}
```

---

### Get Current User Reservations

`GET /users/me/reservations`

Header:

```text
Authorization: Bearer token
```

Data OUT:

```json
[
  {
    "id": 1,
    "libraryName": "Central Library",
    "seatNumber": "A1",
    "reservationDate": "2026-06-04",
    "startTime": "10:00:00",
    "endTime": "12:00:00",
    "status": "CANCELLED"
  },
  {
    "id": 2,
    "libraryName": "Central Library",
    "seatNumber": "A2",
    "reservationDate": "2026-06-04",
    "startTime": "13:00:00",
    "endTime": "15:00:00",
    "status": "ACTIVE"
  }
]
```

---

### Update Reservation

`PATCH /reservations/{id}`

Example:

`PATCH /reservations/2`

Header:

```text
Authorization: Bearer token
Content-Type: application/json
```

Data IN:

```json
{
  "reservationDate": "2026-06-04",
  "startTime": "13:00:00",
  "endTime": "15:00:00"
}
```

Data OUT:

```json
{
  "id": 2,
  "libraryName": "Central Library",
  "seatNumber": "A2",
  "reservationDate": "2026-06-04",
  "startTime": "13:00:00",
  "endTime": "15:00:00",
  "status": "ACTIVE"
}
```

Possible Error:

```json
{
  "status": 404,
  "message": "Reservation not found"
}
```

Possible Error:

```json
{
  "status": 409,
  "message": "Seat is already reserved"
}
```

---

### Cancel Reservation

`DELETE /reservations/{id}`

Example:

`DELETE /reservations/1`

Header:

```text
Authorization: Bearer token
```

Data OUT:

```text
204 No Content
```

After cancellation, the reservation status becomes:

```json
{
  "status": "CANCELLED"
}
```

Possible Error:

```json
{
  "status": 404,
  "message": "Reservation not found"
}
```

---

### Wrong URL Error

Example:

`GET /wrong-url`

Data OUT:

```json
{
  "status": 404,
  "message": "Unavailable API URL"
}
```

---

## Database Design

The application uses a MySQL database with the following main tables:

- `users`
- `libraries`
- `seat`
- `study_seat`
- `computer_seat`
- `reservation`

The project uses JPA inheritance with `Seat` as the parent entity and `StudySeat` and `ComputerSeat` as child entities.

---

## Class Diagram

```mermaid
classDiagram

class User {
  -Long id
  -String name
  -String email
  -String password
}

class Library {
  -Long id
  -String name
  -String location
  -LocalTime openTime
  -LocalTime closeTime
}

class Seat {
  <<abstract>>
  -Long id
  -String seatNumber
  -Integer floor
  -Boolean available
}

class StudySeat {
  -Boolean hasDeskLamp
}

class ComputerSeat {
  -String computerType
}

class Reservation {
  -Long id
  -LocalDate reservationDate
  -LocalTime startTime
  -LocalTime endTime
  -ReservationStatus status
}

class ReservationStatus {
  <<enumeration>>
  ACTIVE
  CANCELLED
  FINISHED
}

User "1" --> "*" Reservation
Library "1" --> "*" Seat
Seat "1" --> "*" Reservation
Seat <|-- StudySeat
Seat <|-- ComputerSeat
Reservation --> ReservationStatus
```

---

## ERD Diagram

```mermaid
erDiagram

USERS {
  bigint id PK
  varchar name
  varchar email
  varchar password
}

LIBRARIES {
  bigint id PK
  varchar name
  varchar location
  time open_time
  time close_time
}

SEAT {
  bigint id PK
  varchar seat_number
  integer floor
  boolean available
  bigint library_id FK
}

STUDY_SEAT {
  bigint id PK
  boolean has_desk_lamp
}

COMPUTER_SEAT {
  bigint id PK
  varchar computer_type
}

RESERVATION {
  bigint id PK
  date reservation_date
  time start_time
  time end_time
  varchar status
  bigint user_id FK
  bigint seat_id FK
}

USERS ||--o{ RESERVATION : makes
LIBRARIES ||--o{ SEAT : contains
SEAT ||--o{ RESERVATION : reserved_for
SEAT ||--|| STUDY_SEAT : extends
SEAT ||--|| COMPUTER_SEAT : extends
```

---

## Reservation Lifecycle

```mermaid
stateDiagram-v2
    [*] --> ACTIVE: Reservation created
    ACTIVE --> ACTIVE: Reservation updated
    ACTIVE --> CANCELLED: Reservation cancelled
    ACTIVE --> FINISHED: Reservation finished
    CANCELLED --> [*]
    FINISHED --> [*]
```

---

## Authentication Flow

```mermaid
sequenceDiagram
    actor User
    participant API
    participant DB

    User->>API: POST /auth/register
    API->>DB: Save user with encrypted password
    DB-->>API: User saved
    API-->>User: accessToken + tokenType

    User->>API: POST /auth/login
    API->>DB: Find user by email
    DB-->>API: User found
    API->>API: Validate password
    API-->>User: accessToken + tokenType
```

---

## JWT Request Flow

```mermaid
sequenceDiagram
    actor User
    participant API
    participant JwtFilter
    participant Controller

    User->>API: Request with Authorization Bearer token
    API->>JwtFilter: Intercept request
    JwtFilter->>JwtFilter: Validate token
    JwtFilter->>JwtFilter: Extract user email
    JwtFilter->>Controller: Pass authenticated request
    Controller-->>User: Response

    JwtFilter-->>User: 401 Unauthorized if token is invalid or expired
```

---

## Reservation Flow

```mermaid
sequenceDiagram
    actor User
    participant API
    participant DB

    User->>API: POST /reservations
    API->>DB: Validate user exists
    API->>DB: Validate seat exists
    API->>DB: Check overlapping reservations
    DB-->>API: No overlap found
    API->>DB: Save reservation
    DB-->>API: Reservation saved
    API-->>User: ReservationResponse

    User->>API: PATCH /reservations/{id}
    API->>DB: Validate reservation belongs to user
    API->>DB: Check new time overlap
    API->>DB: Update reservation
    API-->>User: Updated ReservationResponse

    User->>API: DELETE /reservations/{id}
    API->>DB: Validate reservation belongs to user
    API->>DB: Change status to CANCELLED
    API-->>User: 204 No Content
```

---

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/gholipourhadi/library-seat-reservation.git
```

### 2. Open the project in IntelliJ IDEA

Open the project folder:

```text
library-seat-reservation
```

### 3. Create MySQL database

Open MySQL Workbench and run:

```sql
CREATE DATABASE library_seat_reservation;
```

### 4. Configure database connection

In `src/main/resources/application.properties`:

```properties
spring.application.name=library-seat-reservation

spring.datasource.url=jdbc:mysql://localhost:3306/library_seat_reservation
spring.datasource.username=library_user
spring.datasource.password= *******

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.jwt.secret=*******
app.jwt.expiration-ms=86400000
```

### 5. Run the application

Run the main class:

```text
LibrarySeatReservationApplication
```

The application runs on:

```text
http://localhost:8080
```

---

## Tested API Results

The following routes were tested successfully using Talend API Tester:

| Feature | Result |
|---|---|
| Register user | OK |
| Login user | OK |
| Get current user | OK |
| Get all libraries | OK |
| Get seats by library | OK |
| Create reservation | OK |
| Get current user reservations | OK |
| Update reservation | OK |
| Cancel reservation | OK |
| Wrong URL error handling | OK |
| Library not found error | OK |
| Seat not found error | OK |
| Overlapping reservation error | OK |

---

## Future Work

- Add admin role for managing libraries and seats.
- Add search and filter for libraries.
- Add reservation history by date.
- Add email confirmation after reservation.
- Add frontend application.
- Add unit and integration tests.
- Add Docker support.

---

## Resources

- Spring Boot Documentation
- Spring Data JPA Documentation
- Spring Security Documentation
- MySQL Documentation
- JWT Documentation
- Ironhack course materials

---

## Team Members

- Hadi Gholipour