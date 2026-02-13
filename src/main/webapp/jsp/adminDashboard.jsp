<%@ page import="java.sql.*" %>
<%@ page session="true" %>

<%
ResultSet users =(ResultSet)request.getAttribute("users");
ResultSet admin =(ResultSet)request.getAttribute("admin");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/adminDashboard.css">

</head>
<body>
<div class="dashboard-container">
<div class="db-header">
<h1>Admin Dashboard</h1>
</div>

<h2 class="section-title">User List</h2>
<table class="styled-table">
<tr>
<th>ID</th>
<th>Username</th>
<th>Name</th>
<th>Email</th>
<th>Role</th>
<th>Action</th>
</tr>

<%
if(users!=null){
while(users.next()){
%>

<tr>
<td><%=users.getInt("id")%></td>
<td><%=users.getString("username")%></td>
<td><%=users.getString("name")%></td>
<td><%=users.getString("email")%></td>
<td>
<span class="badge-role">
<%=users.getString("role")%>
</span>
</td>
<td>

<a class="action-btn delete-btn"
href="<%=request.getContextPath()%>/deleteUser?id=<%=users.getInt("id")%>">Delete</a>
</td>
</tr>

<%
}}
%>

</table>
<h2 class="section-title">My Profile</h2>

<%
if(admin!=null && admin.next()){
%>

<div class="profile-card-ui">
<div class="detail-row">
<div class="label">Username :</div>
<div class="value">
<%=admin.getString("username")%>
</div>
</div>

<div class="detail-row">
<div class="label">Name :</div>
<div class="value">
<%=admin.getString("name")%>
</div>
</div>

<div class="detail-row">
<div class="label">Email :</div>
<div class="value">
<%=admin.getString("email")%>
</div>
</div>

<div class="profile-actions">
<a class="action-btn edit-btn" href="<%=request.getContextPath()%>/editUser?id=<%=admin.getInt("id")%>"> Edit Profile</a>
<a class="action-btn delete-btn" href="<%=request.getContextPath()%>/deleteUser?id=<%=admin.getInt("id")%>">Delete Account</a>
<a class="action-btn logout-btn" href="<%=request.getContextPath()%>/logout">Logout</a>
</div>
</div>

<%
}else{
%>

<p class="error-msg">Admin profile not found.</p>

<%
}
%>

</div>
</body>
</html>
