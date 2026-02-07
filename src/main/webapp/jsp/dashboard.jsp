<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>

<%
    String name = (String) session.getAttribute("name");
    Integer id  = (Integer) session.getAttribute("id");
    String email = (String) session.getAttribute("email");
    String address = (String) session.getAttribute("address");

    if(name == null){
        response.sendRedirect("../login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Page</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/dashboard.css">
</head>
<body>

<div class="dashboard">

    <h2>Welcome, <%= name %></h2>

    <div class="card">
        <p><b>ID:</b> <%= id %></p>
        <p><b>Name:</b> <%= name %></p>
        <p><b>Email:</b> <%= email %></p>
        <p><b>Address:</b> <%= address %></p>
    </div>

    <div class="btn-group">

        <a href="<%=request.getContextPath()%>/EditServlet?id=<%=id%>">
            <button class="edit-btn">Edit</button>
        </a>

        
        <a href="<%= request.getContextPath() %>/DeleteServlet?id=<%= id %>">
            <button class="delete-btn">Delete</button>
        </a>

    </div>

</div>

</body>
</html>
