# 🛠️ Member Management — Backend

> REST API quản lý thành viên được xây dựng với Spring Boot 3, Spring Security, OAuth2 và MySQL.

**Frontend repo:** [member-fe](https://github.com/VinLee04/member-fe)

---

## 📋 Tổng quan

`member-be` là lớp backend của hệ thống quản lý thành viên. Cung cấp REST API đầy đủ cho các thao tác CRUD thành viên, xác thực bằng JWT & OAuth2 và phân quyền người dùng.

---

## 🚀 Tech Stack

| Nhóm | Thư viện / Công nghệ |
|---|---|
| **Framework** | Spring Boot 3.5.7 |
| **Ngôn ngữ** | Java 17 |
| **Build tool** | Gradle |
| **Database** | MySQL (Spring Data JPA + Hibernate) |
| **Security** | Spring Security, OAuth2 Resource Server, OAuth2 Client |
| **Auth** | JWT (Bearer Token) |
| **Validation** | Spring Validation (jakarta.validation) |
| **Mapping** | MapStruct 1.6.3 |
| **Code simplification** | Lombok |
| **Serialization** | Jackson Databind 2.17 |
| **Config** | spring-dotenv (`.env` support) |

---

## ✨ Tính năng chính

- **CRUD Thành viên** — Tạo, đọc, cập nhật, xóa thành viên với validation đầy đủ
- **Xác thực JWT** — Đăng nhập trả về access token, bảo vệ tất cả endpoint
- **OAuth2** — Hỗ trợ đăng nhập qua provider bên thứ 3 (Google, ...)
- **Phân quyền** — Role-based access control với Spring Security
- **Object Mapping** — MapStruct giúp chuyển đổi Entity ↔ DTO nhanh, không boilerplate

---

## 📁 Cấu trúc thư mục

```
member-be/
├── src/
│   └── main/
│       ├── java/com/demo/
│       │   ├── config/         # Security, CORS config
│       │   ├── controller/     # REST Controllers
│       │   ├── service/        # Business logic
│       │   ├── repository/     # Spring Data JPA Repositories
│       │   ├── entity/         # JPA Entities
│       │   ├── dto/            # Data Transfer Objects
│       │   ├── mapper/         # MapStruct mappers
│       │   └── exception/      # Global exception handling
│       └── resources/
│           └── application.properties
├── gradle/
└── build.gradle
```

---

## ⚙️ Cài đặt & Chạy

### Yêu cầu

- Java 17+
- Gradle (hoặc dùng `./gradlew`)
- MySQL 8+

### Bước 1 — Clone repo

```bash
git clone https://github.com/VinLee04/member-be.git
cd member-be
```

### Bước 2 — Cấu hình môi trường

Tạo file `.env` ở root:

```env
DBMS_NAME=member_db
DBMS_PASSWORD=your_password
```

### Bước 3 — Chạy ứng dụng

```bash
./gradlew bootRun
```

API sẽ chạy tại: [http://localhost:8080](http://localhost:8080)

---

## 🔐 Xác thực & Bảo mật

- Đăng nhập trả về **JWT access token**
- Tất cả API (trừ `/auth/**`) yêu cầu header: `Authorization: Bearer <token>`
- Hỗ trợ **OAuth2 login** qua provider ngoài
- Password được mã hóa bằng **BCrypt**
- CORS được cấu hình để chấp nhận requests từ frontend (`http://localhost:5173`)

---

## 📡 API Endpoints (mẫu)

| Method | Endpoint | Mô tả | Auth |
|---|---|---|---|
| `POST` | `/api/auth/login` | Đăng nhập | ❌ |
| `POST` | `/api/auth/register` | Đăng ký | ❌ |
| `GET` | `/api/members` | Lấy danh sách thành viên | ✅ |
| `GET` | `/api/members/{id}` | Chi tiết thành viên | ✅ |
| `POST` | `/api/members` | Tạo thành viên mới | ✅ |
| `PUT` | `/api/members/{id}` | Cập nhật thành viên | ✅ |
| `DELETE` | `/api/members/{id}` | Xóa thành viên | ✅ |

---

## 🛠️ Scripts Gradle

| Lệnh | Mô tả |
|---|---|
| `./gradlew bootRun` | Chạy ứng dụng ở chế độ development |
| `./gradlew build` | Build file JAR |
| `./gradlew clean build` | Clean & rebuild |

---

## 📦 Thư viện nổi bật & lý do chọn

- **MapStruct** — Tự động sinh code mapping Entity ↔ DTO tại compile time, nhanh hơn reflection-based mappers
- **Lombok** — Giảm boilerplate (getter/setter/constructor/builder) bằng annotation
- **spring-dotenv** — Load biến môi trường từ file `.env`, tiện lợi cho cả dev lẫn production
- **Spring Validation** — Validate request body tự động, trả về lỗi rõ ràng

---

## 🤝 Liên quan

| Repo | Vai trò |
|---|---|
| [member-be](https://github.com/VinLee04/member-be) | API Backend (repo này) |
| [member-fe](https://github.com/VinLee04/member-fe) | Giao diện người dùng — React + TypeScript |
