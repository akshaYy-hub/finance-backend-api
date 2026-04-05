# 💰 Finance Data Processing & Access Control Backend

## 🚀 Overview
This project is a backend system for managing financial records with role-based access control.  
It allows users to perform operations based on their roles and provides summary insights for financial data.

---

## 🏗️ Tech Stack
- Java 17  
- Spring Boot  
- Spring Data JPA  
- MySQL  
- Maven  

---

## 👥 User Roles
| Role   | Permissions |
|--------|------------|
| VIEWER | Can only view records and summaries |
| ADMIN  | Full access (create, update, delete users & records) |

---

## 🔐 Authentication APIs

### ➤ Register
POST /auth/register

Request:
{
  "name": "Akshay",
  "email": "akshay@test.com",
  "password": "1234"
}

### ➤ Login
POST /auth/login

Request:
{
  "email": "akshay@test.com",
  "password": "1234"
}

---

## 👤 User APIs

GET /auth/users  
GET /auth/users/{id}  
DELETE /auth/users/{id}  

---

## 💳 Financial Record APIs

### ➤ Create Record
POST /records

{
  "amount": 5000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-05",
  "userId": 1
}

### ➤ Get Records
GET /records/{userId}

### ➤ Update Record
PUT /records/{id}

{
  "amount": 7000,
  "type": "INCOME",
  "category": "Updated",
  "date": "2026-04-05"
}

### ➤ Delete Record
DELETE /records/{id}

### ➤ Filter Records
GET /records/filter?userId=1&type=INCOME

---

## 📊 Summary API

GET /records/summary/{userId}

Response:
{
  "totalIncome": 5000,
  "totalExpense": 2000,
  "balance": 3000
}

---

## ⚙️ Business Logic Implemented
- Role-based access control (Viewer restricted)
- Income vs Expense classification
- Summary calculation (Income, Expense, Balance)
- Filtering records by type
- Validation for user existence

---

## ❗ Error Handling
- User not found → 400 Bad Request  
- Invalid password → 400 Bad Request  
- Unauthorized access → Access denied  

---

## 📁 Project Structure
controller → API layer  
service → business logic  
repository → database layer  
model → entities  
dto → request/response  
exception → global handling  

---

## ▶️ How to Run

1. Clone:
git clone https://github.com/your-username/finance-backend-api.git

2. Configure MySQL in application.properties

3. Run:
mvn spring-boot:run

---

## 💡 Assumptions
- No JWT (basic auth logic)
- Default role = VIEWER
- Backend only (no frontend)

---

## ✨ Notes
- Clean layered architecture
- RESTful APIs
- Easy to extend (JWT, pagination)

---

## 📌 Author
Akshay P Vinod
