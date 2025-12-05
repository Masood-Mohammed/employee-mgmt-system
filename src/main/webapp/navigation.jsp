<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/navbar.css">
</head>
<body>

<div class="navbar">
    <div class="brand">Employee Management System</div>
    <ul>
    
        <li><a href="home.jsp">Home</a></li>
        <li><a href="addEmployee.jsp">Add Employee</a></li>
        <li><a href="viewEmployee.jsp">View Employees</a></li>
        <li><a href="updateEmployees.jsp">Update Employee</a></li>
        <li><a href="deleteEmployees.jsp">Delete Employee</a></li>
        
    </ul>
    
    <form action="LogoutServlet" method="get">
        <button type="submit" class="logout-btn">Logout</button>
    </form>
    
</div>
<c:if test="${not empty sessionScope.username}">
                <h1>Welcome, ${sessionScope.username} </h1>
    </c:if>
</body>
</html>
