package com.example.quarkusjdbc.dao;

import com.example.quarkusjdbc.model.Employee;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.hibernate.StatelessSession;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Employee operations using Hibernate StatelessSession.
 * This demonstrates how to use StatelessSession for JDBC-style database operations
 * in Quarkus, similar to Spring's JdbcTemplate.
 */
@ApplicationScoped
public class EmployeeDao {

    @Inject
    StatelessSession statelessSession;

    /**
     * Count total number of employees using a native SQL query.
     * Demonstrates basic query execution with scalar result.
     *
     * @return the total count of employees
     */
    @Transactional
    public int countEmployees() {
        return ((Number) statelessSession.createNativeQuery("SELECT COUNT(*) FROM EMPLOYEE")
                .getSingleResult()).intValue();
    }

    /**
     * Insert an employee using positional parameters.
     * Demonstrates parameterized query with positional parameter binding (?1, ?2, etc.).
     *
     * @param employee the employee to insert
     * @return the number of rows affected
     */
    @Transactional
    public int insertEmployee(Employee employee) {
        return statelessSession.createNativeQuery(
                "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (?1, ?2, ?3, ?4)")
                .setParameter(1, employee.getId())
                .setParameter(2, employee.getFirstName())
                .setParameter(3, employee.getLastName())
                .setParameter(4, employee.getAddress())
                .executeUpdate();
    }

    /**
     * Insert an employee using named parameters.
     * Demonstrates parameterized query with named parameter binding (:name).
     *
     * @param employee the employee to insert
     * @return the number of rows affected
     */
    @Transactional
    public int insertEmployeeWithNamedParams(Employee employee) {
        return statelessSession.createNativeQuery(
                "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (:id, :firstName, :lastName, :address)")
                .setParameter("id", employee.getId())
                .setParameter("firstName", employee.getFirstName())
                .setParameter("lastName", employee.getLastName())
                .setParameter("address", employee.getAddress())
                .executeUpdate();
    }

    /**
     * Find an employee by ID using doReturningWork for manual ResultSet mapping.
     * Demonstrates low-level JDBC ResultSet manipulation similar to Spring's RowMapper.
     *
     * @param id the employee ID to search for
     * @return the Employee if found, null otherwise
     */
    @Transactional
    public Employee findById(int id) {
        return statelessSession.doReturningWork(connection -> {
            try (var ps = connection.prepareStatement("SELECT id, first_name, last_name, address FROM EMPLOYEE WHERE id = ?")) {
                ps.setInt(1, id);
                try (var rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Employee emp = new Employee();
                        emp.setId(rs.getInt("id"));
                        emp.setFirstName(rs.getString("first_name"));
                        emp.setLastName(rs.getString("last_name"));
                        emp.setAddress(rs.getString("address"));
                        return emp;
                    }
                    return null;
                }
            }
        });
    }

    /**
     * Find all employees using doReturningWork for manual ResultSet mapping.
     * Demonstrates iteration over ResultSet to build a list of objects.
     *
     * @return list of all employees
     */
    @Transactional
    public List<Employee> findAll() {
        return statelessSession.doReturningWork(connection -> {
            List<Employee> employees = new ArrayList<>();
            try (var ps = connection.prepareStatement("SELECT id, first_name, last_name, address FROM EMPLOYEE");
                 var rs = ps.executeQuery()) {
                while (rs.next()) {
                    Employee emp = new Employee();
                    emp.setId(rs.getInt("id"));
                    emp.setFirstName(rs.getString("first_name"));
                    emp.setLastName(rs.getString("last_name"));
                    emp.setAddress(rs.getString("address"));
                    employees.add(emp);
                }
            }
            return employees;
        });
    }

    /**
     * Batch insert employees using JDBC PreparedStatement.addBatch().
     * Demonstrates efficient batch processing using doWork() with raw JDBC batch operations.
     *
     * @param employees list of employees to insert
     */
    @Transactional
    public void batchInsertWithPreparedStatement(List<Employee> employees) {
        statelessSession.doWork(connection -> {
            try (var ps = connection.prepareStatement(
                    "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (?, ?, ?, ?)")) {
                for (Employee emp : employees) {
                    ps.setInt(1, emp.getId());
                    ps.setString(2, emp.getFirstName());
                    ps.setString(3, emp.getLastName());
                    ps.setString(4, emp.getAddress());
                    ps.addBatch();
                }
                ps.executeBatch();
            }
        });
    }

    /**
     * Batch insert employees using named parameters in a loop.
     * Demonstrates batch-style processing using Hibernate's query API.
     *
     * @param employees list of employees to insert
     */
    @Transactional
    public void batchInsertWithNamedParams(List<Employee> employees) {
        for (Employee emp : employees) {
            statelessSession.createNativeQuery(
                    "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (:id, :firstName, :lastName, :address)")
                    .setParameter("id", emp.getId())
                    .setParameter("firstName", emp.getFirstName())
                    .setParameter("lastName", emp.getLastName())
                    .setParameter("address", emp.getAddress())
                    .executeUpdate();
        }
    }

    /**
     * Insert an employee without providing an ID, demonstrating auto-generated keys.
     * Note: This is a simplified version. H2 would normally auto-generate IDs
     * if the table was defined with AUTO_INCREMENT, but our schema uses manual IDs.
     * This method shows the pattern for getting rows affected.
     *
     * @param employee the employee to insert (ID must be set)
     * @return the number of rows affected
     */
    @Transactional
    public int insertEmployeeWithAutoKey(Employee employee) {
        return statelessSession.createNativeQuery(
                "INSERT INTO EMPLOYEE (id, first_name, last_name, address) VALUES (?1, ?2, ?3, ?4)")
                .setParameter(1, employee.getId())
                .setParameter(2, employee.getFirstName())
                .setParameter(3, employee.getLastName())
                .setParameter(4, employee.getAddress())
                .executeUpdate();
    }

    /**
     * Get employee count by calling a stored procedure.
     * Demonstrates calling database functions/procedures using native SQL.
     *
     * @return the count of employees from the stored procedure
     */
    @Transactional
    public int getEmployeeCountFromProc() {
        return ((Number) statelessSession.createNativeQuery("SELECT GET_EMPLOYEE_COUNT() FROM DUAL")
                .getSingleResult()).intValue();
    }
}
