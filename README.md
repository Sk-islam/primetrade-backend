# 🚀 PrimeTrade Backend

Secure and scalable **Spring Boot REST API** with JWT authentication, role-based access control, and CRUD operations for product management.

---

## 🧩 Tech Stack
- **Java 21**
- **Spring Boot 3.5**
- **Spring Security + JWT**
- **Oracle 19c Database**
- **Swagger UI Documentation**

---

## 🧠 Features
✅ User Registration & Login  
✅ JWT Authentication (Secure Login Tokens)  
✅ Role-Based Access (Admin / User)  
✅ CRUD Operations for Products  
✅ API Documentation using Swagger  
✅ Scalable Project Structure (ready for microservices)  

---

## ⚙️ How to Run

1️⃣ Configure your **Oracle Database** in `src/main/resources/application.properties`  
```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=your_username

2️⃣ Start the Spring Boot server:
mvn spring-boot:run
3️⃣ Access APIs:
Swagger UI → http://localhost:8080/swagger-ui.html
API Docs → http://localhost:8080/v3/api-docs

🧑‍💻 API Endpoints Overview
| Method | Endpoint                | Description                | Access     |
| ------ | ----------------------- | -------------------------- | ---------- |
| POST   | `/api/auth/register`    | Register new user          | Public     |
| POST   | `/api/auth/login`       | Login user & get JWT token | Public     |
| GET    | `/api/v1/products`      | Get all products           | User/Admin |
| POST   | `/api/v1/products`      | Add new product            | Admin only |
| PUT    | `/api/v1/products/{id}` | Update product             | Admin only |
| DELETE | `/api/v1/products/{id}` | Delete product             | Admin only |

🧰 Folder Structure
primetrade-backend/
 ┣ src/
 ┃ ┣ main/
 ┃ ┃ ┣ java/com/bproj/main/
 ┃ ┃ ┃ ┣ config/
 ┃ ┃ ┃ ┣ controller/
 ┃ ┃ ┃ ┣ dto/
 ┃ ┃ ┃ ┣ model/
 ┃ ┃ ┃ ┣ repository/
 ┃ ┃ ┃ ┣ security/
 ┃ ┃ ┃ ┗ service/
 ┃ ┃ ┗ resources/
 ┃ ┗ test/
 ┣ pom.xml
 ┗ README.md

🧾 Author
skislam0977@gmail.com
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
