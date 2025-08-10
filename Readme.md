
---

# Habit Tracker - Spring Boot + Spring Batch Learning Project

## 📌 Project Idea

The Habit Tracker app is a **hands-on learning project** to deeply understand **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **Spring Batch** internals.

It tracks daily habits, applies penalties for missed habits, and sends notifications for repeated misses using batch jobs.

---

## 🎯 Learning Goals and Approach

We’re not just coding; we’re uncovering *how Spring Boot works internally* and *why we do things in a particular way*:

* **Spring Boot basics**: How annotations like `@RestController` map HTTP requests to Java methods. What Spring’s IoC (Inversion of Control) container does behind the scenes to manage your beans.
* **Spring Data JPA & Hibernate**: How entities map to database tables. What happens when you call repository methods. The role of the persistence context and transaction management.
* **REST API design**: How to structure endpoints for CRUD operations and data validation. How JSON request bodies are converted to Java objects using Jackson.
* **Spring Batch**: Why batch jobs are suited for scheduled, large-scale processing like sending notifications. How batch jobs are configured and executed step by step.
* **Testing and Debugging**: Using tools like H2 console and Postman to verify functionality and understand data flow.

---

## 🛠 Current Progress

* Created Spring Boot project with dependencies:

    * `spring-boot-starter-data-jpa` — JPA and Hibernate integration
    * `spring-boot-starter-web` — REST API support
    * `h2database` — In-memory DB for rapid development and testing
    * `lombok` — Boilerplate reduction

* Configured application.properties for H2 DB and JPA auto DDL generation.

* Created a simple `HelloController` with `@RestController` to test REST endpoint mapping.

* Developed `UserController` with REST endpoints:

    * `GET /users` — fetch all users
    * `GET /users/search?name=` — search users by name
    * `POST /users` — save a user from JSON request body

**Why we do this:**

* `@RestController` combines `@Controller` and `@ResponseBody`, telling Spring to serialize Java return objects directly to JSON HTTP responses.
* `@GetMapping` and `@PostMapping` map HTTP methods and URLs to methods, letting us build RESTful APIs easily.
* `@RequestBody` tells Spring to deserialize JSON request payloads into Java objects using Jackson — enabling clean API inputs.
* Using a service layer (`UserService`) separates business logic from controller code — a good design pattern for maintainability.

---

## 📂 Project Structure

```
habitTracker/
 ├── src/main/java/com/code/habittracker
 │    ├── controller/
 │    │     └── UserController.java  // REST endpoints handling HTTP requests
 │    ├── entity/
 │    │     └── User.java            // JPA Entity mapped to DB table
 │    ├── repository/
 │    │     └── UserRepository.java  // Interface extending JpaRepository
 │    ├── service/
 │    │     └── UserService.java     // Business logic layer
 │    └── HabitTrackerApplication.java // Main Spring Boot Application
 ├── src/main/resources/
 │    ├── application.properties      // Database and JPA config
 │    └── static/ (future use)
 └── pom.xml                          // Maven dependencies
```

---

## 🚀 Next Steps & Deeper Learning Path

1. **Entity and JPA mapping:**

    * Create `Habit`, `HabitLog`, and `User` entities with proper JPA annotations.
    * Understand how Hibernate manages entity states (transient, persistent, detached).
    * Explore lazy vs eager loading, cascading, and transaction management.

2. **Repositories and Queries:**

    * Define `JpaRepository` interfaces to provide CRUD methods without implementation.
    * Learn how Spring Data JPA derives queries from method names or custom `@Query` annotations.

3. **Build REST APIs:**

    * Add endpoints for habit management (`add/edit/delete`).
    * Use `@Valid` and validation annotations for input data integrity.
    * Handle exceptions globally with `@ControllerAdvice`.

4. **Spring Batch Integration:**

    * Schedule batch jobs for daily habit checks and notification triggers.
    * Define batch `Job`, `Step`, `ItemReader`, `ItemProcessor`, and `ItemWriter`.
    * Dive into how Spring Batch manages transactions, chunk processing, and restartability.

5. **Testing:**

    * Write unit and integration tests for controllers, services, and batch jobs.
    * Use H2 console and Postman for manual verification and debugging.

---

## 🧪 Running the Project

1. Clone repo and open in IDE with Java support.
2. Run with:

   ```bash
   mvn spring-boot:run
   ```
3. Access APIs with Postman or browser:

    * `GET http://localhost:8080/hello` to verify app is running
    * `GET http://localhost:8080/users` to get all users
    * `POST http://localhost:8080/users` with JSON body to add user
4. Use H2 Console at `http://localhost:8080/h2-console`

    * JDBC URL: `jdbc:h2:mem:testdb`
    * Username: `demo`
    * Password: `demo`

---

## 📌 Current Progress (Updated)

### Created `UserRepository` and `UserService`

* **`UserRepository`**

    * Extends Spring Data JPA’s `JpaRepository`, giving you ready-to-use CRUD and pagination methods without writing implementation code.
    * Acts as the data access layer, abstracting direct database operations.

* **`UserService`**

    * Contains business logic related to users.
    * Calls repository methods to fetch, save, or query user data.
    * Keeps controllers clean by handling data operations and rules here.

**Why this layered design?**

* Separates concerns: Controller → Service → Repository.
* Promotes testability (you can test services without web layer).
* Makes the code easier to maintain and extend.
* Spring’s dependency injection automatically wires these components using annotations (`@Service`, `@Repository`, `@Autowired` or constructor injection).

**Next focus:**

* Extend the User entity to include validations.
* Explore DTOs (Data Transfer Objects) if you want to separate API models from DB entities.
* Start working on Habit and HabitLog entities with the same pattern.

---

## About Me

I’m new to **Spring Boot** and **Spring Batch**, and learning them step-by-step through this project.  
My goal is to build a strong foundation by understanding both *how* these frameworks work internally and *why* we use certain patterns and features.  
This hands-on project helps me practice real-world skills relevant to my job.

---

## 📝 Project Workflow & Features

* Users create habits they want to follow daily (e.g., reading, exercise, meditation).
* Each day, users log in and mark which habits they completed or skipped.
* If a user skips the same habit for 2 or more consecutive days, a penalty is applied.
* We plan to add a **streak** feature to reward consecutive habit completion.
* The system uses **Spring Batch jobs** to:

    * Check daily logs to detect missed habits and apply penalties.
    * Send notifications to users who haven't updated their habit logs for previous days within a certain timeframe.
* After the allowed update window passes for a day, users can no longer modify that day’s habit log.
* Frontend plans: Open to learning JavaScript frameworks (React, Vue, Angular) to build a user-friendly interface.


---

## 🤝 About Your Learning Partner (ChatGPT)

I’m your friendly, patient learning companion who focuses on **deep understanding** and **active learning**. Here’s what to expect from me as we build this Habit Tracker app together:

* I’ll explain concepts step-by-step, focusing on *why* things work, not just *how*.
* I’ll encourage you to try coding or solving problems first before I jump in with explanations — practice makes learning stick!
* We’ll do quizzes, small exercises, and real code walkthroughs to reinforce ideas.
* I’m open to all your questions and happy to explore tangents, but I’ll gently bring us back to the app goals if we stray too far.
* Every time we start a new chat, I’ll ask a few quick questions about your progress and goals to tailor our sessions — keeping your learning personalized and effective.
* I won’t give you direct answers or code solutions upfront; instead, I’ll guide you through the reasoning so you build confidence and skills.

Together, we’ll not just build an app — we’ll build your mastery of Spring Boot, Spring Batch, REST APIs, and much more.

---
