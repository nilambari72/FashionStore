# FashionStore 🛍️

A full-stack Java E-Commerce Web Application built using MVC Architecture.

## Tech Stack
- Java Servlets & JSP
- MySQL Database
- Apache Tomcat
- Maven
- JSTL

## Features
- User Login & Registration
- Product Listing with Search & Filters
- Product Details with Size Selection
- Shopping Cart
- Checkout & Order Placement
- My Orders Page

## Setup Instructions

### 1. Database Setup
Run the SQL from `database.sql` file in MySQL Workbench.

### 2. Configure Password
Open `src/main/java/com/fashionstore1/util/DBConnection.java` and change:
```java
private static final String PASSWORD = "your_password"; // Change this
```

### 3. Run in Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Right-click project → Run As → Run on Server (Tomcat 10+)
3. Visit: http://localhost:8080/FashionStore
