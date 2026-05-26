# Pharmacy Management System

A beginner-friendly Pharmacy Management System prototype built with Spring Boot, Thymeleaf, and Spring Security.

## Tech Stack
- **Backend:** Java 17, Spring Boot 3.x
- **Database:** H2 In-Memory Database (No setup required!)
- **Frontend:** HTML5, Thymeleaf, Tailwind CSS (via CDN)
- **Security:** Spring Security (In-memory authentication)

## Features
- **Authentication:** Secure login for users.
- **Dashboard:** Browse a catalog of available medicines with dynamic stock tracking.
- **Order Management:** Place orders and track them in the "My Orders" section.
- **Zero Configuration:** Uses H2 database which runs entirely in memory, making it perfect for immediate local testing.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 17 or higher installed on your machine.

### Running Locally
1. Navigate to the project directory in your terminal:
   ```bash
   cd pharmacy
   ```
2. Run the application using the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Open your web browser and go to:
   **http://localhost:8080**

### Login Credentials
- **Username:** `admin`
- **Password:** `password`

### Database Console
You can view the in-memory database using the H2 console:
- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:pharmacydb`
- **Username:** `sa`
- **Password:** `password`

## Deployment
Since this uses an H2 in-memory database, it's designed for local development. To deploy to production (like Render or Railway):
1. Switch the database dependency from H2 to MySQL in `pom.xml`.
2. Update `application.properties` with the production database URL and credentials.
3. Push to GitHub and connect the repository to your chosen PaaS provider.
