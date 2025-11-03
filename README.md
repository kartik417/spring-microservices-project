# 🧩 Spring Boot Microservices Project

This project demonstrates a complete **Microservices Architecture** built with **Spring Boot**, **Spring Cloud**, and **Eureka**.  
It includes multiple independent services communicating through REST APIs, managed via an **API Gateway** and **Config Server**.

---

## 🚀 Project Architecture

             ┌────────────────────────┐
             │   Config Server (8888) │
             │   Loads configs from   │
             │   GitHub Repo          │
             └──────────┬─────────────┘
                        │
                        ▼
┌──────────────┐       ┌───────────────┐       ┌──────────────┐
│ User Service │◀────▶ │ Expense Svc   │◀────▶ │ PostgreSQL DB │
│ (8081)       │       │ (8082)        │       │               │
└───────┬──────┘       └──────┬────────┘       └──────────────┘
│                     │
▼                     ▼
┌────────────────────────────┐
│   API Gateway (8080)       │
│   Routes to services       │
└──────────┬────────────────┘
│
▼
┌─────────────────────┐
│   Eureka Server     │
│   (Service Registry)│
└─────────────────────┘

---

## ⚙️ Services Overview

| Service Name | Port | Description |
|---------------|------|-------------|
| **Eureka Server** | `8761` | Service discovery and registration |
| **API Gateway** | `8080` | Entry point for routing all requests |
| **Config Server** | `8888` | Centralized configuration management |
| **User Service** | `8081` | Handles user-related data (PostgreSQL) |
| **Expense Service** | `8082` | Manages expenses and links to users |

---

## 🧰 Technologies Used

- **Spring Boot**
- **Spring Cloud Netflix (Eureka, Gateway, Config)**
- **Spring Data JPA**
- **PostgreSQL**
- **REST APIs**
- **Maven**

---

## 🪄 How to Run

1. **Start Config Server**
   ```bash
   cd config-server
   mvn spring-boot:run



Start Eureka Server
cd eureka-server
mvn spring-boot:run



Start API Gateway
cd api-gateway
mvn spring-boot:run



Start User and Expense Services
cd user-service
mvn spring-boot:run

cd expense-service
mvn spring-boot:run



Open in Browser


Eureka Dashboard → http://localhost:8761


API Gateway Routes → http://localhost:8080


Config Server → http://localhost:8888





🧠 Learning Highlights


Microservices Communication via REST


Service Discovery using Eureka


Centralized Configuration with Config Server + GitHub


Routing and Load Balancing using Spring Cloud Gateway


Database Integration with Spring Data JPA + PostgreSQL



✨ Author
Kartik Sharma
📍 Jaipur, India
🔗 LinkedIn
💻 GitHub

---

