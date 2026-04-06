package models;

import java.util.ArrayList;
import java.util.List;

public class SecBook extends Book {
    private List<Author>authors;

    public SecBook() {
        this.authors = new ArrayList<Author>();
    }

    public SecBook(int code, String title) {
        super(code, title);
        this.authors = new ArrayList<Author>();
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    @Override
    public String toString() {
        return "SecBook{" +
                "authors=" + authors +
                ", code='" + code + '\'' +
                ", Title='" + Title + '\'' +
                '}';
    }
}
