package com.example.quarkusjdbc.dao;

import com.example.quarkusjdbc.model.Employee;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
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
}
