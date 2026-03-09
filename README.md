# Spring Boot CRUD REST API

REST API developed using **Spring Boot**, **Java**, and **MySQL**.
This project was created to practice backend development concepts such as REST architecture, database integration, and layered application design.

## 🚀 Technologies

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* MySQL
* Maven

## 📁 Project Structure

```
src/main/java/com/luis/first_spring_app
│
├── controller      # REST controllers
├── service         # Business logic
├── domain          # Entities / Models
├── configuration   # Application configuration
```

## ⚙️ Setup and Installation

### 1. Clone the repository

```
git clone https://github.com/luisFernandoJv/springboot-crud-api.git
```

### 2. Navigate to the project folder

```
cd springboot-crud-api
```

### 3. Configure the database

Update the `application.properties` file:

```
spring.datasource.url=jdbc:mysql://localhost:3306/testdb
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run the application

Using Maven:

```
./mvnw spring-boot:run
```

Or run the main class inside your
