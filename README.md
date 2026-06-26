# Spring Boot To-Do App

A minimal to-do list app built with Spring Boot. No database — all data lives in memory (resets on restart).

## Project Structure

```
src/main/java/com/example/todo/
├── TodoApplication.java          ← Entry point
├── model/Todo.java               ← Data model
├── service/TodoService.java      ← In-memory storage (ConcurrentHashMap)
└── controller/TodoController.java ← REST API (/api/todos)

src/main/resources/
├── application.properties        ← server.port=${PORT:8080}
└── static/index.html             ← Frontend UI
```

## REST API

| Method | Endpoint              | Description         |
|--------|-----------------------|---------------------|
| GET    | /api/todos            | Get all todos       |
| GET    | /api/todos/{id}       | Get one todo        |
| POST   | /api/todos            | Create a todo       |
| PUT    | /api/todos/{id}       | Update a todo       |
| PATCH  | /api/todos/{id}/toggle| Toggle complete     |
| DELETE | /api/todos/{id}       | Delete a todo       |

## Run Locally

```bash
mvn spring-boot:run
```

Then open http://localhost:8080

## Deploy to Render

1. Push this project to a GitHub repository.
2. Go to https://render.com → **New** → **Web Service**.
3. Connect your GitHub repo.
4. Render will auto-detect the `render.yaml` and configure:
   - **Build:** `mvn clean package -DskipTests`
   - **Start:** `java -jar target/todo-0.0.1-SNAPSHOT.jar`
5. Click **Deploy**. Render injects `PORT` automatically — Spring Boot picks it up via `${PORT:8080}`.

> ⚠️ Data is in-memory only. It resets every time the service restarts.
