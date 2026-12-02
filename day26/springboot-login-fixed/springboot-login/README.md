# Spring Boot Login Application

## Requirements
- JDK 17 or later
- Spring Tool Suite (STS) with Spring Tools and Maven support
- MySQL Server

## Import into Spring Tool Suite
1. Extract this ZIP file.
2. In STS, choose **File > Import > Maven > Existing Maven Projects**.
3. Browse to the extracted `springboot-login` folder (the folder containing `pom.xml`).
4. Select the project and click **Finish**.
5. Right-click the project and choose **Maven > Update Project...**; select the project and click **OK**.
6. Wait until dependency downloads and the build finish.
7. Expand `src/main/java`, right-click `LoginApplication.java`, and choose **Run As > Spring Boot App**.
   If that menu item is unavailable, choose **Run As > Java Application**.

## Database
Create a MySQL database named `login_db`, or allow the configured URL to create it if the MySQL user has permission.
The default local connection is username `root` and password `root`. Change the values in
`src/main/resources/application.properties` or set `DB_USERNAME` and `DB_PASSWORD` environment variables.

## Open
After successful startup, open `http://localhost:8080/`.
