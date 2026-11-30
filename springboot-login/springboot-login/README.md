# Spring Boot Registration and Login

Spring Boot 4.1.1, Spring Security, Spring Data JPA, MySQL, Thymeleaf, HTML and CSS.

## Requirements
- JDK 17 or later
- Maven 3.6.3 or later (or an IDE with Maven support)
- MySQL 8 or later, running on port 3306
- Internet access for the first build (to download libraries)

## Run
1. Start MySQL.
2. Set your MySQL username and password in `src/main/resources/application.properties`.
   Replace `root` after the colon, or set `DB_USERNAME` / `DB_PASSWORD` environment variables.
3. In the project folder (the one with `pom.xml`), run: `mvn spring-boot:run`
   (In IntelliJ/Eclipse: import as a Maven project and run `LoginApplication`.)
4. Open http://localhost:8080

The `login_db` database and `users` table are created automatically.
Your MySQL user needs permission to create them; otherwise run `database.sql` first.

## Pages
| URL        | Purpose                    | Access    |
|------------|----------------------------|-----------|
| /register  | Create an account          | Public    |
| /login     | Log in with email/password | Public    |
| /dashboard | Welcome page, logout       | Logged in |

## Structure
    src/main/java/com/example/login
      LoginApplication.java   start point
      config/                 security rules, password encoder
      controller/             page requests
      dto/                    registration form and validation
      model/                  User entity
      repository/             database queries
      service/                registration and login logic
    src/main/resources
      templates/              HTML pages
      static/css/             stylesheet
      application.properties  settings

## How it works
- Register: the form is validated, the password is hashed with BCrypt, and the user is saved.
- Login: Spring Security handles `POST /login`, loads the user by email and checks the hash.
- Logout: `POST /logout` ends the session. CSRF protection stays enabled.

## Test checklist
- [ ] `/dashboard` while logged out redirects to the login page
- [ ] Registration with valid details shows a success message
- [ ] Registering the same email again shows an error
- [ ] Different passwords in the two password fields show an error
- [ ] A wrong password shows "Invalid email or password"
- [ ] A correct login opens the dashboard; Logout returns to login

## Common errors
- `Access denied for user`: wrong MySQL username or password.
- `Communications link failure`: MySQL is not running, or the port differs.
- `Port 8080 was already in use`: change `server.port`.
