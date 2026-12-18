# Employee Management System

Java 17, Maven WAR, Jakarta Servlet/JSP, MySQL, and Jenkins-to-Tomcat deployment starter.

## Requirements
- JDK 17
- Maven 3.8+
- Apache Tomcat 10.1+
- MySQL 8+

## Build
```bash
mvn clean package
```

The WAR is generated under `target/`. Configure the database and application environment variables before deployment. See the project configuration and Jenkins pipeline for deployment details.
