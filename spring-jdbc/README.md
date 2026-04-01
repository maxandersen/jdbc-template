# Spring JDBC Demo Project

A comprehensive demonstration of Spring JDBC's `JdbcTemplate` features based on the Baeldung article "Guide to JdbcTemplate". This project showcases all major Spring JDBC capabilities in a runnable Spring Boot application.

## Features Demonstrated

1. **Basic Queries** - `queryForObject()` with simple scalar results
2. **Insert with ? Placeholders** - `JdbcTemplate.update()` with positional parameters
3. **Named Parameters** - `NamedParameterJdbcTemplate` with `:paramName` syntax
4. **RowMapper** - Custom `ResultSet` to domain object mapping
5. **Batch Operations** - Two approaches:
   - `BatchPreparedStatementSetter`
   - `SqlParameterSourceUtils.createBatch()`
6. **SimpleJdbcInsert** - Metadata-driven INSERT statement generation
7. **Stored Procedures** - Calling database functions

## Technology Stack

- **Java 17+**
- **Spring Boot 3.2.4**
- **H2 Database** (in-memory)
- **Maven** for build management

## Project Structure

```
spring-jdbc/
├── pom.xml
└── src/main/
    ├── java/com/example/springjdbc/
    │   ├── SpringJdbcApplication.java    # Main application
    │   ├── DemoRunner.java                # CommandLineRunner orchestrating demos
    │   ├── model/
    │   │   └── Employee.java              # Entity class
    │   ├── dao/
    │   │   └── EmployeeDao.java           # All JDBC operations
    │   └── mapper/
    │       └── EmployeeRowMapper.java     # Custom ResultSet mapper
    └── resources/
        ├── application.properties          # H2 configuration
        └── schema.sql                      # Database schema + stored procedure
```

## Building and Running

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Build

```bash
mvn clean package
```

### Run

```bash
mvn spring-boot:run
```

Or run the JAR directly:

```bash
java -jar target/spring-jdbc-1.0-SNAPSHOT.jar
```

## Expected Output

The application will execute all demos sequentially and print results to the console:

```
============================================================
STARTING SPRING JDBC DEMOS - Based on Baeldung Article
============================================================

============================================================
1. BASIC QUERIES - queryForObject()
============================================================
Demonstrates: JdbcTemplate.queryForObject() for simple scalar results

Initial employee count: 0

============================================================
2. INSERT WITH ? PLACEHOLDERS
============================================================
...
============================================================
ALL DEMOS COMPLETED SUCCESSFULLY!
============================================================
```

## Key Components

### EmployeeDao

The core of the demo, implementing all Spring JDBC features:

- **countEmployees()** - Basic query with scalar result
- **insertEmployee()** - Insert with positional parameters
- **insertEmployeeWithNamedParams()** - Named parameter syntax
- **findById() / findAll()** - RowMapper usage
- **batchInsertWithPreparedStatement()** - Batch operations approach 1
- **batchInsertWithNamedParams()** - Batch operations approach 2
- **insertEmployeeWithAutoKey()** - SimpleJdbcInsert demonstration
- **getEmployeeCountFromProc()** - Stored procedure call

### EmployeeRowMapper

Custom implementation of `RowMapper<Employee>` showing how to map database rows to domain objects.

### DemoRunner

`CommandLineRunner` that executes all demos on startup with clear console output showing what each feature does.

## Database

The project uses H2 in-memory database, configured to:
- Run in memory (`jdbc:h2:mem:testdb`)
- Auto-execute `schema.sql` on startup
- Enable H2 console at `http://localhost:8080/h2-console` (optional)

## Learning Resources

This project implements examples from the Baeldung article:
- [Guide to JdbcTemplate](https://www.baeldung.com/spring-jdbc-jdbctemplate)

## Notes

- The project uses **extensive inline comments** explaining each Spring JDBC feature
- Designed for educational purposes to understand Spring JDBC capabilities
- All demos execute successfully without manual intervention
- Each section prints clear output showing the operation and results
