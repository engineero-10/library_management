<%@ page import="model.Book" %>
<%@ page import="java.util.List" %>
<%@ page import="DAO.BookDao" %>
<%@ page import="model.Admin" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Admin admin = (Admin) session.getAttribute("admin");
    List<Book> books = BookDao.getAllBooks();
    if (admin == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<head>
    <title>Admin Home</title>
    <link rel="stylesheet" href="allBooks.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <div class="header">
        <h1><i class="fa-solid fa-user"></i> <span><%= ((model.Admin) session.getAttribute("admin")).getName() %></span>
        </h1>
        <div class="user-actions">
            <a href="borrowedBook" style="margin: 10px;font-family: cursive;">
                <i class="fa-solid fa-eye" style="margin: 0 5px"></i>Show Student
            </a>
            <a href="logout">
                <button class="logout">
                    <i class="fa-solid fa-arrow-right-from-bracket" style="margin: 0 5px"></i>Logout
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
        <a href="addBook.jsp">
            <button class="home"><i class="fa-solid fa-plus" style="margin: 0 5px"></i>Add Book</button>
        </a>
    </div>

    <% if (books.isEmpty()) { %>
    <div class="empty">
        <i class="fas fa-clipboard-list empty-state-icon"></i>
        <h1>Library Is Empty Now, Please Add Books.</h1>
    </div>
    <% return;
    }%>
    <div class="books-container">
        <%for (Book book : books) { %>
        <div class="book-card <%= book.isAvailable()? "bookAvail":"bookNotAvail" %>">
            <div class="book-header">
                <p>ID : <span><%= book.getId() %></span></p>
                <p class="status <%= book.isAvailable()? "available":"not-available" %>">
                    <%= book.isAvailable() ? "Available" : "Not Available" %>
                </p>
            </div>
            <p class="title">Title : <span><%= book.getTitle() %></span></p>
            <p class="auth">Author : <span><%= book.getAuthor() %></span></p>
            <div class="actions">
                <a href="viewBook?bookId=<%= book.getId() %>">
                    <button><i class="fa-brands fa-readme"></i> View</button>
                </a>
                <a class="edit" href="editBook?bookId=<%= book.getId() %>">
                    <button><i class="fa-regular fa-pen-to-square"></i> Edit</button>
                </a>
                <form action="deleteBook" method="get" onsubmit="return confirmDelete()">
                    <input type="hidden" name="bookId" value="<%= book.getId() %>"/>
                    <button type="submit"><i class="fa-solid fa-delete-left"></i> Delete</button>
                </form>
            </div>
        </div>
        <% }%>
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

            card.style.display = (statusMatch && searchMatch) ? 'block' : 'none';
        });
    }

    searchInput.addEventListener('input', filterBooks);
    statusFilter.addEventListener('change', filterBooks);

    function confirmDelete() {
        return confirm("Are you sure you want to delete this book?");
    }
</script>
</body>
</html>
