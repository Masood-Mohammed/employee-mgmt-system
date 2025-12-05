package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/EmployeeDB";
    private static final String USER = "root";
    private static final String PASSWORD = "Jntuk@ucev21";

    // Get Database Connection
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Ensure the driver is loaded
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found!", e);
        }
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        conn.setAutoCommit(true);  // Ensure auto-commit is enabled
        return conn;
    }

    // Add Employee
    public static void addEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO Employee (name, date_of_birth, gender, email, phone_number, address, hire_date, department_id, position) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Print debug information
            System.out.println("Adding Employee: " + emp.getName() + ", " + emp.getEmail());

            stmt.setString(1, emp.getName());
            stmt.setString(2, emp.getDateOfBirth());
            stmt.setString(3, emp.getGender());
            stmt.setString(4, emp.getEmail());
            stmt.setString(5, emp.getPhoneNumber());
            stmt.setString(6, emp.getAddress());
            stmt.setString(7, emp.getHireDate());
            stmt.setInt(8, emp.getDepartmentId());
            stmt.setString(9, emp.getPosition());

            int rowsAffected = stmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted."); // Debugging output
        }
    }


    // Get All Employees
    public static List<Employee> getAllEmployees() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM Employee";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getInt("employee_id"));
                emp.setName(rs.getString("name"));
                emp.setDateOfBirth(rs.getString("date_of_birth"));
                emp.setGender(rs.getString("gender"));
                emp.setEmail(rs.getString("email"));
                emp.setPhoneNumber(rs.getString("phone_number"));
                emp.setAddress(rs.getString("address"));
                emp.setHireDate(rs.getString("hire_date"));
                emp.setDepartmentId(rs.getInt("department_id"));
                emp.setPosition(rs.getString("position"));
                list.add(emp);
            }
        }
        return list;
    }
    public static boolean isValidDepartment(int departmentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Department WHERE department_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, departmentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // Return true if department exists
                }
            }
        }
        return false;
    }

    // Get Employee by ID
    public static Employee getEmployeeById(int id) throws SQLException {
        Employee emp = null;
        String sql = "SELECT * FROM Employee WHERE employee_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    emp = new Employee();
                    emp.setEmployeeId(rs.getInt("employee_id"));
                    emp.setName(rs.getString("name"));
                    emp.setDateOfBirth(rs.getString("date_of_birth"));
                    emp.setGender(rs.getString("gender"));
                    emp.setEmail(rs.getString("email"));
                    emp.setPhoneNumber(rs.getString("phone_number"));
                    emp.setAddress(rs.getString("address"));
                    emp.setHireDate(rs.getString("hire_date"));
                    emp.setDepartmentId(rs.getInt("department_id"));
                    emp.setPosition(rs.getString("position"));
                }
            }
        }
        return emp;
    }

    // Update Employee
    public static void updateEmployee(Employee emp) throws SQLException {
        String sql = "UPDATE Employee SET name=?, email=?, phone_number=?, address=?, position=? WHERE employee_id=?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false); // Temporarily disable auto-commit for transaction
            stmt.setString(1, emp.getName());
            stmt.setString(2, emp.getEmail());
            stmt.setString(3, emp.getPhoneNumber());
            stmt.setString(4, emp.getAddress());
            stmt.setString(5, emp.getPosition());
            stmt.setInt(6, emp.getEmployeeId());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                conn.commit(); // Commit transaction only if update was successful
                System.out.println(rowsAffected + " employee(s) updated.");
            } else {
                conn.rollback(); // Rollback if no rows were affected
                System.out.println("No employee found with ID: " + emp.getEmployeeId());
            }
        }
    }

    // Delete Employee
    public static void deleteEmployee(int employeeId) throws SQLException {
        String sql = "DELETE FROM Employee WHERE employee_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false); // Disable auto-commit for transaction safety
            stmt.setInt(1, employeeId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                conn.commit(); // Commit only if delete was successful
                System.out.println(rowsAffected + " employee(s) deleted.");
            } else {
                conn.rollback(); // Rollback if no rows were deleted
                System.out.println("No employee found with ID: " + employeeId);
            }
        }
    }
    
}
