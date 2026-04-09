# 👥 HR Management System API

A production-ready REST API for Human Resource Management built with **Spring Boot 3** and **MySQL**. Features complete employee management, department structure, leave requests, and attendance tracking.

---

## 🚀 Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.x |
| Spring Data JPA | 3.2.0 |
| MySQL | 8.0 |
| JWT (jjwt) | 0.11.5 |
| Swagger / OpenAPI | 3.0 |
| Docker | Latest |
| Maven | 3.9.x |

---

## ✨ Features

- ✅ **JWT Authentication** – Register, Login, Token-based auth
- ✅ **Role-based Access Control** – ADMIN, HR_MANAGER, HR_STAFF, EMPLOYEE
- ✅ **Department Management** – CRUD with soft delete
- ✅ **Employee Management** – CRUD, search, filter by department, status management
- ✅ **Leave Request System** – Submit, approve, reject, cancel with overlap validation
- ✅ **Attendance Tracking** – Check-in, check-out, work hours calculation, monthly report
- ✅ **Global Exception Handling** – Consistent error responses
- ✅ **Input Validation** – Request validation with meaningful error messages
- ✅ **Swagger UI** – Interactive API documentation
- ✅ **Docker Support** – Ready to run with Docker Compose

---

## 📋 API Endpoints

### Authentication
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/auth/register` | Register new user |
| POST | `/api/v1/auth/login` | Login & get JWT token |

### Departments
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/departments` | Get all departments |
| GET | `/api/v1/departments/{id}` | Get department by ID |
| POST | `/api/v1/departments` | Create department |
| PUT | `/api/v1/departments/{id}` | Update department |
| DELETE | `/api/v1/departments/{id}` | Delete department (soft) |

### Employees
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/employees` | Get all employees (paginated) |
| GET | `/api/v1/employees/{id}` | Get employee by ID |
| GET | `/api/v1/employees/department/{id}` | Filter by department |
| GET | `/api/v1/employees/search?keyword=` | Search employees |
| POST | `/api/v1/employees` | Create employee |
| PUT | `/api/v1/employees/{id}` | Update employee |
| PATCH | `/api/v1/employees/{id}/status` | Update employment status |
| DELETE | `/api/v1/employees/{id}` | Terminate employee |

### Leave Requests
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/leaves/employee/{id}` | Submit leave request |
| GET | `/api/v1/leaves/{id}` | Get leave by ID |
| GET | `/api/v1/leaves/employee/{id}` | Get employee leaves |
| GET | `/api/v1/leaves` | Get all leaves (HR/Admin) |
| PATCH | `/api/v1/leaves/{id}/approve` | Approve leave |
| PATCH | `/api/v1/leaves/{id}/reject` | Reject leave |
| PATCH | `/api/v1/leaves/{id}/cancel` | Cancel leave |

### Attendance
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/attendances` | Record check-in |
| PATCH | `/api/v1/attendances/checkout` | Record check-out |
| GET | `/api/v1/attendances/{id}` | Get attendance by ID |
| GET | `/api/v1/attendances/employee/{id}` | Get attendance history |
| GET | `/api/v1/attendances/report` | Attendance report by date range |
| GET | `/api/v1/attendances/summary` | Count present days |

---

## ⚙️ Getting Started

### Run with Docker (Recommended)

```bash
# Clone the repository
git clone https://github.com/igaukiarwan/hr-system.git
cd hr-system

# Start MySQL + App
docker-compose up -d
```

### Run Locally

```bash
# 1. Make sure MySQL is running on localhost:3306

# 2. Clone the repository
git clone https://github.com/igaukiarwan/hr-system.git
cd hr-system

# 3. Configure database in src/main/resources/application.yml

# 4. Run the application
mvn spring-boot:run
```

The app starts on **http://localhost:8080**

---

## 📖 API Documentation

```
http://localhost:8080/swagger-ui.html
```

---

## 🔐 Default Accounts

| Role | Email | Password |
|---|---|---|
| Admin | admin@hrsystem.com | admin123 |
| HR Manager | hr@hrsystem.com | hr123456 |

> ⚠️ Change passwords in production!

---

## 📦 Example Requests

### Login
```json
POST /api/v1/auth/login
{
  "email": "admin@hrsystem.com",
  "password": "admin123"
}
```

### Create Employee
```json
POST /api/v1/employees
Authorization: Bearer {token}

{
  "employeeCode": "EMP-002",
  "firstName": "Siti",
  "lastName": "Rahayu",
  "email": "siti@company.com",
  "phone": "081234567891",
  "hireDate": "2024-01-15",
  "jobTitle": "Backend Developer",
  "salary": 12000000,
  "gender": "FEMALE",
  "departmentId": 1
}
```

### Submit Leave Request
```json
POST /api/v1/leaves/employee/1
Authorization: Bearer {token}

{
  "leaveType": "ANNUAL",
  "startDate": "2024-02-01",
  "endDate": "2024-02-05",
  "reason": "Family vacation"
}
```

### Record Attendance
```json
POST /api/v1/attendances
Authorization: Bearer {token}

{
  "employeeId": 1,
  "attendanceDate": "2024-01-15",
  "checkIn": "08:00:00",
  "status": "PRESENT"
}
```

---

## 🏗️ Project Structure

```
src/main/java/com/igau/hrsystem/
├── config/          # Security, OpenAPI, DataSeeder
├── controller/      # REST Controllers (Auth, Department, Employee, Leave, Attendance)
├── dto/
│   ├── request/     # Request DTOs
│   └── response/    # Response DTOs
├── exception/       # Custom exceptions & global handler
├── model/           # JPA Entities (User, Department, Employee, LeaveRequest, Attendance)
├── repository/      # JPA Repositories with custom queries
├── security/jwt/    # JWT utility & filter
└── service/
    └── impl/        # Service implementations
```

---

## 🌍 Environment Variables

| Variable | Default | Description |
|---|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/hr_system` | MySQL connection URL |
| `DB_USERNAME` | `root` | MySQL username |
| `DB_PASSWORD` | `password` | MySQL password |
| `JWT_SECRET` | (built-in) | JWT signing secret |

---

## 👨‍💻 Author

**Iga U.**
Backend Developer – Java & Spring Boot
[GitHub](https://github.com/igaukiarwan)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
