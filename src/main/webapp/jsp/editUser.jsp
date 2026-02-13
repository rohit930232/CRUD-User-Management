<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit User Profile</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/editUser.css">
</head>
<body>

<div class="edit-wrapper">
    <div class="form-container">
        <header class="form-header">
            <h2>Edit Profile</h2>
            <p>Update your account information below</p>
        </header>

        <%
            ResultSet rs = (ResultSet)request.getAttribute("rs");
            if(rs != null && rs.next()){
        %>

        <form action="<%=request.getContextPath()%>/updateUser" method="post" class="styled-form">            
            <input type="hidden" name="id" value="<%=rs.getInt("id")%>">           
            <input type="hidden" name="role" value="<%=rs.getString("role")%>">
            <div class="input-group">
                <label>Username</label>
                <input type="text" name="username" value="<%=rs.getString("username")%>" required>
            </div>

            <div class="input-group">
                <label>Full Name</label>
                <input type="text" name="name" value="<%=rs.getString("name")%>" required>
            </div>

            <div class="input-group">
                <label>Email Address</label>
                <input type="email" name="email" value="<%=rs.getString("email")%>" required>
            </div>

            <div class="input-group">
                <label>Address</label>
                <input type="text" name="address" value="<%=rs.getString("address")%>" required>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn-update">Save Changes</button>
                <a href="javascript:history.back()" class="btn-cancel">Cancel</a>
            </div>

        </form>

        <% } else { %>
            <div class="error-box">
                <p>No user data found to edit.</p>
                <a href="javascript:history.back()">Go Back</a>
            </div>
        <% } %>
    </div>
</div>

</body>
</html>