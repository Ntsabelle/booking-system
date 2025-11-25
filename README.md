# Booking System

A simple yet robust Spring Boot booking system designed to handle customer appointments with secure admin access. The project demonstrates clean separation between open endpoints (for customers) and protected endpoints (for administrators), using JWT authentication and a custom filter.

## Features
- Customer booking  
  - `POST /api/appointments` → open to all, customers can book appointments without authentication.
- Admin login  
  - `POST /api/admin/login` → issues a JWT token after password validation.
- Protected admin endpoints  
  - `GET /api/appointments` → requires `Authorization: Bearer <token>`.
  - `GET /api/appointments/{confirmationCode}` → requires token, allows lookup of specific bookings.
- JWT security  
  - Custom `JwtFilter` validates tokens for protected endpoints.
  - Tokens expire after a set period to ensure security.
- Spring Security integration  
  - Configured to permit customer flows while enforcing admin authentication.
- H2 in‑memory database  
  - Quick setup for testing and development.
- Developer‑friendly error handling  
  - Clear 401/403 responses for unauthorized requests.

## Tech Stack
- Java 11
- Spring Boot (Web, Security)
- JWT for authentication
- started with H2 Database for uick set up then later chaned to postgres sql
- Maven

## How It Works
1. Customer books an appointment → `POST /api/appointments` (no token required).
2. Admin logs in → `POST /api/admin/login` with password → receives JWT token.
3. Admin views appointments → `GET /api/appointments` with `Authorization: Bearer <token>`.

## Quick Start
Clone the repo and run locally:

```bash
git clone https://github.com/Ntsabelle/booking-system.git
cd booking-system
mvn spring-boot:run
