package model;

public class Book {
    int id;
    String title;
    String description;
    String author;
    String borroweDate;
    boolean available;

    public Book(int id, String title, String description, String author, String borrowDate, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borroweDate = borrowDate;
        this.available = available;
        this.description = description;
    }

    public Book(int id, String title, String author, String description, String borroweDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.description = description;
        this.borroweDate = borroweDate;
    }

    public Book(int id, String title, String author, String description, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.description = description;
        this.available = available;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBorroweDate() {
        return borroweDate;
    }

    public void setBorroweDate(String borroweDate) {
        this.borroweDate = borroweDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
