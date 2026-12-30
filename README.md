# ⚡ Electricity Bill Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&pause=1000&color=00BFFF&center=true&vCenter=true&width=750&lines=Electricity+Bill+Management;Manage+Bills.+Simplify+Records.;Powered+by+Java+%26+Spring+Boot" alt="Animated project title"/>
</p>

<p align="center">
  A RESTful backend application for creating, retrieving, updating, and managing electricity bill records.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot"/>
  <img src="https://img.shields.io/badge/HTTP-CRUD-blue?style=for-the-badge"/>
</p>

---

## ⚡ Project Overview

The **Electricity Bill Management REST API** is a backend application developed using Java and Spring Boot.

The application provides RESTful endpoints to manage electricity bill records through standard CRUD operations.

It demonstrates practical backend development concepts such as REST API design, controller-service architecture, HTTP request handling, and JSON-based data exchange.

## ✨ Implemented Features

- **Create Bill:** Create a new electricity bill record.
- **Retrieve All Bills:** Fetch all available bill records.
- **Find Bill by ID:** Retrieve a specific bill using its unique ID.
- **Update Bill:** Modify an existing electricity bill record.
- **Delete Bill:** Remove a bill record using its ID.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |

*Database and additional dependencies will be documented after inspecting the project configuration.*

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A[Postman / API Client] --> B[ElectricityBillController]
    B --> C[ElectricityBillService]
    C --> D[Data Access Layer]
    D --> E[(Database)]
    E --> D
    D --> C
    C --> B
    B --> F[JSON Response]
```

## 🔗 API Documentation

**Base URL:** `http://localhost:8431/bill`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/bill` | Create a bill |
| GET | `/bill` | Retrieve all bills |
| GET | `/bill/getBillById/{id}` | Retrieve bill by ID |
| PUT | `/bill/updateBillById/{id}` | Update bill |
| DELETE | `/bill/deleteBillById/{id}` | Delete bill |

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit
- Apache Maven
- IntelliJ IDEA or another Java IDE
- Postman
- Database configured for the application

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/seshadrinaidu/electricity-bill-management.git
```

**2. Navigate to the project directory**

```bash
cd electricity-bill-management
```

**3. Build the project**

```bash
mvn clean install
```

**4. Run the application**

```bash
mvn spring-boot:run
```

**5. Access the API**

```text
http://localhost:8431/bill
```

*Ensure your database configuration is completed before starting the application.*

## 🧪 API Testing

Test the REST endpoints using Postman:

1. Create a new electricity bill.
2. Retrieve all electricity bills.
3. Search for a bill using its ID.
4. Update an existing bill.
5. Delete a bill using its ID.

## 🚀 Future Enhancements

- Electricity consumer account management.
- Units consumed and billing calculations.
- Electricity tariff management.
- Due-date and payment tracking.
- Bill payment status management.
- Request validation and centralized exception handling.
- Pagination and sorting.
- Swagger/OpenAPI documentation.

*These are proposed enhancements and are not claimed as existing functionality.*

## 👨‍💻 Developer

**Seshadri Naidu**

Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <i>Building reliable backend applications with Java and Spring Boot ⚡</i>
</p>
