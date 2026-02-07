<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    Integer id =(Integer) session.getAttribute("id");
    String name =(String) session.getAttribute("name");
    String email =(String) session.getAttribute("email");
    String address =(String) session.getAttribute("address");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/edit.css">
</head>
<body>

<div class="container">
    <h2>Edit User</h2>
    <form action="<%= request.getContextPath() %>/EditServlet" method="post">
        <input type="hidden" name="id" value="<%= id %>">
        
        <label>Name</label>
        <input type="text" name="name" value="<%= name %>">
        
        <label>Email</label>
        <input type="email" name="email" value="<%= email %>">
        
         <label>Email</label>
        <input type="text" name="address" value="<%= address %>">

        <button type="submit">Update</button>
    </form>
</div>
</body>
</html>
