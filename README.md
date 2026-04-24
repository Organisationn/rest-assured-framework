# Rest Assured API Automation Framework

## Overview
This project is a lightweight API automation framework built using Java, Rest Assured, and TestNG.  
It follows a clean structure with separation of concerns for better maintainability and scalability.

---

## Tech Stack
- Java
- Rest Assured
- TestNG
- Maven

---

## Framework Design
- **Base Layer** → Handles configuration (Base URI, setup)
- **POJO Layer** → Used for request payload serialization
- **Utils Layer** → Test data creation and reusable methods
- **Test Layer** → Contains API test scenarios

---

## Features
- CRUD operations (Create, Update, Delete)
- POJO-based request payload handling
- JSON response validation using JsonPath
- Externalized configuration using properties file
- Clean and reusable test structure

---

## Sample Test Flow
1. Create user (POST)
2. Update user (PUT)
3. Delete user (DELETE)

---

## How to Run
```bash
mvn clean test

Author
Manorama Sahoo
