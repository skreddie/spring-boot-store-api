# 🛒 Store Application – Spring Boot Backend

A production-style **E-commerce backend application** built using **Spring Boot**.  
This project demonstrates real-world backend concepts like **JWT authentication**, **cart & order management**, **Stripe payment integration**, and **webhook handling**.

---

## 🚀 Features

- 🔐 **Authentication & Authorization**
  - JWT-based authentication
  - Role-based access (USER / ADMIN)
  - Secure password storage using BCrypt

- 👤 **User Management**
  - User registration & login
  - Access current logged-in user

- 📦 **Product Management**
  - View products
  - Admin-controlled product operations

- 🛒 **Cart Management**
  - Create cart
  - Add / remove items
  - View cart with items

- 📑 **Order Management**
  - Checkout cart and create orders
  - View user orders
  - Order status tracking (PENDING, PAID, FAILED)

- 💳 **Stripe Payment Integration**
  - Stripe Checkout session
  - Secure payment flow
  - Payment metadata linking orders

- 🔔 **Stripe Webhooks**
  - Handle `payment_intent.succeeded` and `payment_intent.failed`
  - Update order status asynchronously
  - Signature verification for security

---

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Security**
- **JWT**
- **Spring Data JPA + Hibernate**
- **MySQL**
- **Stripe API**
- **Stripe CLI**
- **Maven**

---

## 📂 Project Architecture

---

## 🔐 Authentication Flow

1. User logs in with email & password
2. Server validates credentials
3. JWT Access Token returned
4. Token sent in `Authorization: Bearer <token>`
5. Protected endpoints require valid token

---

## 💳 Payment Flow (Stripe)

1. User checks out cart
2. Order created with status **PENDING**
3. Stripe Checkout session generated
4. User completes payment on Stripe
5. Stripe sends webhook event
6. Backend verifies webhook & updates order status

---

## 🔔 Stripe Webhook Setup (Local)

```bash
stripe listen --forward-to localhost:8080/webhook
