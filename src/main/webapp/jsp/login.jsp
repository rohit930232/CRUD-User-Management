<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/login.css">
</head>
<body>

<div class="container">
    <h2>User Login</h2>
    <form action="<%= request.getContextPath() %>/login" method="post">
        
        <label>ID</label>
        <input type="number" name="id" placeholder="Enter ID" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter Password" required>

        <button type="submit">Login</button>

    </form>
    <p>Don’t have an account?</p>
    <a href="<%= request.getContextPath() %>/jsp/register.jsp">
        <button class="register-btn">Register Here</button>
    </a>

</div>

</body>
</html>
