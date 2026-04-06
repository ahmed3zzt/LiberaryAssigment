package models;


public class LitBook extends Book {
    private Author author;
    private Category category;

    public LitBook() {
    }

    public LitBook(Author author, Category category) {
        this.author = author;
        this.category = category;
    }

    public LitBook(int code, String title, Author author, Category category) {
        super(code, title);
        this.author = author;
        this.category = category;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "LitBook{" +
                "author=" + author +
                ", category= " +"{\n"  +
                "CategoryName: " +category.getName()+"\n"+
                "CategoryCode: " +category.getCode()+"\n"+
                "CategoryDesc: " +category.getDescription()+"\n"+
                "}\n"+
                '}';
    }
}

