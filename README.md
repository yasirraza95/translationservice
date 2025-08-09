**Translation Management Service**

This is an API-driven service for managing translations, built with Spring Boot. It provides endpoints for creating,
updating, viewing, and searching translations, along with an optimized JSON export for frontend applications.

**Features**

**Multi-Locale Translations:**

Supports translations for multiple locales (en, fr, es), with a scalable database schema for future expansion.

**Tagging:**

Translations can be tagged for context (e.g., mobile, desktop).

**RESTful API:**

Endpoints to create, update, view, and search translations.

**JSON Export:**

Provides a high-performance JSON export of all translations, designed for frontend use.

**Authentication:**

The API is secured using token-based authentication.

**Getting Started**

**Prerequisites**

- Java 17 or higher
- Docker and Docker Compose
- Maven

**Setup Instructions**

**1. Clone the Repository:**

git clone https://github.com/your-username/translationservice.git
cd translationservice

**2. Database Configuration:**

The application is configured to use a MySQL database within a Docker container. No local MySQL setup is required.
The database configuration is handled by docker-compose.yml.

The application is configured to use a MySQL database within a Docker container. No local MySQL setup is required.
The database configuration is handled by docker-compose.yml.

- spring.datasource.url=jdbc:mysql://db:3306/translationdb?useSSL=false&allowPublicKeyRetrieval=true
- spring.datasource.username=db_username
- spring.datasource.password=db_password
- spring.jpa.hibernate.ddl-auto=create-drop

docker-compose.yml:
- SPRING_DATASOURCE_USERNAME=db_username
- SPRING_DATASOURCE_PASSWORD=db_password
- MYSQL_ROOT_PASSWORD=db_password

**3. Seeder Records Configuration:**

- app.seeder.record-count=100000

**4. Run the Application with Docker Compose:**

The provided docker-compose.yml file will build your application, start a MySQL database, and set up the network
between them.

docker-compose up --build


The service will start on http://localhost:8080 once all containers are healthy.


**API Documentation**

The API is documented using OpenAPI/Swagger. Once the application is running, you can access the documentation at:

**Swagger UI:** http://localhost:8080/swagger-ui.html

**Performance and Scalability**


**Database Seeding**

A command-line runner is provided to populate the database with over 100,000 records for performance testing.
To run it, you can execute a specific Maven profile or run a separate executable.(Note: Please specify the exact
command or tool for your project here.)

**Design Choices**

**Database Schema:**

The schema is designed for scalability with clear relationships between locales, tags, and translations.

**Optimized Queries:**

SQL queries are optimized with appropriate indexing to ensure millisecond response times.

**SOLID Principles:**

The codebase adheres to SOLID principles, making it modular, maintainable, and easy to extend.