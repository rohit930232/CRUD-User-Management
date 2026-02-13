<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>User Login</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/login.css">

</head>
<body>

<div class="container">
<h2>Login Account</h2>

<%
String error=(String)request.getAttribute("error");
if(error!=null){
%>

<p class="error-msg"><%= error %></p>

<% } %>

<form action="<%= request.getContextPath() %>/login" method="post">
<label>Username</label>
<input type="text" name="username" placeholder="Enter Username" required>

<label>Password</label>
<input type="password" name="password" placeholder="Enter Password" required>

<label>Role</label>

<select name="role" required>
<option value="USER">USER</option>
<option value="ADMIN">ADMIN</option>
</select>

<button type="submit">Login</button>
</form>

<p class="register-text">Don’t have an account?</p>

<form action="<%= request.getContextPath() %>/jsp/register.jsp">
<button type="submit" class="register-btn">Register Here</button>
</form>

</div>

</body>
</html>
