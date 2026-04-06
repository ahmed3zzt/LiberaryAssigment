package models;

import java.util.ArrayList;
import java.util.List;

public class Author extends Person{
    private List<Book> books;

    public Author() {
        this.books = new ArrayList<Book>() ;
    }

    public Author(String name, String code) {
        super(name, code);
        this.books = new ArrayList<Book>();
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Author{" +
                "books=" + (books.isEmpty()?"Book Is Empty" : books) +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                '}';
    }
}
