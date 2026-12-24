# Customer Account Service

A Java 8 and Spring Boot 2.6.15 REST service for creating customer accounts and retrieving customer/account information. It uses Spring Web, Spring Data JPA, Bean Validation, and an in-memory H2 database.

## Prerequisites

- JDK 8
- Apache Maven 3.9.x

Check the installed versions:

```powershell
java -version
mvn -version
```

Maven must report that it is running with Java 8. If needed, set `JAVA_HOME` and add `%JAVA_HOME%\bin` to `Path`. Set `MAVEN_HOME` and add `%MAVEN_HOME%\bin` to `Path` if Maven is not already on `Path`.

## Run the application

From the project root, run:

```powershell
mvn spring-boot:run
```

The service starts at `http://localhost:8080`. Stop it with `Ctrl+C`.

## API

### Create a customer account

`POST http://localhost:8080/api/v1/account`

Set `Content-Type: application/json` and send:

```json
{
  "customerName": "Test",
  "customerMobile": "09081234567",
  "customerEmail": "test12345@gmail.com",
  "address1": "test",
  "address2": "test",
  "accountType": "S"
}
```

`accountType` must be `S` (Savings) or `C` (Checking). A successful request returns `201 Created` and the generated customer number. Invalid input, such as a missing email, returns `400 Bad Request`.

### Inquire about a customer

`GET http://localhost:8080/api/v1/account/{customerNumber}`

Replace `{customerNumber}` with the number returned by account creation. Following the exam specification, an existing customer returns `302 Found`, and a customer that does not exist returns `401 Unauthorized`.

## H2 database console

While the application is running, open `http://localhost:8080/h2-console` and connect with:

```text
JDBC URL: jdbc:h2:mem:accountdb;DB_CLOSE_DELAY=-1
User Name: sa
Password:
```

The database is in memory. Its data is cleared when the application stops. New accounts start with an available balance of zero.

## Run tests

```powershell
mvn test
```
