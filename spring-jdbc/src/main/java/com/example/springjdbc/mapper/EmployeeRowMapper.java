package com.example.springjdbc.mapper;

import com.example.springjdbc.model.Employee;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Custom RowMapper implementation for mapping ResultSet rows to Employee objects.
 *
 * This demonstrates how to implement Spring JDBC's RowMapper interface to
 * convert database rows into domain objects. The mapRow method is called
 * for each row in the ResultSet.
 */
public class EmployeeRowMapper implements RowMapper<Employee> {

    /**
     * Maps a single row from the ResultSet to an Employee object.
     *
     * @param rs the ResultSet to map (pre-positioned at the correct row)
     * @param rowNum the number of the current row
     * @return the Employee object for the current row
     * @throws SQLException if a SQLException is encountered getting column values
     */
    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("id"));
        employee.setFirstName(rs.getString("first_name"));
        employee.setLastName(rs.getString("last_name"));
        employee.setAddress(rs.getString("address"));
        return employee;
    }
}
