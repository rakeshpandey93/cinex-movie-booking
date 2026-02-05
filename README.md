# 🎬 CineX – Online Movie Ticket Booking Platform

CineX is a **Spring Boot–based online movie ticket booking platform** designed to support both  
**B2C (End Customers)** and **B2B (Theatre Partners)**.

This project demonstrates **enterprise-grade system design**, **transaction-safe booking**,  
and **scalable architecture**, suitable for real-world deployment and technical interviews.

---

## 📌 Problem Statement

Build an online movie ticket booking platform that:
- Enables **theatre partners** to onboard and manage shows digitally
- Enables **customers** to browse movies across cities and book tickets
- Supports **offers and discounts**
- Handles **high concurrency**, **transactions**, and **scalability**

---

## ✅ Key Features

### B2C (Customers)
- Browse theatres running a selected movie by city and date
- View show timings and available seats
- Book tickets with preferred seat selection
- Automatic discount application

### B2B (Theatre Partners)
- Theatre onboarding
- Create, update, and delete shows
- Seat inventory management

---

## 🛠 Technology Stack

| Layer | Technology |
|------|-----------|
| Language | Java 17 |
| Framework | Spring Boot |
| API Style | REST (JSON) |
| Database | PostgreSQL |
| ORM | Spring Data JPA |
| Transactions | Spring @Transactional |
| Build Tool | Maven |
| Deployment Ready | Cloud-ready |

---

## 🏗 High Level Design (HLD)

### Architecture Style
- Layered architecture
- Stateless REST APIs
- Database-driven consistency

### Design Goals
- Scalability across cities
- Transaction safety for bookings
- Loose coupling between components
- Easy extensibility

---

## 🧩 Low Level Design (LLD)

### Core Domain Entities
- Movie
- Theatre
- Screen
- Seat
- Show
- Booking
- Ticket

### Design Principles
- DTOs used to avoid entity exposure
- Separation of concerns
- Single Responsibility Principle
- ACID-compliant booking transactions

---

## 🗄 Entity Relationship (ER) Diagram

### Mermaid ER Diagram

```mermaid
erDiagram
    MOVIE ||--o{ SHOW : runs
    THEATRE ||--o{ SCREEN : owns
    SCREEN ||--o{ SEAT : contains
    SCREEN ||--o{ SHOW : hosts
    SHOW ||--o{ BOOKING : booked_in

    MOVIE {
        Long id
        String title
        String language
        String genre
    }
	
	 THEATRE {
        Long id
        String name
        String city
    }

    SCREEN {
        Long id
        int capacity
    }

    SEAT {
        String seatNo
        String status
    }
	
	 SHOW {
        Long id
        DateTime startTime
        Decimal price
    }

    BOOKING {
        Long id
        Long userId
        Decimal totalAmount
        String status
    }