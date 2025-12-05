<%@ page import="model.Employee, model.EmployeeDAO" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    Employee emp = EmployeeDAO.getEmployeeById(id);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Delete Employee</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="navigation.jsp" %>
    
    <div class="container">
        <h2>Delete Employee</h2>
        
        <% if (emp != null) { %>
            <p>Are you sure you want to delete employee <strong><%= emp.getName() %></strong>?</p>
            <form action="DeleteEmployeeServlet" method="get">
                <input type="hidden" name="id" value="<%= emp.getEmployeeId() %>">
                <button type="submit" class="btn-danger">Delete</button>
                <a href="deleteEmployees.jsp" class="btn-secondary">Cancel</a>
            </form>
        <% } else { %>
            <p>Employee not found.</p>
            <a href="deleteEmployees.jsp" class="btn-secondary">Back to Employee List</a>
        <% } %>
    </div>
</body>
</html>
