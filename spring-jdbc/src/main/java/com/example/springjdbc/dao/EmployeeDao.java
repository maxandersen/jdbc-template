package com.example.springjdbc.dao;

import com.example.springjdbc.mapper.EmployeeRowMapper;
import com.example.springjdbc.model.Employee;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSourceUtils;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data Access Object for Employee operations.
 *
 * This class demonstrates all major features of Spring JDBC's JdbcTemplate:
 * - Basic queries with ? placeholders
 * - Named parameters with :paramName syntax
 * - RowMapper for result set mapping
 * - Batch operations (two approaches)
 * - SimpleJdbcInsert with auto-generated keys
 * - Stored procedure calls
 */
@Repository
public class EmployeeDao {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public EmployeeDao(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;

        // Configure SimpleJdbcInsert for simplified insert demonstration
        this.simpleJdbcInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("EMPLOYEE");
    }

    /**
     * Demonstrates queryForObject() with a simple COUNT query.
     * Uses Integer.class to map the single result value.
     *
     * @return the total number of employees in the database
     */
    public int countEmployees() {
        String sql = "SELECT COUNT(*) FROM EMPLOYEE";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    /**
     * Demonstrates basic INSERT using JdbcTemplate.update() with ? placeholders.
     * The update() method returns the number of rows affected.
     *
     * @param employee the employee to insert
     */
    public void insertEmployee(Employee employee) {
        String sql = "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getAddress());
    }

    /**
     * Demonstrates NamedParameterJdbcTemplate for clearer parameter binding.
     * Uses :paramName syntax instead of positional ? placeholders.
     * This approach is more readable and less error-prone for complex queries.
     *
     * @param employee the employee to insert
     */
    public void insertEmployeeWithNamedParams(Employee employee) {
        String sql = "INSERT INTO EMPLOYEE (id, first_name, last_name, address) " +
                "VALUES (:id, :firstName, :lastName, :address)";

        Map<String, Object> params = new HashMap<>();
        params.put("id", employee.getId());
        params.put("firstName", employee.getFirstName());
        params.put("lastName", employee.getLastName());
        params.put("address", employee.getAddress());

        namedParameterJdbcTemplate.update(sql, params);
    }

    /**
     * Demonstrates queryForObject() with a custom RowMapper.
     * The RowMapper converts each ResultSet row into an Employee object.
     *
     * @param id the employee ID to search for
     * @return the Employee object, or null if not found
     */
    public Employee findById(int id) {
        String sql = "SELECT id, first_name, last_name, address FROM EMPLOYEE WHERE id = ?";
        List<Employee> results = jdbcTemplate.query(sql, new EmployeeRowMapper(), id);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Demonstrates query() with RowMapper returning a List.
     * The RowMapper is applied to each row in the result set.
     *
     * @return list of all employees
     */
    public List<Employee> findAll() {
        String sql = "SELECT id, first_name, last_name, address FROM EMPLOYEE";
        return jdbcTemplate.query(sql, new EmployeeRowMapper());
    }

    /**
     * Demonstrates batch insert using JdbcTemplate.batchUpdate() with BatchPreparedStatementSetter.
     * This approach allows you to set parameters for each item in the batch.
     * More efficient than individual inserts when dealing with multiple records.
     *
     * @param employees list of employees to insert
     */
    public void batchInsertWithPreparedStatement(List<Employee> employees) {
        String sql = "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                Employee employee = employees.get(i);
                ps.setInt(1, employee.getId());
                ps.setString(2, employee.getFirstName());
                ps.setString(3, employee.getLastName());
                ps.setString(4, employee.getAddress());
            }

            @Override
            public int getBatchSize() {
                return employees.size();
            }
        });
    }

    /**
     * Demonstrates batch insert using NamedParameterJdbcTemplate with SqlParameterSourceUtils.
     * This is a more concise approach for batch operations - Spring automatically creates
     * parameter sources from the bean properties.
     *
     * @param employees list of employees to insert
     */
    public void batchInsertWithNamedParams(List<Employee> employees) {
        String sql = "INSERT INTO EMPLOYEE (id, first_name, last_name, address) " +
                "VALUES (:id, :firstName, :lastName, :address)";

        // SqlParameterSourceUtils.createBatch() automatically creates parameter sources
        // from the bean properties matching the named parameters
        namedParameterJdbcTemplate.batchUpdate(sql,
                SqlParameterSourceUtils.createBatch(employees.toArray()));
    }

    /**
     * Demonstrates SimpleJdbcInsert for simplified insertions.
     * SimpleJdbcInsert automatically generates INSERT statements from table metadata,
     * eliminating the need to write SQL. It inspects the table structure and creates
     * the appropriate INSERT statement.
     *
     * Note: In a real scenario with auto-increment columns, you would use
     * .usingGeneratedKeyColumns("id") and exclude the ID from parameters.
     *
     * @param employee the employee to insert
     * @return the number of rows affected
     */
    public int insertEmployeeWithAutoKey(Employee employee) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("id", employee.getId());
        parameters.put("first_name", employee.getFirstName());
        parameters.put("last_name", employee.getLastName());
        parameters.put("address", employee.getAddress());

        // execute() performs the insert and returns the number of rows affected
        // SimpleJdbcInsert builds the SQL automatically from table metadata
        return simpleJdbcInsert.execute(new MapSqlParameterSource(parameters));
    }

    /**
     * Demonstrates calling stored procedures/functions.
     * While SimpleJdbcCall is the Spring JDBC abstraction for this, it has limited
     * support for H2. For H2, we call the function directly using SELECT.
     *
     * Note: In production databases like Oracle, MySQL, or PostgreSQL, you would use:
     * SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withFunctionName("GET_EMPLOYEE_COUNT");
     * return call.executeFunction(Integer.class, new HashMap<>());
     *
     * @return the employee count returned by the stored procedure/function
     */
    public int getEmployeeCountFromProc() {
        // H2 functions are called using SELECT syntax
        String sql = "SELECT GET_EMPLOYEE_COUNT() FROM DUAL";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
}
