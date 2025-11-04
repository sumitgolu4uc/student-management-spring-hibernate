## Online Student Management System (Spring + Hibernate)

Mini Project (PBLJ) demonstrating:
- Dependency Injection with Spring (Java-based config)
- Hibernate ORM for CRUD
- Spring Transaction Management for payments/refunds
- Integration of Spring + Hibernate

### Tech Stack
- Java 17, Maven
- Spring Context, Spring ORM, Spring TX
- Hibernate 5
- HikariCP
- H2 (file database) with `hbm2ddl=update`

### Project Structure
- `src/main/java/com/pblj/sms/config/AppConfig.java` — Spring config (DataSource, SessionFactory, TxManager)
- `src/main/java/com/pblj/sms/model/*` — Entities: `Student`, `Course`, `Enrollment`, `Payment`
- `src/main/java/com/pblj/sms/dao/*` — DAO interfaces
- `src/main/java/com/pblj/sms/dao/impl/*` — DAO implementations (Hibernate SessionFactory)
- `src/main/java/com/pblj/sms/service/*` — Services with `@Transactional`
- `src/main/java/com/pblj/sms/MainApplication.java` — Console UI
- `src/main/resources/application.properties` — DB & Hibernate settings

### Run Locally
1. Build:
   ```bash
   mvn clean package
   ```
2. Run console app:
   ```bash
   java -cp target/online-student-management-1.0.0.jar;target/lib/* com.pblj.sms.MainApplication
   ```
   - On Linux/macOS, replace `;` with `:` in the classpath.

3. Run web app (Spring Boot):
   ```bash
   mvn spring-boot:run -Dspring-boot.run.main-class=com.pblj.sms.WebApplication
   ```
   - Then open `http://localhost:8080` in your browser.

The app uses an H2 file DB at `./data/smsdb` so data persists across runs.

### Features in Console
- List/Add/Update/Delete Students
- List/Add Courses
- Enroll Student to Course
- Pay Course Fee (transactional)
- Refund Payment (transactional)
- View Payment History for an Enrollment

### Notes
- Default seed data is auto-inserted if tables are empty (one student and two courses) when the app starts.
- Change DB to MySQL by updating `application.properties` and driver/dialect if needed.


