package homework3.task1;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book();
        Magazine magazine1 = new Magazine();
        Magazine magazine2 = new Magazine();
        Printable[] printables = new Printable[] {book1, book2, magazine1, magazine2};

        for (Printable printable : printables) {
            printable.print();
        }
    }
}
