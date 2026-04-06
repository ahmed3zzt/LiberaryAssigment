package models;

import java.util.ArrayList;
import java.util.List;

public class Liberary {
    private String name;
    private String code;
    // TODO  Update This
    List<Book> books;

    public Liberary() {
        this.books = new ArrayList<Book>();
    }

    public Liberary(String name, String code) {
        this.name = name;
        this.code = code;
        this.books = new ArrayList<>();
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
        return "Liberary{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", books = " + (books.isEmpty() ? "Books Is Empty" : books) +
                '}';
    }
}
