# 💰 Finance Dashboard Backend (RBAC + JWT)

## 🔗 Project Links

* 📂 GitHub Repository:
  https://github.com/Vaibhavkaldate/finance-dashboard-backend.git

---

## 🚀 Project Overview

This project is a backend system for a **Finance Dashboard Application** that manages financial records with **role-based access control**.

It demonstrates:

* Secure authentication using JWT
* Role-based authorization (RBAC)
* Financial data processing
* Dashboard analytics

---

## 🎯 Key Features

### 🔐 Authentication & Security

* User registration and login
* JWT-based authentication
* Secure API access using tokens

---

### 👥 Role-Based Access Control

| Role    | Access                   |
| ------- | ------------------------ |
| ADMIN   | Full CRUD operations     |
| ANALYST | View records + dashboard |
| VIEWER  | View records only        |

Implemented using:

* Spring Security
* JWT Filter
* `@PreAuthorize`

---

### 💰 Financial Records

* Create records (Admin only)
* View records (All users)
* Update records (Admin only)
* Delete records (Admin only)
* Filter records by type

Each record includes:

* Amount
* Type (INCOME / EXPENSE)
* Category
* Date
* Description

---

### 📊 Dashboard Analytics

Provides aggregated data:

* Total Income
* Total Expense
* Net Balance

Example:

```json
{
  "totalIncome": 50000,
  "totalExpense": 2000,
  "netBalance": 48000
}
```

---

### ⚠️ Error Handling

* Global exception handling
* Proper HTTP status codes
* Clean error responses

---

## 🔑 Authentication Flow

1. Register user
2. Login → Receive JWT token
3. Use token in header:

```
Authorization: Bearer <TOKEN>
```

---

## 📡 API Endpoints

### 🔐 Auth

* POST `/api/auth/register`
* POST `/api/auth/login`

---

### 💰 Records

* POST `/api/records` (ADMIN)
* GET `/api/records` (ALL)
* PUT `/api/records/{id}` (ADMIN)
* DELETE `/api/records/{id}` (ADMIN)
* GET `/api/records/filter?type=INCOME`

---

### 📊 Dashboard

* GET `/api/dashboard` (ADMIN, ANALYST)

---

## 🧠 Design Highlights

* Layered architecture (Controller → Service → Repository)
* Clean and maintainable code structure
* User-to-record relationship mapping
* Secure and scalable backend design

---

## 🎯 Conclusion

This project demonstrates:

* Backend system design
* Secure API implementation
* Role-based access control
* Financial data processing

---

## 👨‍💻 Author

**Vaibhav Kaldate**
Java Backend Developer
