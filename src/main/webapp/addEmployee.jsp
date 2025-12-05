<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page pageEncoding="UTF-8" %>
<%@ page import="java.util.*, javax.servlet.http.*" %>

<%
    String message = request.getParameter("message");
%>

<!DOCTYPE html>
<html lang="en">
<head>


    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Employee</title>
    <link rel="stylesheet" href="css/style.css">
    <script>
        function validateForm() {
            var name = document.getElementById("name").value;
            var email = document.getElementById("email").value;
            var phone = document.getElementById("phone_number").value;
            
            if (name.trim() === "" || email.trim() === "" || phone.trim() === "") {
                alert("Please fill out all required fields.");
                return false;
            }
            return true;
        }
    </script>
</head>
<body>
    <%@ include file="navigation.jsp" %>

    <div class="container">
        <h2>Add Employee</h2>

        <% if (message != null) { %>
            <p style="color:green;"><%= message %></p>
        <% } %>

        <form action="AddEmployeeServlet" method="post" onsubmit="return validateForm();">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="date_of_birth">Date of Birth:</label>
            <input type="date" id="date_of_birth" name="date_of_birth" required>

            <label for="gender">Gender:</label>
            <select id="gender" name="gender">
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="phone_number">Phone Number:</label>
            <input type="text" id="phone_number" name="phone_number" required>

            <label for="address">Address:</label>
            <textarea id="address" name="address"></textarea>

            <label for="hire_date">Hire Date:</label>
            <input type="date" id="hire_date" name="hire_date" required>

            <label for="department_id">Department ID:</label>
            <input type="number" id="department_id" name="department_id" required>

            <label for="position">Position:</label>
            <input type="text" id="position" name="position" required>

            <button type="submit">Add Employee</button>
        </form>
    </div>
</body>
</html>
