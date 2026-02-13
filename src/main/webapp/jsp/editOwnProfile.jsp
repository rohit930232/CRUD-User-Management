<%@ page import="java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
<head>
<title>Edit Profile</title>
<link rel="stylesheet"
href="<%= request.getContextPath() %>/css/editUser.css">
</head>
<body>

<div class="container">

<h2>Edit Profile</h2>

<%
ResultSet rs =
(ResultSet) request.getAttribute("userData");

if(rs != null && rs.next()){
%>

<form action="<%= request.getContextPath() %>/updateOwnProfile"
method="post">

<input type="hidden" name="id"
value="<%= rs.getInt("id") %>">

<label>Username</label>
<input type="text" name="username"
value="<%= rs.getString("username") %>" required>

<label>Name</label>
<input type="text" name="name"
value="<%= rs.getString("name") %>" required>

<label>Email</label>
<input type="email" name="email"
value="<%= rs.getString("email") %>" required>

<label>Address</label>
<input type="text" name="address"
value="<%= rs.getString("address") %>" required>

<button type="submit">
Update Profile
</button>

</form>

<% } %>

</div>

</body>
</html>
