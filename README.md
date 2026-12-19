# Vendor and Purchase Order Management System

## Problem Statement

Organizations that purchase goods from multiple vendors often manage purchase details manually or across disconnected records. This can make it difficult to track vendors, items, purchase orders, deliveries, payments, and order status.

This project provides a centralized application to manage vendors and their purchase orders. It stores application data in PostgreSQL and exposes REST APIs that can be used with the included web pages or other client applications.

## Solution

The Vendor and Purchase Order Management System uses Spring Boot and Spring Data JPA to provide CRUD operations for vendors, purchase orders, items, order items, payments, and deliveries. Users can create vendors, associate them with purchase orders, and track order status and payment information through REST APIs.

## Key Features

- Create, view, update, and delete vendors
- Create and view purchase orders
- Associate purchase orders with vendors
- View purchase orders by vendor or order ID
- Update and delete purchase orders
- Manage items and order items
- Create and view payments
- Create and view deliveries
- Basic HTML and JavaScript web pages
- PostgreSQL database integration

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Gradle
- Lombok
- HTML
- JavaScript
- JUnit

## Project Structure

```text
src/
  main/
    java/com/spk/vendorandpurchaseordermanagementsystem/
      controller/
      entity/
      repository/
      service/
    resources/
      static/
      application.properties
  test/
    java/
```

## Prerequisites

Install and configure:

- Java 17 or newer
- PostgreSQL
- Git
- A terminal or IDE such as VS Code

## Database Setup

1. Start PostgreSQL.
2. Open SQL Shell or pgAdmin.
3. Create the database:

```sql
CREATE DATABASE vendorandpurchaseordermanagementsystemapplicationdb;
```

The default configuration is in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vendorandpurchaseordermanagementsystemapplicationdb
spring.datasource.username=postgres
spring.datasource.password=1234
spring.jpa.hibernate.ddl-auto=update
```

Replace the username or password in `application.properties` if your local PostgreSQL configuration uses different credentials. Do not publish real database passwords.

## Run the Application

From the project directory:

```powershell
.\gradlew.bat bootRun
```

The application starts on:

```text
http://localhost:8080
```

Open:

- http://localhost:8080/index.html
- http://localhost:8080/orders.html

## Run Tests

```powershell
.\gradlew.bat test
```

Open the generated test report:

```text
build/reports/tests/test/index.html
```

## REST API Overview

### Vendors

| Method | Endpoint | Description |
|---|---|---|
| POST | `/vendors` | Create a vendor |
| GET | `/vendors` | Get all vendors |
| GET | `/vendors/{vendorId}` | Get a vendor |
| PUT | `/vendors/{vendorId}` | Update a vendor |
| DELETE | `/vendors/{vendorId}` | Delete a vendor |

Example:

```powershell
Invoke-RestMethod -Method Post `
  -Uri "http://localhost:8080/vendors" `
  -ContentType "application/json" `
  -Body '{"vendorName":"Office Supplier","email":"supplier@example.com","phone":"1234567890","address":"Main Street","status":"ACTIVE","productType":"Office"}'
```

### Purchase Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders/{vendorId}` | Create an order for a vendor |
| POST | `/orders` | Create an order |
| GET | `/orders` | Get all orders |
| GET | `/orders/{orderId}` | Get an order |
| GET | `/orders/vendors/{vendorId}` | Get orders for a vendor |
| PUT | `/orders/{orderId}/status` | Update an order status |
| DELETE | `/orders/{orderId}` | Delete an order |

Example:

```powershell
Invoke-RestMethod -Method Post `
  -Uri "http://localhost:8080/orders/1" `
  -ContentType "application/json" `
  -Body '{"status":"PENDING","totalAmount":125.50}'
```

### Items

| Method | Endpoint | Description |
|---|---|---|
| POST | `/items` | Create an item |
| GET | `/items` | Get all items |
| GET | `/items/{id}` | Get an item |
| PUT | `/items/{id}` | Update an item |
| DELETE | `/items/{id}` | Delete an item |

### Order Items

| Method | Endpoint | Description |
|---|---|---|
| POST | `/order-items` | Create an order item |
| GET | `/order-items` | Get all order items |
| GET | `/order-items/{id}` | Get an order item |
| DELETE | `/order-items/{id}` | Delete an order item |

### Payments

| Method | Endpoint | Description |
|---|---|---|
| POST | `/payments` | Create a payment |
| GET | `/payments` | Get all payments |
| GET | `/payments/{id}` | Get a payment |

### Deliveries

| Method | Endpoint | Description |
|---|---|---|
| POST | `/deliveries` | Create a delivery |
| GET | `/deliveries` | Get all deliveries |
| GET | `/deliveries/{id}` | Get a delivery |

## Future Improvements

- Add authentication and role-based authorization
- Add validation and consistent error responses
- Add payment and delivery relationships
- Add order-item price calculations
- Add unit and integration test coverage
- Add a Docker configuration
- Deploy the application to a cloud platform
