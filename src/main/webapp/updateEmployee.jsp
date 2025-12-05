<%@ page import="model.Employee, model.EmployeeDAO" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    Employee emp = EmployeeDAO.getEmployeeById(id);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Update Employee</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <h2>Update Employee</h2>
    <%@ include file="navigation.jsp" %>
    <form action="UpdateEmployeeServlet" method="post">
        <input type="hidden" name="id" value="<%= emp.getEmployeeId() %>">
        <label>Name:</label>
        <input type="text" name="name" value="<%= emp.getName() %>" required><br>
        <label>Email:</label>
        <input type="email" name="email" value="<%= emp.getEmail() %>"><br>
        <label>Phone Number:</label>
        <input type="text" name="phone_number" value="<%= emp.getPhoneNumber() %>"><br>
        <input type="submit" value="Update">
    </form>
</body>
</html>
