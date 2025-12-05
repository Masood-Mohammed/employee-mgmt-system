package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Employee;
import model.EmployeeDAO;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Employee emp = new Employee();
        emp.setEmployeeId(id);
        emp.setName(request.getParameter("name"));
        emp.setEmail(request.getParameter("email"));
        emp.setPhoneNumber(request.getParameter("phone_number"));

        try {
            EmployeeDAO.updateEmployee(emp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("viewEmployee.jsp");
    }
}
