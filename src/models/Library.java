package models;

import java.util.ArrayList;
import java.util.List;

public class Library implements Reportable{
    private String name;
    private String code;
    List<Book> books;

    public Library() {
        this.books = new ArrayList<Book>();
    }

    public Library(String name, String code) {
        this.name = name;
        this.code = code;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", books = " + (books.isEmpty() ? "Books Is Empty" : books) +
                '}';
    }
}
