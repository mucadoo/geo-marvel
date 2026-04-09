# Geo-Marvel Project

Geo-Marvel is a Java EE application that integrates Marvel API data with geographic locations. It allows users to track their location and find Marvel characters associated with specific geographical points.

## Project Structure

The project is a multi-module Maven application:

- **`ejb-module`**: Contains the business logic and Enterprise JavaBeans (EJBs).
- **`jar-module`**: Contains shared data models and utilities.
- **`rest-api-module`**: JAX-RS implementation providing the RESTful API endpoints.
- **`ear-module`**: Enterprise Archive module for packaging the entire application.
- **`front-module`**: Web front-end using JSP and JavaScript.

## Architecture

- **Backend**: Java EE (EJB, JAX-RS, JPA)
- **Frontend**: JSP, HTML, JavaScript
- **Messaging**: Apache ActiveMQ Artemis for logging and asynchronous tasks.
- **Database**: Apache Derby
- **Server**: WildFly Application Server
- **Containerization**: Docker & Docker Compose

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Docker & Docker Compose
- Marvel API Keys (Public and Private)

## Configuration

Before running the application, create a `.env` file in the root directory with the following variables:

```env
MARVEL_API_KEY_PUBLIC=your_public_key
MARVEL_API_KEY_PRIVATE=your_private_key
DB_USER=your_db_user
DB_PASSWORD=your_db_password
DB_NAME=your_db_name
```

## How to Run

### Using Docker Compose (Recommended)

1. Build the project using Maven:
   ```bash
   mvn clean install
   ```
2. Start the services:
   ```bash
   docker-compose up --build
   ```

The application will be available at `http://localhost:8080/front-module`.

### Manual Deployment

1. Configure a WildFly server with an Apache Derby datasource and ActiveMQ Artemis integration.
2. Build the EAR file: `mvn clean install`.
3. Deploy the generated `.ear` file from `ear-module/target/` to your WildFly server.

## API Endpoints

The REST API is available under `/rest-api-module/api/` (exact context root may depend on deployment configuration). Key resources include:

- `/users`: Manage users.
- `/positions`: Track and retrieve user locations.
- `/marvel`: Fetch Marvel character data.
- `/user-plus-marvel`: Integrated data combining users and Marvel characters.

## Development

### Tools Used
- **Apache Derby**: Used as the relational database.
- **WildFly**: Application server for hosting the Java EE components.
- **Artemis**: Message broker for handling asynchronous communication.
