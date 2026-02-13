<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>User Registration</title>

<link rel="stylesheet"
href="<%= request.getContextPath() %>/css/register.css">

</head>
<body>

<div class="container">

<h2>Create Account</h2>

<%
String error=(String)request.getAttribute("error");
if(error!=null){
%>

<p class="error-msg"><%= error %></p>

<% } %>

<%
String msg=(String)request.getAttribute("msg");
if(msg!=null){
%>
<p class="success-msg"><%= msg %></p>

<% } %>

<form action="<%= request.getContextPath() %>/Register" method="post">

<label>Username</label>
<input type="text" name="username" placeholder="Enter Username" required>

<label>Full Name</label>
<input type="text" name="name" placeholder="Enter Full Name" required>

<label>Email Address</label>
<input type="email" name="email" placeholder="Enter Email Address" required>

<label>Password</label>
<input type="password" name="password" placeholder="Enter Password" required>

<label>Address</label>
<input type="text" name="address" placeholder="Enter Address" required>

<label>Role</label>
<select name="role" required>
<option value="USER">USER</option>
<option value="ADMIN">ADMIN</option>
</select>

<button type="submit">Register</button>
</form>
<p class="login-text">Already have an account?</p>

<form action="<%= request.getContextPath() %>/jsp/login.jsp">
<button type="submit" class="login-btn">Login Here</button>
</form>

</div>

</body>
</html>
