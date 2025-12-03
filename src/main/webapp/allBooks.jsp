<%@ page import="model.Book" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Student" %><%--
  Created by IntelliJ IDEA.
  User: moa92
  Date: 12/2/2025
  Time: 3:46 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("allBooks");
    Student student = (Student) session.getAttribute("student");
%>
<html>
<head>
    <title>All Books</title>
    <link rel="stylesheet" href="allBooks.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <div class="header">
        <h1><i class="fa-solid fa-user"></i> <span><%=student.getName()%></span></h1>
        <div class="user-actions">
            <a href="logout">
                <button class="logout"><i class="fa-solid fa-arrow-right-from-bracket" style="margin: 0 5px"></i>Logout
                </button>
            </a>
        </div>
    </div>
    <div class="filter-bar">
        <input type="text" id="searchInput" class="search-input" placeholder="Search Book...">
        <select class="status-filter" id="statusFilter">
            <option value="all">All Books</option>
            <option value="avail">Available</option>
            <option value="not-avail">Not Available</option>
        </select>
        <a href="home.jsp">
            <button class="home"><i class="fa-solid fa-house" style="margin: 0 5px"></i>Home</button>
        </a>
    </div>
    <% if (books.isEmpty()) {%>
    <div class="empty">
        <i class="fas fa-clipboard-list empty-state-icon"></i>
        <h1>Library Is Empty Now See You Later👋.</h1>
    </div>
    <% return;
    }%>
    <div class="books-container">
        <%
            for (Book book : books) {
        %>
        <div class="book-card <%=book.isAvailable()? "bookAvail":"bookNotAvail"%>">
            <div class="book-header">
                <p>ID : <span><%=book.getId()%></span></p>
                <p class="status <%=book.isAvailable()? "available":"not-available"%>"><%= book.isAvailable() ? "Available" : "Not Available"%>
                </p>
            </div>
            <p class="title">Title : <span><%=book.getTitle()%></span></p>
            <p class="auth">Author : <span><%=book.getAuthor()%></span></p>
            <div class="actions">
                <a href="viewBook?bookId=<%= book.getId() %>">
                    <button><i class="fa-brands fa-readme"></i> View</button>
                </a>
                <form action="borrowBook" method="post">
                    <input type="hidden" name="bookId" value="<%= book.getId() %>"/>
                    <button type="submit" <%= book.isAvailable() ? "" : "disabled" %>>
                        Borrow
                    </button>
                </form>
            </div>
        </div>
        <%}%>
    </div>
</div>
<script>
    const searchInput = document.getElementById('searchInput');
    const statusFilter = document.getElementById('statusFilter');
    const bookCards = document.querySelectorAll('.book-card');

    function filterBooks() {
        const searchText = searchInput.value.toLowerCase();
        const status = statusFilter.value;

        bookCards.forEach(card => {
            const title = card.querySelector('.title span').textContent.toLowerCase();
            const isAvailable = card.classList.contains('bookAvail');

            const statusMatch =
                status === 'all' ||
                (status === 'avail' && isAvailable) ||
                (status === 'not-avail' && !isAvailable);

            const searchMatch = title.includes(searchText);

            if (statusMatch && searchMatch) {
                card.style.display = 'block';
            } else {
                card.style.display = 'none';
            }
        });
    }

    searchInput.addEventListener('input', filterBooks);
    statusFilter.addEventListener('change', filterBooks);
</script>

</body>
</html>
