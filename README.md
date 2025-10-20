# Spring Boot + PostgreSQL + Docker API

This project demonstrates how to create a **Spring Boot** REST API connected to a **PostgreSQL** database, and how to containerize both using **Docker**. The project also includes **Swagger UI** for easy API documentation and testing.

---

## 🚀 **Tech Stack**:

- **Spring Boot** (Java Framework for building REST APIs)
- **PostgreSQL** (Relational Database)
- **Docker** (Containerization)
- **Swagger** (API Documentation)

---

## ✨ **Features**:

- Spring Boot-based REST API with endpoints for managing buses.
- PostgreSQL for data storage.
- Docker for creating a containerized environment for both the app and the database.
- Swagger UI for interactive API documentation and testing.

---

## 🛠 **Setup and Running the Project**

Follow these steps to run the project both with **Docker** and **locally**.

### 1. Clone the Repository

```bash
git clone [https://github.com/Saivenkat047/springboot-postgresql.git](https://github.com/Saivenkat047/springboot-postgresql.git)
cd springboot-postgresql-docker
```

### 2. Running the Application Locally (Without Docker)

## 2.1. Build the Project

Use Maven to build the application:

```bash
mvn clean install
``` 
## 2.2. Run the Application

To run the Spring Boot application locally:

```bash
mvn spring-boot:run
```

## 2.3. API Endpoints

Once the app is running, you can use Swagger UI to interact with your API:
```bash
Swagger UI: http://localhost:8080/swagger-ui/index.html
```

Here are the available endpoints:

```bash
GET /api/buses - Get a list of all buses
POST /api/buses - Create a new bus
PUT /api/buses/{id} - Update an existing bus by its ID
DELETE /api/buses/{id} - Delete a bus by its ID
GET /api/buses/{id} - Get details of a specific bus by its ID
```

### 3. Running the Application with Docker
## 3.1. Pull PostgreSQL Docker Image

First, you need to pull the official PostgreSQL image from Docker Hub:

```bash
docker pull postgres
```

## 3.2. Run PostgreSQL in a Docker Container
Run the PostgreSQL container, setting up environment variables for the username, password, and database:

```bash
docker run -d -p 5432:5432 -e POSTGRES_PASSWORD=admin -e POSTGRES_USER=admin -e POSTGRES_DB=mydb --name=postgres_con postgres
```

This will create a PostgreSQL container named postgres_con, running on port 5432, with a database named mydb and the credentials admin/admin.

## 3.3. Build the Spring Boot App Docker Image
Use the following Maven command to package the Spring Boot application:

```bash
mvn clean package
```

Then, build the Docker image for the Spring Boot application:

```bash
docker build -t springapp .
```

## 3.4. Run the Spring Boot Application in Docker
Start the Spring Boot app in a Docker container:

```bash
docker run -p 8080:8080 springapp
```
Now the app should be running in Docker on http://localhost:8080.