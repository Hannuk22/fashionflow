# FashionFlow ✦

A Spring Boot REST API for a fashion catalogue — built as a portfolio project to demonstrate full backend development: authentication, authorization, and persistent cloud storage.

**Live API:** https://fashionflow-production.up.railway.app/api/products

## Tech Stack

- Java 17 · Spring Boot 3.5
- Spring Security + JWT authentication
- Spring Data JPA + Hibernate
- PostgreSQL (hosted on Supabase)
- Maven
- Deployed on Railway

## Features

- User registration and login with JWT-based authentication
- Password hashing via BCrypt
- Role-based access — public browsing, authenticated create/update/delete
- Full CRUD for products and collections
- Search and filter products by category, brand, availability

## API Endpoints

| Method | Endpoint | Auth Required | Description |
|--------|----------|----------------|-------------|
| POST | `/api/auth/register` | No | Register a new user |
| POST | `/api/auth/login` | No | Log in, receive JWT |
| GET | `/api/products` | No | List all products |
| GET | `/api/products/{id}` | No | Get a single product |
| POST | `/api/products` | Yes | Create a product |
| PUT | `/api/products/{id}` | Yes | Update a product |
| DELETE | `/api/products/{id}` | Yes | Delete a product |
| GET | `/api/collections` | No | List all collections |
| POST | `/api/collections` | Yes | Create a collection |

## Run Locally

```bash
git clone https://github.com/Hannuk22/fashionflow.git
cd fashionflow
# Set environment variables: DATABASE_URL, DATABASE_USERNAME, DATABASE_PASSWORD, JWT_SECRET
mvn spring-boot:run
```

## Built By

**Enoch Angbashim (Hannuk)** — Software Developer & AI/ML Student
[Portfolio](https://hannuk-portfolio.vercel.app) · [GitHub](https://github.com/Hannuk22)