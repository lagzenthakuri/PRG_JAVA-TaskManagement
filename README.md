# PRG_JAVA-TaskManagement

A simple **Task Manager** REST API built with **Spring Boot** and **MongoDB**.
It exposes full CRUD operations for managing tasks (create, read, update, delete).

---

## Tech Stack

| Component | Version / Detail |
|-----------|------------------|
| Language | Java 17 |
| Framework | Spring Boot 4.1.0 |
| Database | MongoDB |
| Data Layer | Spring Data MongoDB (`MongoRepository`) |
| Build Tool | Maven (wrapper included) |

---

## Project Structure

```
src/main/java/com/taskmanager/taskManagement/
├── TaskManagerApplication.java     # Spring Boot entry point
├── controller/
│   └── TaskController.java         # REST endpoints (/task)
├── service/
│   └── TaskService.java            # Business logic layer
├── repository/
│   └── TaskRepository.java         # MongoRepository interface
└── entity/
    └── Task.java                   # Task document model
```

Request flow: **URL → Controller → Service → Repository → MongoDB**

---

## Task Model

| Field | Type | Description |
|-------|------|-------------|
| `id` | String | Auto-generated MongoDB document id |
| `title` | String | Title of the task |
| `description` | String | Detailed description |
| `status` | String | e.g. `PENDING`, `IN_PROGRESS`, `COMPLETED` |
| `priority` | int | Priority level (higher number = higher priority) |

Example JSON:

```json
{
  "id": "68a5f1c2e4b0a1d2c3f4a5b6",
  "title": "Finish Java assignment",
  "description": "Complete the Task Manager CRUD project",
  "status": "PENDING",
  "priority": 1
}
```

---

## API Routes

Base URL: `http://localhost:8080/task`

| # | Method | Endpoint | Description | Request Body | Response |
|---|--------|----------|-------------|--------------|----------|
| 1 | `GET` | `/task/welcome` | Health / welcome check | — | `Welcome` |
| 2 | `POST` | `/task` | Create a new task | `Task` JSON | Created `Task` |
| 3 | `GET` | `/task` | Get all tasks | — | `List<Task>` |
| 4 | `GET` | `/task/id/{myId}` | Get a single task by id | — | `Task` |
| 5 | `PUT` | `/task/id/{myId}` | Update a task by id | `Task` JSON (partial allowed) | Updated `Task` |
| 6 | `DELETE` | `/task/id/{myId}` | Delete a task by id | — | `Task deleted sucessfully` |

### Route Details

#### 1. Welcome
```http
GET /task/welcome
```
Returns the plain text `Welcome`. Useful to verify the app is running.

---

#### 2. Create Task
```http
POST /task
Content-Type: application/json
```
```json
{
  "title": "Finish Java assignment",
  "description": "Complete the Task Manager CRUD project",
  "status": "PENDING",
  "priority": 1
}
```
Saves the task to MongoDB and returns the created task.

---

#### 3. Get All Tasks
```http
GET /task
```
Returns an array of every task stored in the database.

---

#### 4. Get Task By Id
```http
GET /task/id/68a5f1c2e4b0a1d2c3f4a5b6
```
Returns the matching task, or an empty body if no task with that id exists.

---

#### 5. Update Task By Id
```http
PUT /task/id/68a5f1c2e4b0a1d2c3f4a5b6
Content-Type: application/json
```
```json
{
  "status": "COMPLETED",
  "priority": 3
}
```
**Partial update** — only the fields you send are changed:
- `title`, `description`, `status` are updated only if non-null and non-empty.
- `priority` is updated only if greater than `0`.
- Any field left out keeps its existing value.

Returns the updated task, or an empty body if the id was not found.

---

#### 6. Delete Task By Id
```http
DELETE /task/id/68a5f1c2e4b0a1d2c3f4a5b6
```
Deletes the task and returns the text `Task deleted sucessfully`.

---

## Configuration

`src/main/resources/application.properties`:

```properties
spring.application.name=task-manager
spring.data.mongodb.uri=mongodb://localhost:27017/taskmanager
#server.port=8081
```

- Default server port is **8080**. Uncomment `server.port` to change it.
- MongoDB must be running locally on port **27017**; the database `taskmanager` is created automatically on first insert.

---

## Getting Started

### Prerequisites
- Java 17 or higher
- MongoDB running locally (`mongod`)
- Maven (or use the bundled wrapper)

### Run the application

```bash
# clone
git clone https://github.com/lagzenthakuri/PRG_JAVA-TaskManagement.git
cd PRG_JAVA-TaskManagement

# run (Linux / macOS)
./mvnw spring-boot:run

# run (Windows)
mvnw.cmd spring-boot:run
```

### Build a jar

```bash
./mvnw clean package
java -jar target/task-manager-0.0.1-SNAPSHOT.jar
```

---

## Quick Test with cURL

```bash
# welcome
curl http://localhost:8080/task/welcome

# create
curl -X POST http://localhost:8080/task \
  -H "Content-Type: application/json" \
  -d '{"title":"Study Spring Boot","description":"Read docs","status":"PENDING","priority":2}'

# get all
curl http://localhost:8080/task

# get by id
curl http://localhost:8080/task/id/<ID>

# update
curl -X PUT http://localhost:8080/task/id/<ID> \
  -H "Content-Type: application/json" \
  -d '{"status":"COMPLETED"}'

# delete
curl -X DELETE http://localhost:8080/task/id/<ID>
```

---

## Author

**Lagzen Thakuri**
