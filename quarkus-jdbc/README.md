# Quarkus JDBC Demo

A comprehensive demonstration of using Hibernate `StatelessSession` in Quarkus for JDBC-style database operations, replicating the capabilities of Spring's `JdbcTemplate`.

## Overview

This project showcases how to perform raw SQL operations in Quarkus without using JPA entities, making it ideal for scenarios where you need:
- Direct SQL control
- Legacy database integration
- Performance-critical operations
- JDBC-style development patterns

## Features Demonstrated

1. **Basic Queries** - Simple COUNT queries with scalar results
2. **Positional Parameters** - INSERT operations using `?1, ?2, ?3` syntax
3. **Named Parameters** - INSERT operations using `:name, :firstName` syntax
4. **Query Operations** - SELECT with manual ResultSet mapping using `doReturningWork()`
5. **Batch Insert (JDBC)** - Efficient batch processing with `PreparedStatement.addBatch()`
6. **Batch Insert (Hibernate)** - Batch processing using native queries in a loop
7. **Auto-Generated Keys** - Pattern for handling auto-generated primary keys
8. **Stored Procedures** - Calling database functions and stored procedures

## Technology Stack

- **Quarkus** 3.15.1
- **Hibernate ORM** (StatelessSession)
- **H2 Database** (in-memory)
- **Java** 17
- **Maven** 3.x

## Project Structure

```
quarkus-jdbc/
├── src/main/java/com/example/quarkusjdbc/
│   ├── dao/
│   │   └── EmployeeDao.java          # Data access layer with all operations
│   ├── model/
│   │   └── Employee.java             # Plain POJO (no JPA annotations)
│   ├── DemoRunner.java               # Main demo application
│   └── QuarkusJdbcApplication.java   # Application entry point
└── src/main/resources/
    ├── application.properties        # Database configuration
    └── import.sql                    # Schema and test data
```

## Building and Running

### Build the Project

```bash
mvn clean package -DskipTests
```

### Run the Demo

```bash
mvn quarkus:dev
```

Or run the packaged JAR:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

### Expected Output

The application will execute 8 demos sequentially, showing:
- Initial database state
- Insert operations with different parameter styles
- Query operations (findById, findAll)
- Batch insert operations
- Stored procedure calls
- Final employee count

## Spring JDBC vs StatelessSession Comparison

| Feature | Spring JdbcTemplate | Quarkus StatelessSession |
|---------|-------------------|-------------------------|
| **Basic Queries** | `jdbcTemplate.queryForObject()` | `statelessSession.createNativeQuery().getSingleResult()` |
| **Positional Params** | `?` (1-indexed) | `?1, ?2, ?3` (1-indexed) |
| **Named Params** | `:name` with `NamedParameterJdbcTemplate` | `:name` with `setParameter("name", value)` |
| **ResultSet Mapping** | `RowMapper<T>` interface | `doReturningWork()` with lambda |
| **Batch Operations** | `batchUpdate()` | `doWork()` with `addBatch()` |
| **Stored Procedures** | `SimpleJdbcCall` | Native query with function call syntax |
| **Transaction Management** | `@Transactional` (Spring) | `@Transactional` (Jakarta) |
| **Connection Access** | `DataSource` + callbacks | `doWork()` / `doReturningWork()` |

## Key Differences

### 1. Parameter Binding
- **Spring**: Uses `?` for positional (1-indexed in JDBC, but template uses 0-indexed in some contexts)
- **Quarkus**: Uses `?1, ?2, ?3` for explicit positional binding

### 2. ResultSet Mapping
- **Spring**: Implements `RowMapper<T>` interface
- **Quarkus**: Uses `doReturningWork()` with Connection callback

### 3. Batch Operations
- **Spring**: `jdbcTemplate.batchUpdate(sql, batchArgs)`
- **Quarkus**: `statelessSession.doWork(conn -> { ... addBatch() ... })`

### 4. Named Parameters
- **Spring**: Requires separate `NamedParameterJdbcTemplate`
- **Quarkus**: Built-in support in `createNativeQuery()`

## Notes

- This demo uses H2's in-memory database with automatic schema creation
- The `StatelessSession` is stateless (no first-level cache or dirty checking)
- All transaction annotations use Jakarta EE `@Transactional`
- Stored procedures in H2 use `CREATE ALIAS` syntax (H2-specific)

## Further Reading

- [Quarkus Hibernate ORM Guide](https://quarkus.io/guides/hibernate-orm)
- [Hibernate StatelessSession Documentation](https://docs.jboss.org/hibernate/orm/current/javadocs/org/hibernate/StatelessSession.html)
- [Spring JdbcTemplate Documentation](https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html)

## License

This is a demonstration project. Feel free to use it as a reference for your own projects.
