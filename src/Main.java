import models.*;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("========== 1. Categories ==========");
        Category cat1 = new Category("Fiction", "CAT01", "Fictional stories and novels");
        Category cat2 = new Category("History", "CAT02", "Historical books");
        System.out.println(cat1.generateReport());
        System.out.println(cat2.generateReport());

        System.out.println("\n========== 2. Authors ==========");
        Author author1 = new Author("Ahmed Ali", "A01");
        Author author2 = new Author("Sara Mohamed", "A02");
        Author author3 = new Author("Omar Hassan", "A03");
        System.out.println(author1.generateReport());
        System.out.println(author2.generateReport());

        System.out.println("\n========== 3. Literature Books (LitBook) ==========");
        LitBook litBook1 = new LitBook(101, "The Great Novel", author1, cat1);
        author1.getBooks().add(litBook1);

        LitBook litBook2 = new LitBook(103, "Ancient Tales", author2, cat2);
        author2.getBooks().add(litBook2);

        System.out.println(litBook1.generateReport());
        System.out.println(litBook2.generateReport());

        System.out.println("\n========== 4. Scientific Books (SecBook) ==========");
        SecBook secBook1 = new SecBook(102, "Introduction to Physics");
        secBook1.getAuthors().add(author1);
        secBook1.getAuthors().add(author2);
        author1.getBooks().add(secBook1);
        author2.getBooks().add(secBook1);

        SecBook secBook2 = new SecBook(104, "Advanced Mathematics");
        secBook2.getAuthors().add(author3);
        author3.getBooks().add(secBook2);

        System.out.println(secBook1.generateReport());
        System.out.println(secBook2.generateReport());

        System.out.println("\n========== 5. Library ==========");
        Library library = new Library("Cairo University Library", "LIB01");
        library.getBooks().add(litBook1);
        library.getBooks().add(secBook1);
        library.getBooks().add(litBook2);
        library.getBooks().add(secBook2);
        System.out.println(library.generateReport());

        System.out.println("\n========== 6. Collections.sort() by book code ==========");
        List<Book> books = library.getBooks();
        System.out.println("Before sort:");
        for (Book b : books) System.out.println("  Code: " + b.getCode() + " - " + b.getTitle());

        Collections.sort(books);

        System.out.println("After sort:");
        for (Book b : books) System.out.println("  Code: " + b.getCode() + " - " + b.getTitle());

        System.out.println("\n========== 7. Students & Borrowing ==========");
        Student student1 = new Student("Mohamed Khaled", "S01");
        student1.setStudentNumber("20210001");

        Student student2 = new Student("Nour Ahmed", "S02");
        student2.setStudentNumber("20210002");

        // borrow normally
        System.out.println("student1 borrows litBook1...");
        student1.borrowBook(litBook1);

        System.out.println("student1 borrows secBook1...");
        student1.borrowBook(secBook1);

        // try to borrow already booked book
        System.out.println("student2 tries to borrow litBook1 (already booked)...");
        student2.borrowBook(litBook1);

        // student2 borrows a free book
        System.out.println("student2 borrows litBook2...");
        student2.borrowBook(litBook2);

        System.out.println("\nStudent1 Report:");
        System.out.println(student1.generateReport());
        System.out.println("\nStudent2 Report:");
        System.out.println(student2.generateReport());

        System.out.println("\n========== 8. Reportable - polymorphism ==========");
        Reportable[] allObjects = {litBook1, secBook1, student1, student2, library, author1, cat1};
        for (Reportable obj : allObjects) {
            System.out.println(">> " + obj.generateReport());
            System.out.println();
        }
    }
}