# MyBatis Dynamic Verify JDK 8

This project validates `mybatis-dynamic` v0.1.1 compatibility with **JDK 8** and **Spring Boot 2.7.x**.

## Environment

- Java: 1.8
- Spring Boot: 2.7.18
- mybatis-dynamic: 0.1.1
- H2 Database (In-Memory)

## Verification

Run tests:

```bash
mvn clean test
```

Expected result: `BUILD SUCCESS` with Auto DDL enabled.
