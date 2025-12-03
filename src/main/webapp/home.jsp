<%@ page import="model.Student" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Book" %>
<%@ page import="DAO.BookDao" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Student student = (Student) session.getAttribute("student");
    if (student == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Book> books = BookDao.getBorrowedBook(student.getId());
%>

<html>
<head>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <link rel="stylesheet" href="homeStyle.css">
    <title>Library Management | Home</title>
</head>

<body>
<div class="header">
    <div id="logo"><i class="fa-solid fa-book"> | </i>SmartLibrary</div>

    <div id="search">
        <input type="text" id="searchInput" name="search" placeholder="Search Books..."/>
        <i class="fa-solid fa-magnifying-glass"></i>
    </div>

    <div class="left-header">
        <div class="welcome"><i class="fa-solid fa-user"></i>
            <span><%= student.getName() %></span>
        </div>
        <a href="showBooks"> | Show Books | </a>
        <a href="logout">
            <button class="logout"><i class="fa-solid fa-arrow-right-from-bracket" style="margin: 0 5px"></i>Logout
            </button>
        </a>
    </div>
</div>

<div class="book-container">
    <table>
        <tr class="main-row">
            <td>ID</td>
            <td>Title</td>
            <td>Author</td>
            <td>Borrowing Date</td>
            <td>Action</td>
        </tr>

        <% for (Book book : books) { %>
        <tr class="book-row">
            <td><%= book.getId() %>
            </td>
            <td><%= book.getTitle() %>
            </td>
            <td><%= book.getAuthor() %>
            </td>
            <td><%= book.getBorroweDate() %>
            </td>

            <td class="action">
                <div class="action-button">

                    <a href="viewBook?bookId=<%= book.getId() %>">
                        <button><i class="fa-brands fa-readme"></i> View</button>
                    </a>

                    <form action="returnBook" method="post">
                        <input type="hidden" name="bookId" value="<%= book.getId() %>"/>
                        <button type="submit">Return Book</button>
                    </form>

                </div>
            </td>
        </tr>
        <% } %>

    </table>
</div>
<script>
    const searchInput = document.getElementById('searchInput');
    searchInput.addEventListener('keyup', function () {
        const filter = searchInput.value.toLowerCase();
        const rows = document.querySelectorAll('.book-row');
        rows.forEach(row => {
            const title = row.cells[1].textContent.toLowerCase();
            row.style.display = title.includes(filter) ? '' : 'none';
        });
    });
</script>

</body>
</html>
