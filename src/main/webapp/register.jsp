<%--
  Created by IntelliJ IDEA.
  User: moa92
  Date: 11/30/2025
  Time: 10:24 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Register </title>
    <link rel="stylesheet" href="register.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

</head>
<body>
<div class="auth-container">
    <h1 class="auth-title">Register Page</h1>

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

    <form action="authChecker" method="post" class="form-container">
        <div class="form-group">
            <label for="name">Name</label><input type="text" class="form-control" required id="name" name="name"
                                                 placeholder="Enter your Fname , Lname">
        </div>
        <div class="form-group">
            <label for="email">Email</label><input type="email" class="form-control" required id="email" name="email"
                                                   placeholder="Enter your email">
        </div>
        <div class="form-group">
            <label for="username">Username</label><input type="text" class="form-control" required id="username"
                                                         name="username" placeholder="Enter username">
        </div>
        <div class="form-group">
            <label for="password">Password</label><input type="password" class="form-control" required id="password"
                                                         name="password" placeholder="Enter password">
        </div>
        <div class="btn-group">
            <button type="submit" class="btn-submit">Submit</button>
            <a class="to-login" href="login.jsp"><i class="fa-regular fa-user"></i> Have account</a>
        </div>
        <%--        use this to define from login or register in authController--%>
        <input type="hidden" name="action" value="register"/>
    </form>
</div>

</body>
</html>
