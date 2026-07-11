# Inventory Management System - Backend Overview

## Project Goal
Build a small-scale, production-style Inventory Management System that can be rebuilt in any backend technology.

## Architecture
Controller -> Service -> Repository -> Database

DTOs are used between Controller and Service.
Entities are never exposed directly.

## Technology (Current)
- Java 21
- Spring Boot 3
- PostgreSQL
- Spring Data JPA
- JWT
- Swagger
- Maven
- Lombok

## Modules
### Authentication
- Register
- Login
- BCrypt
- JWT (24-hour expiry)

### Category
- CRUD
- Pagination
- Sorting
- Prevent delete if products exist

### Supplier
- CRUD
- Search
- Pagination

### Customer
- CRUD

### Product
Fields:
- SKU
- Name
- Description
- Price
- Quantity
- Min Stock
- Max Stock
- Category
- Supplier

Features:
- CRUD
- Search
- Pagination
- Sorting
- Specification filters

### Dashboard
- Total Products
- Categories
- Suppliers
- Customers
- Inventory Value
- Low Stock Count

### Inventory
- Stock In
- Stock Out
- Stock Adjustment
- Transaction History

### Inventory Alerts
- Low Stock
- Out of Stock
- Near Max Stock

### Reports
- Stock Report
- Category Summary
- Supplier Summary
- Inventory Valuation
- Low Stock Report

## Relationships
- Category 1 -> Many Products
- Supplier 1 -> Many Products
- Product 1 -> Many Inventory Transactions

## API Features
- Pagination
- Sorting
- Filtering
- Specifications
- JWT Authentication
- Swagger
- RFC9457 ProblemDetail

## Business Rules
- SKU unique
- Category mandatory
- Supplier mandatory
- Stock cannot be negative
- Stock cannot exceed max stock
- Cannot delete linked category/supplier
- Passwords encrypted

## Design Patterns
- Layered Architecture
- DTO Pattern
- Static Mapper Pattern
- Repository Pattern
- Specification Pattern
- Constructor Injection
- Global Exception Handling

## Future
- React Frontend
- Docker
- CI/CD
- Playwright
- Selenium
- Cypress
- REST Assured
