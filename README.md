# Online Food Delivery Application

## Project Overview

The Online Food Delivery Application is a web-based platform developed using Java Servlets, JSP, JDBC, and MySQL. The application enables users to register, log in, browse restaurants, view menu items, place food orders, and maintain order history.

This project demonstrates the implementation of Java Web Technologies, Object-Oriented Programming principles, JDBC database connectivity, and the DAO (Data Access Object) design pattern.

---

## Features

### User Management

* User Registration
* User Login Authentication
* User Information Management

### Restaurant Management

* Browse Available Restaurants
* View Restaurant Details

### Menu Management

* View Restaurant Menus
* Display Food Item Details
* Item Availability Management

### Order Management

* Place Food Orders
* Manage Order Items
* Process Customer Orders

### Order History

* View Previous Orders
* Maintain Order Records

---

## Technology Stack

### Backend

* Java
* Servlets
* JDBC

### Frontend

* JSP
* HTML
* CSS

### Database

* MySQL

### Server

* Apache Tomcat

### Development Tools

* Eclipse IDE
* Git
* GitHub

---

## Project Structure

```text
OnlineFoodDeliveryApp
│
├── src/main/java/com/tap
│   │
│   ├── dao
│   │   ├── UserDAO.java
│   │   ├── RestaurantDAO.java
│   │   ├── MenuDAO.java
│   │   ├── OrderDAO.java
│   │   ├── OrderItemDAO.java
│   │   └── OrderHistoryDAO.java
│   │
│   ├── daoimp
│   │   ├── UserDAOImpl.java
│   │   ├── RestaurantDAOImpl.java
│   │   ├── MenuDAOImpl.java
│   │   ├── OrderDAOImpl.java
│   │   ├── OrderItemDAOImpl.java
│   │   └── OrderHistoryDAOImpl.java
│   │
│   ├── model
│   │   ├── User.java
│   │   ├── Restaurant.java
│   │   ├── Menu.java
│   │   ├── Order.java
│   │   ├── OrderItem.java
│   │   └── OrderHistory.java
│   │
│   └── servlet
│       ├── LoginServlet.java
│       ├── RegisterServlet.java
│       └── HomeServlet.java
│
├── src/main/webapp
│   ├── login.html
│   ├── register.html
│   ├── home.jsp
│   ├── img
│   └── WEB-INF/web.xml
│
└── Database (MySQL)
```

---

## Database Entities

The application uses the following entities:

* User
* Restaurant
* Menu
* Order
* OrderItem
* OrderHistory

These entities are mapped to corresponding database tables and managed through DAO implementations using JDBC.

---

## Architecture

The application follows a layered architecture:

```text
Presentation Layer
(JSP, HTML, CSS)
        │
        ▼
Controller Layer
(Servlets)
        │
        ▼
DAO Layer
(Data Access Objects)
        │
        ▼
MySQL Database
```

---

## How to Run the Project

### Prerequisites

* Java JDK 8 or above
* Apache Tomcat Server
* MySQL Server
* Eclipse IDE (or any Java IDE)

### Setup Steps

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Create the required MySQL database.

3. Configure database connection settings in the project.

4. Import the project into Eclipse IDE.

5. Configure Apache Tomcat Server.

6. Deploy the project on Tomcat.

7. Start the server.

8. Open the application in your browser.

---

## Key Concepts Implemented

* Object-Oriented Programming (OOP)
* JDBC Database Connectivity
* Java Servlets
* JSP Development
* DAO Design Pattern
* CRUD Operations
* User Authentication
* Session Handling
* Database Design

---

## Future Enhancements

* Shopping Cart Functionality
* Online Payment Integration
* Restaurant Search and Filters
* Admin Dashboard
* Order Tracking System
* Responsive UI Design

---

## Author

**Supritha**

Developed as an individual academic project to demonstrate Java Web Application Development using Servlets, JSP, JDBC, and MySQL.
