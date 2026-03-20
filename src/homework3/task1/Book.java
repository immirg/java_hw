package homework3.task1;

public class Book implements Printable {
    private static int count = 1;
    private int num;

    public Book() {
        num = count;
        count++;
    }
    @Override
    public void print() {
        System.out.println("book " + num);
    }
}
