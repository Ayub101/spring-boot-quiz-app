# 📝 Spring Boot Quiz Application

A REST-based **Spring Boot application** that allows users to register, log in, create quizzes, and retrieve quiz questions.  
The app uses **JWT authentication** (valid for 30 minutes) to secure protected endpoints.

---

## 🚀 Features
- **User Registration & Login**
- **JWT Authentication** (30 minutes validity)
- **Fetch All Questions**
- **Fetch Questions by Category**
- **Create a Quiz**
- **Get Quiz by ID**
- **Get User Details**

---

## 🔑 Authentication Flow
1. **Register** a new user using `/user/register`.
2. **Login** using `/user/login` → receives a **JWT token**.
3. **Use the token** in the `Authorization` header for all protected API calls:  



---
