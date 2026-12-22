# Digital Banking Management System

A backend application developed using Java and Spring Boot to manage customer information and banking-related operations through RESTful APIs.

## Technologies Used

- Java 17
- Spring Boot 3.5.8
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- JUnit 5
- Mockito
- Git and GitHub

## Current Features

- Customer creation and retrieval
- Customer listing with pagination and sorting
- Customer information updates using PUT and PATCH
- Customer deletion
- Request validation
- Global exception handling
- Duplicate email validation
- Unit testing using JUnit 5 and Mockito

## Project Structure

- controller – REST API endpoints
- service – Business logic
- repository – Data access layer
- entity – JPA entities
- dto – Request and response objects
- exception – Custom exceptions and global exception handling
- config – Application configuration

## Database Configuration

The application uses MySQL.

Configure the following environment variables before running the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Running the Application

1. Clone the repository.
2. Configure the MySQL database.
3. Set the required environment variables.
4. Build the project using Maven.
5. Run `DigitalBankingSystemApplication`.

## Project Status

Currently under development. Additional banking modules and features will be added progressively.