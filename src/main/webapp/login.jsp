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
    <title>Login</title>
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

    <%--    link style of css with page --%>
    <link rel="stylesheet" type="text/css" href="login.css">
</head>
<body>
<div class="auth-container">
    <h1 class="auth-title">Login Page</h1>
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
    <form class="auth-form" action="authChecker" method="post">
        <div class="form-group">
            <label for="uname">Username:</label>
            <input type="text" class="form-control" name="username" id="uname" required
                   placeholder="Enter your username">
        </div>

        <div class="form-group">
            <label for="pass">Password:</label>
            <input type="password" class="form-control" name="password" id="pass" required
                   placeholder="Enter your password">
        </div>

        <div class="type" style="display: flex;
    align-items: center;
    justify-content: space-evenly;">
            <div class="radio-group">
                <input type="radio" id="a" name="type" value="admin"/>
                <label for="a">Admin</label>
            </div>
            <div class="radio-group">
                <input type="radio" id="s" name="type" value="student" checked="checked"/>
                <label for="s">Student</label>
            </div>
        </div>
        <div class="button-group">
            <button type="submit" class="btn btn-primary">
                <i class="fas fa-sign-in-alt"></i> Login
            </button>
            <a href="register.jsp" class="btn btn-outline">
                <i class="fas fa-user-plus"></i>Register
            </a>
        </div>
        <input type="hidden" name="action" value="login">
    </form>
</div>
</body>
</html>
