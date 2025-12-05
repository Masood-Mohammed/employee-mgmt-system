<%@ page import="javax.servlet.http.Cookie" %>
<%
    HttpSession session1 = request.getSession(false);
    String username = (String) session1.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.html");
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
<link rel="stylesheet" href="css/style.css">
    <title>Home</title>
</head>
<body>
    <%@ include file="navigation.jsp" %>
    <center>
    <h1>Employee Management System</h1>
    <p>This is a Sample project Created to display, edit and Delete Employee Data</p>
    </center>
</body>
</html>
