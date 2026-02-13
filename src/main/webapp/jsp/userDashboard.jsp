<%@page import="java.sql.ResultSet"%>
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/userDashboard.css">
</head>
<body>

<div class="main-container">
    <div class="profile-wrapper">
        <header class="profile-header">
            <h2>User Dashboard</h2>
            <p>Welcome back to your personal profile</p>
        </header>

        <%
            ResultSet rs = (ResultSet)request.getAttribute("user");
            if(rs != null && rs.next()){
        %>

        <div class="user-card">
            <div class="avatar-section">
                <div class="avatar-circle">
                    <%= rs.getString("name").substring(0, 1).toUpperCase() %>
                </div>
                <h3><%= rs.getString("name") %></h3>
                <span class="role-tag"><%= rs.getString("role") %></span>
            </div>

            <div class="info-grid">
                <div class="info-item">
                    <label>Username</label>
                    <p><%= rs.getString("username") %></p>
                </div>
                <div class="info-item">
                    <label>Email Address</label>
                    <p><%= rs.getString("email") %></p>
                </div>
                <div class="info-item">
                    <label>Physical Address</label>
                    <p><%= rs.getString("address") %></p>
                </div>
            </div>

            <div class="action-footer">
                <a class="btn btn-edit"  href="<%=request.getContextPath()%>/editUser?id=<%=rs.getInt("id")%>"> Edit Profile</a>
                <a class="btn btn-delete"  href="<%=request.getContextPath()%>/deleteUser?id=<%=rs.getInt("id")%>" onclick="return confirm('Are you sure you want to delete your account?')"> Delete Account</a>
                <a class="btn btn-logout"  href="<%=request.getContextPath()%>/logout"> Logout</a>
            </div>
        </div>

        <% 
            } else { 
        %>
            <div class="error-container">
                <p>Profile data could not be loaded. Please login again.</p>
                <a href="login.jsp" class="btn btn-logout">Go to Login</a>
            </div>
        <% } %>
    </div>
</div>

</body>
</html>