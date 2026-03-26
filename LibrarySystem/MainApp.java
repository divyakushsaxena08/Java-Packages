import library.books.*;
import library.members.*;
import library.transactions.*;

public class MainApp {
    public static void main(String[] args) {
        Book b = new Book("Java Basics");
        Member m = new Member("Divya");

        Transaction t = new Transaction();
        t.issueBook(b, m);
    }
}