package controller;

import model.Employee;
import model.EmployeeDAO;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Retrieve form parameters
        String name = request.getParameter("name");
        String dateOfBirth = request.getParameter("date_of_birth");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phone_number");
        String address = request.getParameter("address");
        String hireDate = request.getParameter("hire_date");
        int departmentId = Integer.parseInt(request.getParameter("department_id"));
        String position = request.getParameter("position");

        // Create Employee object
        Employee emp = new Employee();
        emp.setName(name);
        emp.setDateOfBirth(dateOfBirth);
        emp.setGender(gender);
        emp.setEmail(email);
        emp.setPhoneNumber(phoneNumber);
        emp.setAddress(address);
        emp.setHireDate(hireDate);
        emp.setDepartmentId(departmentId);
        emp.setPosition(position);


        try {
            // Add employee to database
            EmployeeDAO.addEmployee(emp);

            // Redirect with success message
            response.sendRedirect("addEmployee.jsp?message=Employee added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
            // Redirect with error message
            response.sendRedirect("addEmployee.jsp?message=Error adding employee!");
        }
    }
}
