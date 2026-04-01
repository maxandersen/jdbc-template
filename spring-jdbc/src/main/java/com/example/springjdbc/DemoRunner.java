package com.example.springjdbc;

import com.example.springjdbc.dao.EmployeeDao;
import com.example.springjdbc.model.Employee;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * CommandLineRunner that executes all Spring JDBC demos on application startup.
 * Demonstrates each feature of JdbcTemplate with clear console output.
 */
@Component
public class DemoRunner implements CommandLineRunner {

    private final EmployeeDao employeeDao;

    public DemoRunner(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("STARTING SPRING JDBC DEMOS - Based on Baeldung Article");
        System.out.println("=".repeat(60) + "\n");

        // Demo 1: Basic Queries
        demo1BasicQueries();

        // Demo 2: Insert with ? Placeholders
        demo2InsertWithPlaceholders();

        // Demo 3: Named Parameters
        demo3NamedParameters();

        // Demo 4: RowMapper Queries
        demo4RowMapperQueries();

        // Demo 5: Batch Operations
        demo5BatchOperations();

        // Demo 6: SimpleJdbcInsert
        demo6SimpleJdbcInsert();

        // Demo 7: Stored Procedures
        demo7StoredProcedures();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ALL DEMOS COMPLETED SUCCESSFULLY!");
        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Demonstrates queryForObject() with a COUNT query.
     */
    private void demo1BasicQueries() {
        printHeader("1. BASIC QUERIES - queryForObject()");
        System.out.println("Demonstrates: JdbcTemplate.queryForObject() for simple scalar results");
        System.out.println();

        int count = employeeDao.countEmployees();
        System.out.println("Initial employee count: " + count);
        System.out.println();
    }

    /**
     * Demonstrates INSERT using JdbcTemplate.update() with ? placeholders.
     */
    private void demo2InsertWithPlaceholders() {
        printHeader("2. INSERT WITH ? PLACEHOLDERS");
        System.out.println("Demonstrates: JdbcTemplate.update() with positional parameters");
        System.out.println();

        Employee emp1 = new Employee(1, "John", "Doe", "123 Main St");
        Employee emp2 = new Employee(2, "Jane", "Smith", "456 Oak Ave");

        employeeDao.insertEmployee(emp1);
        System.out.println("Inserted: " + emp1);

        employeeDao.insertEmployee(emp2);
        System.out.println("Inserted: " + emp2);

        int count = employeeDao.countEmployees();
        System.out.println("Current employee count: " + count);
        System.out.println();
    }

    /**
     * Demonstrates NamedParameterJdbcTemplate with :paramName syntax.
     */
    private void demo3NamedParameters() {
        printHeader("3. NAMED PARAMETERS");
        System.out.println("Demonstrates: NamedParameterJdbcTemplate with :paramName syntax");
        System.out.println("Benefit: More readable than positional ? placeholders");
        System.out.println();

        Employee emp3 = new Employee(3, "Bob", "Johnson", "789 Pine Rd");
        employeeDao.insertEmployeeWithNamedParams(emp3);
        System.out.println("Inserted with named params: " + emp3);

        int count = employeeDao.countEmployees();
        System.out.println("Current employee count: " + count);
        System.out.println();
    }

    /**
     * Demonstrates RowMapper for converting ResultSet to domain objects.
     */
    private void demo4RowMapperQueries() {
        printHeader("4. ROWMAPPER - Custom Result Mapping");
        System.out.println("Demonstrates: Custom RowMapper for ResultSet to Employee conversion");
        System.out.println();

        // Query by ID
        System.out.println("Finding employee with ID 1:");
        Employee employee = employeeDao.findById(1);
        System.out.println("  Found: " + employee);
        System.out.println();

        // Query all employees
        System.out.println("Finding all employees:");
        List<Employee> allEmployees = employeeDao.findAll();
        allEmployees.forEach(emp -> System.out.println("  " + emp));
        System.out.println();
    }

    /**
     * Demonstrates batch operations using two different approaches.
     */
    private void demo5BatchOperations() {
        printHeader("5. BATCH OPERATIONS - Two Approaches");
        System.out.println("Demonstrates: Efficient bulk inserts using batch operations");
        System.out.println();

        // Approach 1: BatchPreparedStatementSetter
        System.out.println("Approach 1: JdbcTemplate.batchUpdate() with BatchPreparedStatementSetter");
        List<Employee> batch1 = Arrays.asList(
                new Employee(10, "Alice", "Brown", "100 Elm St"),
                new Employee(11, "Charlie", "Davis", "200 Maple Dr"),
                new Employee(12, "Diana", "Evans", "300 Cedar Ln")
        );
        employeeDao.batchInsertWithPreparedStatement(batch1);
        System.out.println("Inserted " + batch1.size() + " employees using BatchPreparedStatementSetter");
        batch1.forEach(emp -> System.out.println("  " + emp));
        System.out.println();

        // Approach 2: Named parameters with SqlParameterSourceUtils
        System.out.println("Approach 2: NamedParameterJdbcTemplate with SqlParameterSourceUtils");
        List<Employee> batch2 = Arrays.asList(
                new Employee(20, "Frank", "Garcia", "400 Birch Ave"),
                new Employee(21, "Grace", "Harris", "500 Spruce St")
        );
        employeeDao.batchInsertWithNamedParams(batch2);
        System.out.println("Inserted " + batch2.size() + " employees using SqlParameterSourceUtils");
        batch2.forEach(emp -> System.out.println("  " + emp));
        System.out.println();

        int count = employeeDao.countEmployees();
        System.out.println("Current employee count: " + count);
        System.out.println();
    }

    /**
     * Demonstrates SimpleJdbcInsert for simplified table inserts.
     */
    private void demo6SimpleJdbcInsert() {
        printHeader("6. SIMPLEJDBCINSERT - Metadata-Driven Inserts");
        System.out.println("Demonstrates: SimpleJdbcInsert auto-generates INSERT from table metadata");
        System.out.println("Benefit: No need to write SQL - inspects table structure automatically");
        System.out.println();

        Employee emp = new Employee(30, "Henry", "Irving", "600 Willow Way");
        int rowsAffected = employeeDao.insertEmployeeWithAutoKey(emp);
        System.out.println("Inserted: " + emp);
        System.out.println("Rows affected: " + rowsAffected);
        System.out.println();
    }

    /**
     * Demonstrates SimpleJdbcCall for executing stored procedures.
     */
    private void demo7StoredProcedures() {
        printHeader("7. STORED PROCEDURES - SimpleJdbcCall");
        System.out.println("Demonstrates: SimpleJdbcCall for executing database stored procedures/functions");
        System.out.println("Note: H2 uses CREATE ALIAS for stored procedures");
        System.out.println();

        int countFromProc = employeeDao.getEmployeeCountFromProc();
        System.out.println("Employee count from stored procedure: " + countFromProc);

        int countFromQuery = employeeDao.countEmployees();
        System.out.println("Employee count from direct query: " + countFromQuery);
        System.out.println("Both methods return the same result: " + (countFromProc == countFromQuery));
        System.out.println();
    }

    /**
     * Prints a formatted section header.
     */
    private void printHeader(String title) {
        System.out.println("=".repeat(60));
        System.out.println(title);
        System.out.println("=".repeat(60));
    }
}
