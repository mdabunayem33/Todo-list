# 📝 Todo List App — Spring Boot + PostgreSQL

Simple todo list app. Backend Spring Boot, database PostgreSQL, frontend Thymeleaf.

## Ki ki lagbe (Requirements)

- Java 17 (ba er upore)
- Maven
- PostgreSQL

## Setup — step by step

### 1. Database banao

PostgreSQL e login kore ekta database banao:

```sql
CREATE DATABASE todo_db;
```

### 2. Password set koro

`src/main/resources/application.properties` file kholo, ei line ta tomar
PostgreSQL password diye change koro:

```
spring.datasource.password=your_password_here
```

Username jodi `postgres` na hoy, seta o thik koro.

### 3. App chalao

Project folder e giye terminal e:

```bash
mvn spring-boot:run
```

Prothombar dependency download hote ektu somoy nibe.

### 4. Browser e kholo

```
http://localhost:8080
```

Byas! Table (`tasks`) nije toiri hoye jabe — kichu manually banate hobe na.

## Project structure

```
todo-app/
├── pom.xml                          # Maven dependencies
└── src/main/
    ├── java/com/nayem/todo/
    │   ├── TodoApplication.java     # Main class
    │   ├── model/Task.java          # Database entity
    │   ├── repository/              # Data access
    │   ├── service/                 # Business logic
    │   └── controller/
    │       ├── WebController.java   # Thymeleaf pages
    │       └── ApiController.java   # REST API
    └── resources/
        ├── application.properties   # Config
        ├── templates/index.html     # Frontend
        └── static/css/style.css     # Styling
```

## REST API endpoints (bonus)

Web page chara, JSON API o ache. Postman ba curl diye test korte parba:

| Method | URL                          | Kaj                    |
|--------|------------------------------|------------------------|
| GET    | /api/tasks                   | Shob task dekho        |
| POST   | /api/tasks                   | Notun task add         |
| PUT    | /api/tasks/{id}/toggle       | Done/undone toggle     |
| DELETE | /api/tasks/{id}              | Task delete            |

Add korar example:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"text":"Assignment shesh koro"}'
```

## Architecture (bujhe rakho)

```
Browser → Controller → Service → Repository → PostgreSQL
```

- **Controller** — request receive kore
- **Service** — logic handle kore
- **Repository** — database er sathe kotha bole
- **Model (Entity)** — table er structure

Eta standard layered architecture — interview eo kaje debe.
