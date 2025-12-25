
# HR Management System

A Human Resources Management System developed in Java, focused on backend architecture, data persistence, and real-world HR business rules.

This project is intentionally developed in incremental phases to demonstrate backend evolution, clean architecture, and object-oriented design applied to a corporate context.

---

## Overview

The system simulates a Human Resources portal where employees can be registered and working hours can be tracked according to specific business rules based on employee roles.

The current version (Phase 2) introduces a Persistence Layer using JDBC and an embedded H2 Database, moving away from volatile memory storage to a robust, persistent architecture.

---

## Current Version

**Version 2.0 – Persistence & Database Integration**

### Implemented Features

* **Data Persistence:** Integration with H2 Database Engine (Embedded).
* **DAO Pattern:** Separation of data access logic (SQL) from business logic using Data Access Objects.
* **Relational Design:** Implementation of One-to-Many relationships (Employees -> Time Records) using Foreign Keys.
* **Dynamic Role Management:** Refactored from rigid inheritance to flexible composition (an Employee *has* Roles).
* **Time Tracking:**
    * Check-in/Check-out validation.
    * Automatic 1-hour lunch break deduction.
    * Overtime calculation based on specific Role policies.

---

## Project Structure

```text
src/
 ├── app/
 │   ├── Main.java              # System Bootstrapper & Database Setup
 │   └── HRSystem.java          # Controller & User Interface
 │
 ├── dao/                       # Data Access Layer
 │   ├── EmployeeDAO.java       # SQL operations for Employees
 │   └── TimeRecordDAO.java     # SQL operations for Time Records
 │
 ├── db/
 │   └── DatabaseConnection.java # JDBC Connection Factory & Schema Migration
 │
 └── model/                     # Domain Layer
     ├── Employee.java
     ├── EmployeeStatus.java
     ├── Role.java
     └── TimeRecord.java

```

---

## Business Rules

1. **Role Constraints:**
* **Manager:** Trust position; no overtime allowed (Limit: 0h).
* **Analyst:** Operational role; up to 3 hours of overtime allowed.
* **Intern:** Training role; strict schedule (Limit: 0h).


2. **Time Logic:**
* Valid working hours range: 06:00 to 22:00.
* Check-out must always occur after Check-in.
* One hour is automatically deducted for lunch break from the total worked hours.


3. **Data Integrity:**
* Time records cannot be saved for non-existent employees (Foreign Key constraint).
* Employees are loaded from the database immediately upon system startup.



---

## Roadmap

The project evolves step by step, preserving backward compatibility.

### Phase 1 – Core Domain [Completed]

* Basic Employee & Role structure.
* In-memory data storage.
* Core business logic for time tracking.

### Phase 2 – Persistence [Completed]

* Database integration (H2).
* JDBC Connection handling.
* DAO Pattern implementation.
* Schema migration (Auto-create tables).

### Phase 3 – REST API [Next Step]

* Migration to Spring Boot.
* Replacement of JDBC with JPA / Hibernate.
* Implementation of REST Controllers.
* DTO pattern and Service Layer.

### Phase 4 – Security [Planned]

* Authentication with Spring Security.
* JWT Token implementation.
* Role-based access control.

---

## Technologies

* **Java 17 LTS:** Core programming language.
* **Maven:** Dependency management and build automation.
* **H2 Database:** SQL Database engine running in embedded mode.
* **JDBC:** Native Java API for database connectivity.

---

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Ensure Maven dependencies are loaded (specifically `com.h2database`).
4. Run the `Main.java` file.
5. The database file will be automatically created in the `./data` directory within the project root.

---

## Purpose

This project serves as a portfolio piece demonstrating the ability to build clean, maintainable backend code, handle database integrations manually (understanding the underlying mechanics of JDBC), and structure complex business rules.

