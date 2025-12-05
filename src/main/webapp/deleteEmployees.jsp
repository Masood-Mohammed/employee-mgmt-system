<%@ page import="model.Employee, model.EmployeeDAO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

<%
    String message = request.getParameter("message");
    List<Employee> employeeList = EmployeeDAO.getAllEmployees();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Delete Employees</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <%@ include file="navigation.jsp" %>

    <div class="container">
        <h2>Delete Employees</h2>
        
        <% if (message != null) { %>
            <p class="message"><%= message %></p>
        <% } %>

        <table class="table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Position</th>
                    <th>Action</th>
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
                        <td>
                            <a href="deleteEmployee.jsp?id=<%= emp.getEmployeeId() %>" class="btn-danger">Delete</a>
                        </td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>

</body>
</html>
