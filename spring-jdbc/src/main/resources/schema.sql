-- Employee table matching the entity
CREATE TABLE EMPLOYEE (
    id INT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    address VARCHAR(255)
);

-- Stored procedure for demonstrating SimpleJdbcCall
-- H2 uses CREATE ALIAS for stored procedures instead of standard SQL CREATE PROCEDURE
CREATE ALIAS GET_EMPLOYEE_COUNT AS 'int getEmployeeCount(java.sql.Connection conn) throws java.sql.SQLException { java.sql.Statement stmt = conn.createStatement(); java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM EMPLOYEE"); rs.next(); return rs.getInt(1); }';
