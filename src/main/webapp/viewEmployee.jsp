<%@ page import="model.Employee, model.EmployeeDAO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

<%
    List<Employee> employeeList = EmployeeDAO.getAllEmployees();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Employees</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <%@ include file="navigation.jsp" %>

    <div class="container">
        <h2>Employee List</h2>

        <div class="table-container">
            <table class="table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Position</th>
                        <th>Department</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Employee emp : employeeList) { %>
                        <tr>
                            <td><%= emp.getEmployeeId() %></td>
                            <td><%= emp.getName() %></td>
                            <td><%= emp.getEmail() %></td>
                            <td><%= emp.getPhoneNumber() %></td>
                            <td><%= emp.getPosition() %></td>
                            <td><%= emp.getDepartmentId() %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>
