package com.example.springjdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 *
 * This application demonstrates Spring JDBC JdbcTemplate features including:
 * - Basic queries with ? placeholders
 * - Named parameters with :paramName syntax
 * - Custom RowMapper for result set mapping
 * - Batch operations (two approaches)
 * - SimpleJdbcInsert with auto-generated keys
 * - Stored procedure calls with SimpleJdbcCall
 *
 * Run with: mvn spring-boot:run
 * Or: java -jar target/spring-jdbc-1.0-SNAPSHOT.jar
 */
@SpringBootApplication
public class SpringJdbcApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringJdbcApplication.class, args);
    }
}
