<%@ page import="model.Admin" %>
<%@ page import="model.Book" %>
<%@ page import="model.BorrowedBook" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: moa92
  Date: 12/3/2025
  Time: 1:07 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Admin admin = (Admin) session.getAttribute("admin");
    List<BorrowedBook> books = (List<BorrowedBook>) request.getAttribute("borrowedBook");
%>
<html>
<head>
    <title>Borrowed Book</title>
    <link rel="stylesheet" href="borrowedBook.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
</head>
<body>
<div class="container">
    <div class="header">
        <h1><i class="fa-solid fa-user"></i> <span><%=admin.getName()%></span></h1>
        <div class="user-actions">
            <a class="home" href="adminHome.jsp" style="text-decoration: none;">
                <button class="home"><i class="fa-solid fa-house" style="margin: 0 5px"></i>Home</button>
            </a>
            <a href="logout" style="text-decoration: none;">
                <button class="logout"><i class="fa-solid fa-arrow-right-from-bracket" style="margin: 0 5px"></i>Logout
                </button>
            </a>
        </div>
    </div>
    <div class="book-container">
        <table>
            <tr class="main-row">
                <td>Std.ID</td>
                <td>Name</td>
                <td>Email</td>
                <td>Book.ID</td>
                <td>Title</td>
                <td>Borrowing Date</td>
            </tr>

            <% for (BorrowedBook book : books) { %>
            <tr class="book-row">
                <td><%= book.getStudentId()%>
                </td>
                <td><%= book.getStudentName() %>
                </td>
                <td><%= book.getStudentEmail() %>
                </td>
                <td><%= book.getBookId() %>
                </td>
                <td><%= book.getBookTitle() %>
                </td>
                <td><%= book.getBorrowDate() %>
                </td>

            </tr>
            <% } %>

        </table>
    </div>
</body>
</html>
