# Spring MVC Learning

Hands-on projects from my **Spring MVC** learning, built step by step: setting up the `DispatcherServlet` with Java configuration, writing controllers, sending data to JSP views, binding form data to objects, and saving data to MySQL with Hibernate (JPA).

Each folder is a separate Maven web project that demonstrates one stage of the learning.

> Part of my Java full stack journey: [Java-Fundamentals](https://github.com/premkumarshaw04/Java-Fundamentals) → [Spring-core](https://github.com/premkumarshaw04/Spring-core) → **Spring MVC** → Spring Boot (next).

## Tools and Technologies

| Area | Tools |
|------|-------|
| Language | Java 21 |
| Framework | Spring MVC (`spring-webmvc` 7.1.0) |
| Web | Jakarta Servlet API 6.1.0, JSP, EL (Expression Language) |
| Server | Apache Tomcat 10.1 |
| Build | Maven (WAR packaging) |
| Persistence | Hibernate 5.6.15 (JPA), MySQL, MySQL Connector/J 9.3.0 |
| IDE | Eclipse IDE for Enterprise Java (WTP, m2e) |
| Version control | Git, GitHub |

## Projects

| Project | What it demonstrates |
|---------|----------------------|
| `jsp-to-controller` | Sending form data from a JSP page to a controller and binding it to an object with `@ModelAttribute` |
| `employee-management` | Sending data from a controller to a JSP page using `Model`, `ModelMap`, and `ModelAndView` |
| `employee-project` | A full flow: form page → controller → Hibernate/JPA → MySQL, with a result page |

### jsp-to-controller

- `user.jsp` has a form (first name, last name, email, phone, age) that posts to `/show`.
- `MyController` receives it with `@PostMapping("/show")` and `@ModelAttribute User`, so Spring fills the `User` object from the form fields.
- The request is handled and the app returns `result.jsp`.
- The older approach with `HttpServletRequest.getParameter()` is kept in comments to compare with data binding.

### employee-management

- `EmployeeController` handles `GET /employee`, creates an `Employee` object, and passes it to `employee.jsp`.
- `employee.jsp` reads the data with EL: `${employee.name}` and `${employee.salary}`.
- Three ways to pass data to a view are written in the controller: `Model`, `ModelMap`, and `ModelAndView` (the last one is active, the other two are commented).

### employee-project

- `GET /form` shows `form.jsp` (name, department, salary).
- `POST /employee` reads the fields, builds an `Employee` entity, and saves it with `EntityManager.persist()` inside a transaction.
- `MyConfig` creates the `EntityManagerFactory` as a `@Bean`, and `EmployeeController` receives it through constructor injection.
- `persistence.xml` connects to the `emp_db` MySQL database, and Hibernate creates or updates the table automatically (`hbm2ddl.auto=update`).
- `result.jsp` shows "Record Inserted Successfully".

## Concepts Covered

- Spring MVC request flow with `DispatcherServlet`
- Java-based configuration with `AbstractAnnotationConfigDispatcherServletInitializer` (no `web.xml` mapping needed)
- `@Configuration` and `@ComponentScan`
- `@Controller`, `@GetMapping`, `@PostMapping`
- Passing data to views: `Model`, `ModelMap`, `ModelAndView`
- Reading form data with `HttpServletRequest` and with `@ModelAttribute` data binding
- JSP views and EL
- `@Bean` and constructor injection inside a web application
- Hibernate / JPA basics: `@Entity`, `@Id`, `@GeneratedValue`, `EntityManager`, transactions
- Maven WAR project and running on Tomcat from Eclipse

## Project Structure

```text
spring-mvc-learning/
├── jsp-to-controller/
│   └── src/main/
│       ├── java/in/newton/      (AppConfig, WebInitializer, MyController, User)
│       └── webapp/              (user.jsp, result.jsp, ...)
├── employee-management/
│   └── src/main/
│       ├── java/in/newton/      (MyConfig, WebInitializer, EmployeeController, Employee)
│       └── webapp/              (employee.jsp, ...)
└── employee-project/
    └── src/main/
        ├── java/in/newton/      (MyConfig, WebInitializer, EmployeeController, Employee)
        ├── resources/META-INF/  (persistence.xml)
        └── webapp/              (form.jsp, result.jsp, employee.jsp, ...)
```

## How to Run

**Requirements:** JDK 21 or higher (the `employee-management` `pom.xml` is set to Java 25, so change `maven.compiler.source` and `maven.compiler.target` to your JDK version if needed), Maven, Apache Tomcat 10.1, Eclipse IDE for Enterprise Java.

1. Clone the repository
   ```bash
   git clone https://github.com/premkumarshaw04/spring-mvc-learning.git
   ```
2. In Eclipse, choose **File → Import → Existing Maven Projects** and select a project folder.
3. Right-click the project → **Run As → Run on Server** and choose Tomcat 10.1.
4. Open the URLs in your browser (the context path is usually the project name):

| Project | URL |
|---------|-----|
| `jsp-to-controller` | `http://localhost:8080/jsp-to-controller/user.jsp` |
| `employee-management` | `http://localhost:8080/employee-management/employee` |
| `employee-project` | `http://localhost:8080/employee-project/form` |

**For `employee-project`:** install MySQL and create the database first:

```sql
CREATE DATABASE emp_db;
```

Then open `src/main/resources/META-INF/persistence.xml` and replace `your_password` with your own MySQL password. Do not commit your real password.

## Roadmap

- [x] Java fundamentals ([Java-Fundamentals](https://github.com/premkumarshaw04/Java-Fundamentals))
- [x] Spring Core ([Spring-core](https://github.com/premkumarshaw04/Spring-core))
- [x] Spring MVC basics
- [ ] Spring Boot
- [ ] REST APIs
- [ ] Spring Data JPA
- [ ] React and a full stack project

## Author

**Prem Kumar Shaw**
GitHub: [@premkumarshaw04](https://github.com/premkumarshaw04)
