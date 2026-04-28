# Library Management System

A full-stack Library Management System built with Spring Boot, Thymeleaf, HTML, CSS, JavaScript, Java, JPA, and MySQL.

This is a classic interview-ready project that demonstrates CRUD operations, service-layer business logic, database integration, form validation, and a practical dashboard interface.

## Features

- Book catalog with add, search, and status filtering
- Member management with duplicate email protection
- Issue available books to members
- Return issued books
- Late return fine calculation
- Dashboard cards for total books, available books, issued books, members, and overdue loans
- MySQL database persistence using Spring Data JPA
- Responsive HTML/CSS interface
- Small JavaScript enhancements for default due dates and flash messages

## Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML, CSS, JavaScript
- Maven

## Project Structure

```text
src/main/java/com/example/library
|-- book      # Book entity, repository, service, status
|-- member    # Member entity, repository, service
|-- loan      # Loan entity, repository, service, fine calculation
`-- LibraryController.java

src/main/resources
|-- templates/index.html
|-- static/css/styles.css
|-- static/js/app.js
`-- application.properties
```

## Requirements

- Java 17 or newer
- Maven 3.9 or newer
- MySQL running locally

## Database Setup

The default database name is:

```text
library_management
```

The app can create the database automatically because the JDBC URL includes:

```text
createDatabaseIfNotExist=true
```

If you prefer to create it manually:

```sql
CREATE DATABASE library_management;
```

## Configuration

Database settings are in:

```text
src/main/resources/application.properties
```

By default, the app reads these environment variables:

```properties
DB_URL=jdbc:mysql://localhost:3306/library_management?createDatabaseIfNotExist=true
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

For local testing, you can either set environment variables or edit `application.properties` on your own machine.

PowerShell example:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
mvn spring-boot:run
```

## Run The App

```powershell
mvn spring-boot:run
```

Open:

```text
http://localhost:8081
```

## Run Tests

```powershell
mvn test
```

## Fine Calculation

The system charges:

```text
Rs 5 per late day
```

Example: if a book is returned 3 days late, the fine is `Rs 15`.

## Screens

- Dashboard summary
- Book catalog
- Add book form
- Issue book form
- Active loans and return action
- Member management

## Future Improvements

- Login roles for librarian/admin
- Pagination for large catalogs
- Edit/delete book and member records
- Loan history page
- Export reports as CSV or PDF
