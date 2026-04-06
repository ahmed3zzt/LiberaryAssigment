package models;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    private String studentNumber;
    private List<Book>  borrowBooks;

    public Student() {
    this.borrowBooks = new ArrayList<Book>();
    }

    public Student(String studentNumber, List<Book> borrowBooks) {
        this.studentNumber = studentNumber;
        this.borrowBooks = borrowBooks;
    }

    public Student(String name, String code, String studentNumber, List<Book> borrowBooks) {
        super(name, code);
        this.studentNumber = studentNumber;
        this.borrowBooks = borrowBooks;
    }

    public Student(String name, String code) {
        super(name, code);
        this.borrowBooks = new ArrayList<Book>();
    }
    public void borrowBook(Book book){
        if (!book.getBooked()){
            book.setBooked(true);
            this.borrowBooks.add(book);
        }else {
            System.out.println("This Book Is Already Booked");
        }
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public List<Book> getBorrowBooks() {
        return borrowBooks;
    }

    public void setBorrowBooks(List<Book> borrowBooks) {
        this.borrowBooks = borrowBooks;
    }

    @Override
    public String toString() {
        return "Student{" +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                "studentNumber='" + studentNumber + '\'' +
                ", borrowBooks=" + borrowBooks +
                '}';
    }
}
