# HR Management System

A Human Resources Management System developed in Java, focused on employee time tracking and real-world HR business rules.

This project is intentionally developed in incremental phases to demonstrate backend evolution, clean architecture, and object-oriented design applied to a corporate context.

---

## Overview

The system simulates a Human Resources portal where employees can be registered and working hours can be tracked according to specific business rules based on employee roles.

The current version is a console-based application, serving as the foundation for future expansions such as persistence, REST APIs, and security.

---

## Current Version

Version 1 – Console Application

### Implemented Features

- Employee registration with multiple roles:
  - Analyst
  - Assistant
  - Coordinator
  - Intern
  - Manager
- Time tracking per employee
- Business rule validations:
  - Entry and exit time validation
  - Automatic lunch break deduction
  - Daily overtime limits based on role
- Object-Oriented Design:
  - Inheritance and polymorphism
  - Domain-driven rules encapsulated in entities
- Separation between application layer and domain layer

---

## Project Structure

```text
src/
 ├── app/
 │   ├── Main.java
 │   └── PortalRH.java
 │
 └── model/
     ├── Funcionario.java
     ├── Analista.java
     ├── Assistente.java
     ├── Coordenador.java
     ├── Estagiario.java
     ├── Gerente.java
     └── RegistroPonto.java
````

---

## Business Rules

* Managers and interns are not allowed to register working hours
* Valid working hours range from 06:00 to 22:00
* One hour lunch break is automatically deducted from daily work time
* Overtime limits:

    * Analyst and Assistant: up to 3 hours per day
    * Coordinator: up to 5 hours per day

---

## Roadmap

The project evolves step by step, preserving backward compatibility.

### Phase 1 – Employee Domain Enhancement

* Add CPF, email, and employee number
* Admission date and employment status
* Separate Role from Employee
* Role history tracking

### Phase 2 – Persistence

* Database integration
* JPA / Hibernate
* Repository pattern
* Remove in-memory data storage

### Phase 3 – REST API

* Spring Boot
* REST controllers
* Service layer
* DTOs
* Validation layer

### Phase 4 – Security

* Authentication
* Authorization by role
* JWT-based security
* Audit logging

### Phase 5 – Advanced HR Modules

* Work schedules and shifts
* Time bank
* Vacation management
* Payroll processing
* Reports and analytics

---

## Technologies

### Current

* Java
* Object-Oriented Programming

### Planned

* Spring Boot
* JPA / Hibernate
* REST API
* JWT Security

---

## Purpose

This project was created to practice backend development using real-world business rules and to demonstrate the evolution of a system from a simple console application to a robust enterprise-level backend solution.

