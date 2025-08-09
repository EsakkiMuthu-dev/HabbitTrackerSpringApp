# Habit Tracker - Spring Boot + Spring Batch Learning Project

## 📌 Project Idea
The Habit Tracker app is a learning project to practice **Spring Boot** and **Spring Batch**.  
It helps track daily habits, apply penalties when habits are missed, and notify users if they miss habits for multiple days.

**Core features (planned):**
1. **Habit Tracking** – Users can define daily habits to follow.
2. **Penalty System** – If a habit is missed, a penalty is recorded.
3. **Notification System** – If a habit is missed for 2+ days in a row, the app sends a notification (using Spring Batch jobs).
4. **Reports & Analytics** – Summary of habits followed/missed.
5. **Extensibility** – Can later add gamification or rewards.

---

## 🛠 Current Progress
As of now:
- Created a **new Spring Boot project**.
- Added dependencies in `pom.xml`:
    - `spring-boot-starter-data-jpa`
    - `spring-boot-starter-web`
    - `com.h2database:h2`
    - `org.projectlombok:lombok`
- Configured **application.properties** for:
    - H2 in-memory database
    - Automatic table creation/update
    - H2 console access
- Created a sample `HelloController` REST endpoint (`/hello`) for testing.

---

## 📂 Current Code Structure
```
habitTracker/
 ├── src/main/java/com/code/habittracker
 │    ├── controller/
 │    │     └── HelloController.java  // Sample REST endpoint
 │    └── HabitTrackerApplication.java // Main Spring Boot class
 ├── src/main/resources/
 │    ├── application.properties      // DB & JPA config
 │    └── static/ (future use)
 └── pom.xml                          // Maven dependencies
```

---

## 🚀 Next Steps
1. **Create Entity classes**:
    - `Habit` (name, description, frequency, penalty, etc.)
    - `User` (name, email, habits, etc.)
    - `HabitLog` (date, habit status, penalty applied)
2. **Set up JPA repositories** for database access.
3. **Build REST APIs** to:
    - Add/Edit/Delete habits
    - Log daily habit status
4. **Integrate Spring Batch** for:
    - Checking missed habits daily
    - Sending notifications
5. Add unit tests.

---

## 🧪 How to Run
1. Clone the repo.
2. Open in your IDE (IntelliJ/Eclipse/VS Code with Java support).
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Test API:
    - Visit `http://localhost:8080/hello`
    - Open H2 Console at `http://localhost:8080/h2-console`  
      (Use JDBC URL: `jdbc:h2:mem:testdb`, username: `demo`, password: `demo`)

---

