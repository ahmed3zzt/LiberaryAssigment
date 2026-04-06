package models;

public abstract class  Book implements Comparable<Book>,Reportable{
    protected int code;
    protected String title;
    protected Boolean isBooked;


    public Book() {
    }

    public Book(int code, String title) {
        this.code = code;
        this.title = title;
        this.isBooked = false;
    }

    public Boolean getBooked() {
        return isBooked;
    }

    public void setBooked(Boolean booked) {
        isBooked = booked;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "code='" + code + '\'' +
                ", Title='" + title + '\'' +
                '}';
    }

    @Override
    public int compareTo(Book o) {
        return Integer.compare(this.code,o.code);
    }
}
