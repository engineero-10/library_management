<%@ page import="model.Book" %>
<%@ page import="model.Admin" %>
<%@ page import="model.Student" %><%--
  Created by IntelliJ IDEA.
  User: moa92
  Date: 12/1/2025
  Time: 11:55 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Admin admin = (Admin) session.getAttribute("admin");
    Student student = (Student) session.getAttribute("student");
    Book viewBook = (Book) request.getAttribute("viewBook");
%>
<html>
<head>
    <title>View Book</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <link rel="stylesheet" href="viewBook.css">
</head>
<body>
<div id="container">
    <h1>Book Info</h1>
    <div class="content">
        <h2>ID : <span><%=viewBook.getId()%></span></h2>
        <h2>Title : <span><%=viewBook.getTitle()%></span></h2>
        <h2>Author : <span><%=viewBook.getAuthor()%></span></h2>
        <h2>Description : <span><%=viewBook.getDescription() == null ? "" : viewBook.getDescription()%></span></h2>
        <h2>Available : <span><%=viewBook.isAvailable() ? "available" : "Not available"%></span></h2>
    </div>
    <div class="action">
        <a href="<%=student==null? "adminHome.jsp":"home.jsp"%>">
            <button class="home"><i class="fa-solid fa-house" style="margin: 0 5px"></i>Home</button>
        </a>
        <a href="logout">
            <button class="logout"><i class="fa-solid fa-arrow-right-from-bracket" style="margin: 0 5px"></i>Logout
            </button>
        </a>
    </div>
</div>
</body>
</html>
