<%@ page import="model.Book" %><%--
  Created by IntelliJ IDEA.
  User: moa92
  Date: 12/2/2025
  Time: 7:30 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Book</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <link rel="stylesheet" href="addBook.css">
</head>
<body>
<%
    Book book = (Book) request.getAttribute("editBook");
%>
<div class="container">
    <h1><i class="fa-solid fa-book" style="margin: 0 5px"></i> Add Book</h1>
    <%
        String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null) {
    %>
    <div class="error-message">
        <i class="fa-solid fa-circle-exclamation"></i> <%= errorMessage %>
    </div>
    <%
        }
    %>
    <form action="editBook" method="post">
        <div class="form-group">
            <label for="title">Title :</label>
            <input type="text" id="title" name="title" value="<%=book.getTitle()%>" required>
        </div>
        <div class="form-group">
            <label for="author">Author :</label>
            <input type="text" id="author" name="author" value="<%=book.getAuthor()%>" required>
        </div>
        <div class="form-group">
            <label for="description">Description : </label>
            <textarea id="description" name="description" required><%=book.getDescription()%></textarea>
        </div>
        <div class="btn-group">
            <a href="adminHome.jsp">
                <button type="button" class="home"><i class="fa-solid fa-house" style="margin: 0 5px"></i>Home</button>
            </a>
            <button type="submit" class="btn-submit"><i class="fa-solid fa-check" style="margin: 0 5px"></i>Update
            </button>
        </div>
    </form>
</div>
</body>
</html>
