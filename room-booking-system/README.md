# 🏨 Room Booking Management System

A beginner-friendly **Hotel Room Booking REST API** built with **Java 17 + Spring Boot + Hibernate/JPA + MySQL**.

Perfect for freshers learning backend development!

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.2 | Backend framework |
| Spring Data JPA | Database abstraction layer |
| Hibernate | ORM (Object Relational Mapping) |
| MySQL | Relational database |
| Maven | Build tool & dependency manager |
| Lombok | Reduce boilerplate code |

---

## 📁 Project Structure

```
src/main/java/com/roombooking/
├── RoomBookingApplication.java     ← App entry point
├── controller/
│   ├── UserController.java         ← User API endpoints
│   ├── RoomController.java         ← Room API endpoints
│   └── BookingController.java      ← Booking API endpoints
├── service/
│   ├── UserService.java            ← User business logic
│   ├── RoomService.java            ← Room business logic
│   └── BookingService.java         ← Booking business logic
├── repository/
│   ├── UserRepository.java         ← User DB operations
│   ├── RoomRepository.java         ← Room DB operations
│   └── BookingRepository.java      ← Booking DB operations
├── entity/
│   ├── User.java                   ← Users table mapping
│   ├── Room.java                   ← Rooms table mapping
│   └── Booking.java                ← Bookings table mapping
├── dto/
│   ├── UserRegisterRequest.java
│   ├── UserLoginRequest.java
│   ├── UserResponse.java
│   ├── RoomResponse.java
│   ├── BookingRequest.java
│   ├── BookingResponse.java
│   └── ApiResponse.java            ← Generic response wrapper
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── BadRequestException.java
│   └── GlobalExceptionHandler.java
└── config/
    └── DataInitializer.java        ← Seeds sample hotel data
```

---

## ⚙️ MySQL Setup

### Step 1: Install MySQL
Download from: https://dev.mysql.com/downloads/mysql/

### Step 2: Create Database
```sql
CREATE DATABASE room_booking_db;
```
> **Note:** The app auto-creates the database if `createDatabaseIfNotExist=true` is in the URL.

### Step 3: Update Credentials
Open `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

---

## 🚀 How to Run

### Prerequisites
- Java 17 installed
- MySQL running on port 3306
- Maven installed (or use `./mvnw`)

### Steps
```bash
# 1. Clone / download the project
cd room-booking-system

# 2. Update DB credentials in application.properties

# 3. Run the application
mvn spring-boot:run

# OR if Maven is not installed:
./mvnw spring-boot:run
```

### Success Output
```
Room Booking System Started Successfully!
API Base URL: http://localhost:8080/api
>>> 11 sample rooms inserted!
```

---

## 📡 API Endpoints

### Base URL: `http://localhost:8080`

---

### 👤 User APIs

#### Register User
```
POST /api/users/register
Content-Type: application/json

{
  "fullName": "Ravi Kumar",
  "email": "ravi@example.com",
  "password": "password123",
  "phoneNumber": "9876543210"
}
```

#### Login User
```
POST /api/users/login
Content-Type: application/json

{
  "email": "ravi@example.com",
  "password": "password123"
}
```

---

### 🏠 Room APIs

#### Get All Rooms
```
GET /api/rooms
```

#### Get Available Rooms
```
GET /api/rooms/available
```

#### Get Room by ID
```
GET /api/rooms/1
```

---

### 📋 Booking APIs

#### Create Booking
```
POST /api/bookings
Content-Type: application/json

{
  "userId": 1,
  "roomId": 2,
  "checkInDate": "2025-08-10",
  "checkOutDate": "2025-08-13"
}
```

#### Get User's Bookings
```
GET /api/bookings/user/1
```

#### Cancel Booking
```
DELETE /api/bookings/1
```

---

## 🗃️ Database Schema

### users table
| Column | Type | Notes |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| full_name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(150) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |
| phone_number | VARCHAR(15) | Optional |

### rooms table
| Column | Type | Notes |
|---|---|---|
| id | BIGINT | Primary Key |
| hotel_name | VARCHAR(100) | Green Ridge, Radison, etc. |
| room_type | VARCHAR(50) | Standard / Deluxe / Premium |
| room_number | VARCHAR(20) | e.g. GR-101 |
| price_per_night | DECIMAL(10,2) | Per night cost |
| is_available | BOOLEAN | true = bookable |
| description | VARCHAR(500) | Room details |

### bookings table
| Column | Type | Notes |
|---|---|---|
| id | BIGINT | Primary Key |
| user_id | BIGINT | Foreign Key → users.id |
| room_id | BIGINT | Foreign Key → rooms.id |
| booking_date | DATETIME | When booking was made |
| check_in_date | DATE | |
| check_out_date | DATE | |
| total_price | DECIMAL(10,2) | nights × price_per_night |
| booking_status | VARCHAR(20) | CONFIRMED / CANCELLED |

---

## 🧠 Key Concepts You'll Learn

### 1. Spring Boot Layers
```
Client → Controller → Service → Repository → Database
```
- **Controller**: Receives HTTP requests, returns responses
- **Service**: Contains business logic
- **Repository**: Talks to database using JPA

### 2. Hibernate Annotations
- `@Entity` = Map Java class to DB table
- `@Id` = Primary key
- `@GeneratedValue` = Auto-increment ID
- `@Column` = Map field to column
- `@OneToMany` = One-to-many relationship
- `@ManyToOne` = Many-to-one relationship
- `@JoinColumn` = Foreign key

### 3. Spring Data JPA Magic
```java
// Just write method names — Spring generates the SQL!
findByEmail(String email)           // SELECT * WHERE email = ?
findByAvailableTrue()               // SELECT * WHERE is_available = true
existsByEmail(String email)         // SELECT COUNT(*) > 0 WHERE email = ?
```

### 4. REST API Conventions
| HTTP Method | Action | Example |
|---|---|---|
| GET | Read data | GET /api/rooms |
| POST | Create new | POST /api/bookings |
| PUT | Update existing | PUT /api/rooms/1 |
| DELETE | Delete/Cancel | DELETE /api/bookings/1 |

---

## 📦 Sample API Responses

### Successful Registration
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "fullName": "Ravi Kumar",
    "email": "ravi@example.com",
    "phoneNumber": "9876543210",
    "message": "Registration successful! Welcome, Ravi Kumar"
  }
}
```

### Room Not Found Error
```json
{
  "success": false,
  "message": "Room not found with ID: 99",
  "data": null
}
```

---

## 🔧 Postman Collection

Import these requests into Postman for easy testing:

1. Set base URL: `http://localhost:8080`
2. Set `Content-Type: application/json` for POST requests
3. Test in this order:
   - Register user
   - Login user
   - View available rooms
   - Create booking (use userId from step 1, roomId from step 3)
   - View user bookings
   - Cancel booking

---

## 💡 For Freshers - Learning Tips

1. **Read entities first** — understand the data model
2. **Trace a request** — follow one API call from Controller → Service → Repository → DB
3. **Check SQL logs** — `spring.jpa.show-sql=true` shows Hibernate-generated SQL
4. **Experiment** — change ddl-auto to `update` and modify entity fields to see table changes
5. **Next steps** — add Spring Security, JWT tokens, pagination, and input validation

---

## 📝 Resume Description

> *Built a REST API-based Hotel Room Booking System using Java 17, Spring Boot, Hibernate/JPA, and MySQL. Implemented user registration/login, room availability management, booking lifecycle (create/view/cancel), and centralized exception handling. Applied layered architecture (Controller-Service-Repository) and Hibernate ORM for database operations.*

---

## 🤝 Acknowledgments

Built for learning Spring Boot + Hibernate by following clean architecture principles.
