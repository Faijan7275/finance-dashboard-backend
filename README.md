
# Finance Dashboard Backend (REST API)

This project is a backend system for managing financial records and user roles. It provides APIs for user management, financial data handling, and dashboard analytics.


## Features

* User Management (CRUD)
    * Create, update, delete, and fetch users
* Financial Record Management (CRUD)
    * Manage income and expense records
* Dashboard Analytics
    * Total Income → Sum of all records where type = INCOME
    * Total Expense → Sum of all records where type = EXPENSE
    * Net Balance → Income − Expense
    * Category-wise Summary → Expense grouped by category
    * Recent Transactions → Latest 5 records
* Role-Based Access Control
    * ADMIN → Full access
    * ANALYST → Read records + dashboard
    * VIEWER → Dashboard only


## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Spring Security (JWT)
* MySQL


## Authentication and Authorization


* JWT-based authentication is implemented
* Users login using email and password
* A JWT token is generated and must be passed in the Authorization header

* Using the Token

    * After login, include the token in all requests:

    * Authorization: Bearer <your_token>
## API Documentation

Swagger UI:
http://localhost:9090/swagger-ui/index.html


## How to Run

1. Clone the repository
2. Configure MySQL in application.properties
3. Run the application
4. Use Swagger or Postman to test APIs
## Assumptions

* Each financial record belongs to a user
* Category is free text
* Dashboard aggregates all records
* Authentication is JWT-based
## Screenshots

1. Swagger UI – Home
![Swagger UI Home](screenshots/swagger-home.png)

2. Postman Login
![Login](screenshots/login.png)

3. Dashboard
![Dashboard](screenshots/admindashboard.png)


