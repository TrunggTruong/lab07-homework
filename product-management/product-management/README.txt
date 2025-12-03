# Product Management System

## Student Information
- **Name:** Trương Lê Hiếu Trung	
- **Student ID:** ITITWE21091
- **Class:** Web Application Development_S1_2025-26_G01_lab02

## Technologies Used
- Spring Boot 3.3.x
- Spring Data JPA
- MySQL 8.0
- Thymeleaf
- Maven

## Setup Instructions
1. Import project into VS Code
2. Create database: `product_management`
3. Update `application.properties` with your MySQL credentials
4. Run: `mvn spring-boot:run`
5. Open browser: http://localhost:8080/products

## Completed Features
- [x] CRUD operations
- [x] Search functionality
- [x] Advanced search with filters
- [x] Validation
- [x] Sorting
- [ ] Pagination
- [ ] REST API (Bonus)

## Project Structure
entity/ - JPA entities
repository/ - Data access layer
service/ - Business logic layer
controller/ - Web controllers
templates/ - Thymeleaf views


## Database Schema
See `schema.sql` for database structure.

## Known Issues
**Sort Resets Search Filter:**
   - **Issue:** When a user searches for a product (e.g., types "Laptop") and then clicks on a column header (like "Price") to sort, the application resets to show *all* products instead of just sorting the search results.

## Time Spent
Approximately 8 hours

## Screenshots
See `screenshots/` folder.

