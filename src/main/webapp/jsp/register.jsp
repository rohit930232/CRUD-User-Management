<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/register.css">
</head>
<body>

<div class="container">

    <h2>Create Account</h2>

    <form action="<%= request.getContextPath() %>/Register" method="post">
        <label>User Id</label>
        <input type="number" name="id" placeholder="Enter  User id" required>
        
        <label>User Name</label>
        <input type="text" name="name" placeholder="Enter User Name" required>

        <label>Email</label>
        <input type="email" name="email" placeholder="Enter Email" required>

        <label>Password</label>
        <input type="password" placeholder="Enter Password" required name="password">
        
          <label>Address</label>
        <input type="text" placeholder="Enter address" required name="address">

        <button type="submit">Register</button>
    </form>
    <p>Already have an account?</p>
    <a href="<%= request.getContextPath() %>/jsp/login.jsp">
        <button class="login-btn">Login Here</button>
    </a>

</div>

</body>
</html>
