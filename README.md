# 🛒 Shopping Cart API

## 📌 Description

A robust and scalable RESTful API built with **Spring Boot** for managing a complete eCommerce shopping cart system.

This application provides a secure and production-ready backend where users can register, authenticate using **JWT-based authentication**, and interact with the system based on their assigned roles. The project is fully **Dockerized**, so it can be started with a single command.

The system is designed around two primary roles:

- **ADMIN** – Full control over the system, including managing products, categories, images, and orders.
- **USER** – Can browse products, manage their shopping cart, and place orders.

The platform implements real-world business logic such as:

- Full shopping cart lifecycle (add, update, remove items)
- Order creation and status workflow (place, ship, deliver, cancel)
- Product and category management
- Image upload and retrieval for products
- Secure role-based access control using **Spring Security**
- Stateless authentication using **JWT tokens**
- Global exception handling for consistent and clean error responses
- Input validation using **Spring Validation**
- API documentation using **Swagger (OpenAPI)**
- Containerization using **Docker & Docker Compose**

The project follows a **clean layered architecture** (Controller → Service → Repository) with DTO mapping using **MapStruct**, making it highly maintainable, testable, and aligned with real-world backend development standards.

---

## 📋 Table of Contents

- [📌 Description](#-description)
- [🛠 Tech Stack](#-tech-stack)
- [🚀 Features](#-features)
- [📡 API Endpoints](#-api-endpoints)
  - [🔐 Authentication](#-authentication)
  - [👤 Users](#-users)
  - [🛍 Products](#-products)
  - [📂 Categories](#-categories)
  - [🖼 Images](#-images)
  - [🛒 Cart](#-cart)
  - [📦 Orders](#-orders)
- [📸 Screenshots](#-screenshots)
- [🎥 Demo Video](#-demo-video)
- [⚙️ Installation Guide](#️-installation-guide)
  - [Prerequisites](#1️⃣-prerequisites)
  - [Clone the Repository](#2️⃣-clone-the-repository)
  - [Environment Variables](#3️⃣-environment-variables)
  - [Run Without Docker](#4️⃣-run-without-docker-maven)
  - [Run With Docker](#5️⃣-run-with-docker)
  - [API Documentation (Swagger)](#6️⃣-api-documentation-swagger)
  - [Notes](#-notes)
- [🗄 Database Schema](#-database-schema)
- [🗺 Database ERD](#-database-schema-erd)

---

## 🛠 Tech Stack

- **Java 21**
- **Spring Boot 3.5**
- **Spring Web** – Building RESTful APIs
- **Spring Data JPA** – Database interaction and ORM
- **Spring Security** – Authentication & authorization
- **JWT (jjwt 0.13)** – Stateless authentication
- **PostgreSQL** – Relational database
- **MapStruct** – DTO ↔ Entity mapping
- **Lombok** – Boilerplate code reduction
- **Spring Validation** – Request validation
- **OpenAPI / Swagger UI (springdoc)** – API documentation
- **Maven** – Dependency management & build tool
- **Docker & Docker Compose** – Containerization and local orchestration

---

## 🚀 Features

- 🔐 **JWT Authentication & Authorization**
  - Secure login system using JWT tokens
  - Stateless session management
  - Token validation via custom filter

- 👥 **Role-Based Access Control (RBAC)**
  - **ADMIN** → Full system control
  - **USER** → Shopping, cart, and order operations
  - Method-level security using `@PreAuthorize`

- 🛍 **Product Management**
  - Create, update, delete products (Admin)
  - Search products by:
    - Name
    - Category
    - Brand
  - Count products by filters

- 📂 **Category Management**
  - Full CRUD operations
  - Unique category validation
  - Admin-restricted endpoints

- 🖼 **Image Management**
  - Upload single & multiple images
  - Download images
  - Update & delete images
  - Associate images with products

- 🛒 **Shopping Cart System**
  - Add items to cart
  - Update item quantity
  - Remove items partially or completely
  - Retrieve cart details
  - Calculate total price dynamically

- 📦 **Order Management**
  - Place order from cart
  - Order lifecycle:
    - Create → Ship → Deliver → Cancel
  - Admin-controlled shipping & delivery
  - Users can view their own orders

- 🔎 **User Management**
  - Register & login system
  - Update user profile
  - Admin can:
    - View all users
    - Search by email
    - Delete users

- ⚠️ **Global Exception Handling**
  - Centralized error handling using `@ControllerAdvice`
  - Consistent error response structure
  - Handles:
    - Validation errors
    - Authentication errors
    - Business logic exceptions

- ✅ **Validation Layer**
  - Request validation using annotations (`@Valid`, `@NotBlank`, etc.)
  - Custom validation error responses

- 📄 **API Documentation**
  - Interactive Swagger UI
  - JWT support inside Swagger (Authorize button)
  - Well-structured endpoints with descriptions

- 🐳 **Docker Support**
  - Dockerfile for the application image
  - Docker Compose for dev (app + PostgreSQL) and prod (app + external DB)
  - Persistent PostgreSQL volume for local development
  - Configuration fully driven by a `.env` file

- 🧱 **Clean Architecture**
  - Layered structure:
    - Controller → Service → Repository
  - DTO-based communication
  - Separation of concerns

- ⚙️ **Production-Ready Practices**
  - Stateless authentication
  - Secure password encoding
  - Scalable and maintainable code structure

---

## 📡 API Endpoints

### 🔐 Authentication

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/auth/register | Register a new user |
| POST | /api/v1/auth/login | Authenticate user and receive JWT token |

---

### 👤 Users

| Method | Endpoint | Description |
|------|------|------|
| PUT | /api/v1/users/{id} | Update user (Admin or same user) |
| GET | /api/v1/users/{id} | Get user by ID (Admin only) |
| GET | /api/v1/users/search?email={email} | Find user by email (Admin only) |
| GET | /api/v1/users | Get all users (Admin only) |
| DELETE | /api/v1/users/{id} | Delete user (Admin only) |

---

### 🛍 Products

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/products | Add new product (Admin) |
| PUT | /api/v1/products/{id} | Update product (Admin) |
| DELETE | /api/v1/products/{id} | Delete product (Admin) |
| GET | /api/v1/products/{id} | Get product by ID |
| GET | /api/v1/products | Get all products |
| GET | /api/v1/products/search-name?name={name} | Search products by name |
| GET | /api/v1/products/search-category?category={category} | Search by category |
| GET | /api/v1/products/search-brand?brand={brand} | Search by brand |
| GET | /api/v1/products/search-category-brand?category={category}&brand={brand} | Filter by category & brand |
| GET | /api/v1/products/search-brand-name?brand={brand}&name={name} | Filter by brand & name |
| GET | /api/v1/products/count-brand-name?brand={brand}&name={name} | Count filtered products |

---

### 📂 Categories

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/categories | Create category (Admin) |
| PUT | /api/v1/categories/{id} | Update category (Admin) |
| DELETE | /api/v1/categories/{id} | Delete category (Admin) |
| GET | /api/v1/categories/{id} | Get category by ID (Admin) |
| GET | /api/v1/categories/search-name?name={name} | Find category by name (Admin) |
| GET | /api/v1/categories | Get all categories (Admin) |
| GET | /api/v1/categories/count | Count categories (Admin) |

---

### 🖼 Images

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/images/upload | Upload single image (Admin) |
| POST | /api/v1/images/upload-multi | Upload multiple images (Admin) |
| GET | /api/v1/images/{imageId} | Download image |
| PUT | /api/v1/images | Update image |
| DELETE | /api/v1/images/{imageId} | Delete image (Admin) |
| GET | /api/v1/images/product/{productId} | Get images by product ID |

---

### 🛒 Cart

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/cart-items/items/add | Add item to cart (User) |
| PUT | /api/v1/cart-items/{cartId}/items/{itemId}/update | Update item quantity |
| PUT | /api/v1/cart-items/{cartId}/items/{itemId}/remove | Remove item from cart |
| GET | /api/v1/cart-items/cart/{cartId}/product/{productId} | Get specific cart item |
| GET | /api/v1/carts/{cartId}/my-cart | Get cart by ID (Admin) |
| GET | /api/v1/carts/my-cart | Get current user's cart |
| DELETE | /api/v1/carts/{cartId} | Clear cart |
| GET | /api/v1/carts/{cartId}/total-price | Get total cart price |

---

### 📦 Orders

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/v1/orders | Create order |
| GET | /api/v1/orders/{orderId} | Get order by ID |
| GET | /api/v1/orders/my | Get current user's orders |
| GET | /api/v1/orders/users/{userId} | Get user orders (Admin) |
| PATCH | /api/v1/orders/{orderId}/ship | Ship order (Admin) |
| PATCH | /api/v1/orders/{orderId}/deliver | Deliver order (Admin) |
| PATCH | /api/v1/orders/{orderId}/cancel | Cancel order |

---

## 📸 Screenshots

All project screenshots will be available in the folder below:

📂 [View Screenshots](./screenshots)

This section will include real examples demonstrating:

- 🔐 User authentication (Register / Login with JWT)
- 🛍 Product management (Create, update, delete)
- 📂 Category management
- 🛒 Shopping cart operations (add, update, remove items)
- 📦 Order workflow (create, ship, deliver, cancel)
- 🖼 Image upload and retrieval
- 📄 Swagger API documentation with secured endpoints

> ⚠️ Screenshots will be added soon.

---

## 🎥 Demo Video

A full walkthrough of the project will be available here:

▶️ **Demo coming soon...**

This demo will cover:

- User registration and login flow
- JWT authentication process
- Role-based access control (Admin vs User)
- Managing products, categories, and images
- Full shopping cart lifecycle
- Placing and managing orders
- Testing secured endpoints via Swagger UI

> ⚠️ Demo video will be uploaded soon.

---

## ⚙️ Installation Guide

You can run the project in two ways:

- 🐳 **With Docker** (recommended – no need to install Java or PostgreSQL)
- ☕ **Without Docker** (Maven + a local PostgreSQL)

---

### 1️⃣ Prerequisites

**Option A – Docker (recommended):**

- Docker
- Docker Compose (included in Docker Desktop)
- Java 21 + Maven (only to build the `.jar` file, see [Run With Docker](#5️⃣-run-with-docker))
- Git

**Option B – Without Docker:**

- Java 21
- Maven
- PostgreSQL
- Git

---

### 2️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/shopping-cart-API.git
cd shopping-cart-API
```

---

### 3️⃣ Environment Variables

The project uses **Spring Profiles**:

| Profile | Purpose | Hibernate mode | Default port |
|------|------|------|------|
| `dev` | Local development (local PostgreSQL) | `update` | `8080` (or `PORT`) |
| `staging` | Staging environment (remote DB) | `validate` | `8085` |
| `prod` | Production (remote DB) | `validate` | `8080` (or `PORT`) |

All configuration is provided through environment variables. Create a `.env` file in the root of the project (you can copy the template below):

```env
# PORT=8090

# ---------- Local database (dev profile) ----------
DATABASE_LOCAL_URL=
DATABASE_LOCAL_USERNAME=
LOCAL_PASSWORD=
POSTGRES_DB=

# ---------- Remote database (staging & prod profiles) ----------
DATABASE_SERVER_URL=
DATABASE_SERVER_USER=
DATABASE_SERVER_PASSWORD=

# ---------- Default admin account ----------
ADMIN_EMAIL=
ADMIN_PASSWORD=

# ---------- JWT ----------
JWT_SECRET_KEY=
```

#### 🔹 Variables Reference

| Variable | Used in | Description |
|------|------|------|
| `PORT` | all | Optional – overrides the server port (dev/prod) |
| `DATABASE_LOCAL_URL` | dev | JDBC URL of the local database |
| `DATABASE_LOCAL_USERNAME` | dev | Local database username |
| `LOCAL_PASSWORD` | dev | Local database password |
| `POSTGRES_DB` | dev (Docker) | Database name created by the PostgreSQL container |
| `DATABASE_SERVER_URL` | staging, prod | JDBC URL of the remote database |
| `DATABASE_SERVER_USER` | staging, prod | Remote database username |
| `DATABASE_SERVER_PASSWORD` | staging, prod | Remote database password |
| `ADMIN_EMAIL` | all | Email of the default admin account |
| `ADMIN_PASSWORD` | all | Password of the default admin account |
| `JWT_SECRET_KEY` | all | Base64-encoded secret used to sign JWT tokens |

#### 🔹 Example `.env` for **dev** with Docker

```env
DATABASE_LOCAL_URL=jdbc:postgresql://postgres:5432/shopping-cart
DATABASE_LOCAL_USERNAME=postgres
LOCAL_PASSWORD=your_postgres_password
POSTGRES_DB=shopping-cart

ADMIN_EMAIL=admin@example.com
ADMIN_PASSWORD=change_me

JWT_SECRET_KEY=your_base64_secret
```

> ℹ️ When running with Docker Compose, the host in `DATABASE_LOCAL_URL` must be the **service name** (`postgres`) and the **internal port** (`5432`), not `localhost:5161`.

#### 🔹 Example `.env` for **dev** without Docker

```env
DATABASE_LOCAL_URL=jdbc:postgresql://localhost:5161/shopping-cart
DATABASE_LOCAL_USERNAME=postgres
LOCAL_PASSWORD=your_postgres_password

ADMIN_EMAIL=admin@example.com
ADMIN_PASSWORD=change_me

JWT_SECRET_KEY=your_base64_secret
```

#### 🔹 Generate a JWT secret key

```bash
openssl rand -base64 32
```

> 🔒 **Never commit your `.env` file.** Make sure it is listed in `.gitignore`.

---

### 4️⃣ Run Without Docker (Maven)

**1. Make sure PostgreSQL is running** and the database exists (port `5161` in the default dev URL).

**2. Export the environment variables** (or set them in your IDE run configuration):

Linux / Mac:

```bash
export DATABASE_LOCAL_URL=jdbc:postgresql://localhost:5161/shopping-cart
export DATABASE_LOCAL_USERNAME=postgres
export LOCAL_PASSWORD=your_postgres_password
export ADMIN_EMAIL=admin@example.com
export ADMIN_PASSWORD=change_me
export JWT_SECRET_KEY=your_base64_secret
```

Windows PowerShell:

```powershell
setx DATABASE_LOCAL_URL "jdbc:postgresql://localhost:5161/shopping-cart"
setx DATABASE_LOCAL_USERNAME "postgres"
setx LOCAL_PASSWORD "your_postgres_password"
setx ADMIN_EMAIL "admin@example.com"
setx ADMIN_PASSWORD "change_me"
setx JWT_SECRET_KEY "your_base64_secret"
```

Restart your terminal after setting the variables.

**3. Build the project:**

```bash
mvn clean install
```

**4. Run the application:**

▶️ **dev profile**

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Runs on: `http://localhost:8080`

▶️ **staging profile**

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=staging
```

Runs on: `http://localhost:8085`

▶️ **prod profile**

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

Runs on: `http://localhost:8080` (or the value of `PORT`)

---

### 5️⃣ Run With Docker

#### 📁 Docker-related files

| File | Description |
|------|------|
| `Dockerfile` | Builds the application image from the packaged `.jar` |
| `docker-compose.yml` | **dev** setup: Spring Boot app + PostgreSQL 16 container |
| `docker-compose.prod.yml` | **prod** setup: Spring Boot app only (connects to a remote database) |
| `.dockerignore` | Excludes unnecessary files from the Docker build context |
| `.env` | All environment variables used by the containers |

#### 🐳 Dockerfile

```dockerfile
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY target/shopping-cart-backend.jar /app
ENTRYPOINT ["java", "-jar", "shopping-cart-backend.jar"]
```

The image copies the already-built jar, so you need to **build the jar first**.

#### Step 1 – Build the jar

```bash
mvn clean package -DskipTests
```

This generates `target/shopping-cart-backend.jar`.

#### Step 2 – Create the `.env` file

Create `.env` in the root of the project as described in [Environment Variables](#3️⃣-environment-variables).

---

#### ▶️ Run the **dev** environment (app + PostgreSQL)

```bash
docker compose up --build
```

Run in the background:

```bash
docker compose up --build -d
```

What this starts:

| Service | Container | Port mapping | Description |
|------|------|------|------|
| `app` | `shopping-cart-container` | `8080:8080` | Spring Boot API running with the `dev` profile |
| `postgres` | – | `5161:5432` | PostgreSQL 16 with a persistent volume (`postgres_data`) |

- The API is available at `http://localhost:8080`
- PostgreSQL is available from your machine at `localhost:5161` (inside Docker network it is `postgres:5432`)
- Database data is stored in the `postgres_data` volume, so it survives container restarts

---

#### ▶️ Run the **prod** environment (app only)

The prod setup does **not** start a database. It connects to the remote database defined by `DATABASE_SERVER_URL`, `DATABASE_SERVER_USER`, and `DATABASE_SERVER_PASSWORD`.

```bash
docker compose -f docker-compose.prod.yml up --build -d
```

- The API is available at `http://localhost:8080`
- Runs with `SPRING_PROFILES_ACTIVE=prod`
- Hibernate runs in `validate` mode, so the database schema must already exist

---

#### 🧰 Useful Docker commands

View logs:

```bash
docker compose logs -f app
```

List running containers:

```bash
docker compose ps
```

Stop the containers:

```bash
docker compose down
```

Stop and **delete the database volume** (all local data will be lost):

```bash
docker compose down -v
```

Rebuild after code changes:

```bash
mvn clean package -DskipTests
docker compose up --build
```

---

### 6️⃣ API Documentation (Swagger)

After the application starts, open:

```
http://localhost:{port}/swagger-ui/index.html
```

Examples:

- Dev → http://localhost:8080/swagger-ui/index.html
- Staging → http://localhost:8085/swagger-ui/index.html
- Prod → http://localhost:8080/swagger-ui/index.html

Use the **Authorize** button and paste the JWT token received from `/api/v1/auth/login` to test secured endpoints.

---

### ✅ Notes

- Hibernate mode:
  - `dev` → `update`
  - `staging` / `prod` → `validate`
- File upload limit: **5MB**
- `JWT_SECRET_KEY` is **required** – the application will not start without it.
- Make sure the database credentials in `.env` are correct.
- If the database connection fails:
  - Double-check your environment variables.
  - With Docker, make sure `DATABASE_LOCAL_URL` uses the `postgres` service name and port `5432`.
- If Docker fails with "jar not found", run `mvn clean package -DskipTests` first.
- Logging level differs per profile (debug / info).

---

# 🗄 Database Schema

## Users

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| username | VARCHAR | UNIQUE, NOT NULL |
| email | VARCHAR | UNIQUE, NOT NULL |
| password | VARCHAR | NOT NULL |
| role | VARCHAR | ENUM |
| created_at | DATETIME | Created Timestamp |
| last_updated_at | DATETIME | Last Updated Timestamp |

---

## Categories

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| name | VARCHAR | UNIQUE, NOT NULL |

---

## Products

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| name | VARCHAR | NOT NULL |
| brand | VARCHAR | |
| price | DECIMAL | NOT NULL |
| inventory | INT | |
| description | TEXT | |
| category_id | BIGINT | FK → Categories(id) |

---

## Images

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| file_name | VARCHAR | |
| file_type | VARCHAR | |
| file_path | VARCHAR | |
| download_url | VARCHAR | |
| image | BYTEA | |
| product_id | BIGINT | FK → Products(id) |

---

## Carts

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| total_amount | DECIMAL | Default 0 |
| user_id | BIGINT | FK → Users(id), UNIQUE, NOT NULL |

---

## Cart_Items

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| quantity | INT | |
| unit_price | DECIMAL | |
| total_price | DECIMAL | |
| cart_id | BIGINT | FK → Carts(id) |
| product_id | BIGINT | FK → Products(id) |

---

## Orders

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| order_date | DATETIME | Created Timestamp |
| total_amount | DECIMAL | |
| order_status | VARCHAR | ENUM |
| user_id | BIGINT | FK → Users(id) |

---

## Order_Items

| Column | Type | Constraints |
|------|------|------|
| id | BIGINT | PK, Auto Increment |
| price | DECIMAL | |
| quantity | INT | |
| order_id | BIGINT | FK → Orders(id) |
| product_id | BIGINT | FK → Products(id) |

---

# 🗺 Database Schema (ERD)

![ERD](screenshots/shopping-cart-diagrm.png)

### 🔗 Relationships

- User → Cart (One-to-One)
- User → Orders (One-to-Many)
- Cart → CartItems (One-to-Many)
- Order → OrderItems (One-to-Many)
- Product → Category (Many-to-One)
- Product → Images (One-to-Many)
