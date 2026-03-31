package com.example.quarkusjdbc.dao;

import com.example.quarkusjdbc.model.Employee;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.hibernate.StatelessSession;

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
}
