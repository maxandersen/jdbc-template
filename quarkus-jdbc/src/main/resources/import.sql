-- Note: EMPLOYEE table is auto-created by Hibernate based on @Entity annotation
-- No need to manually CREATE TABLE here

-- Stored procedure for demonstrating procedure calls
-- H2 uses CREATE ALIAS for stored procedures instead of standard SQL CREATE PROCEDURE
CREATE ALIAS GET_EMPLOYEE_COUNT AS 'int getEmployeeCount(java.sql.Connection conn) throws java.sql.SQLException { java.sql.Statement stmt = conn.createStatement(); java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM EMPLOYEE"); rs.next(); return rs.getInt(1); }';

-- DUAL table for H2 function calls (Oracle compatibility)
CREATE TABLE DUAL (DUMMY VARCHAR(1));
INSERT INTO DUAL VALUES ('X');
