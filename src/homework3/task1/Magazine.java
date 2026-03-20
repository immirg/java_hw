package homework3.task1;

public class Magazine implements Printable {
    private static int count = 1;
    private int num;
    public Magazine() {
        num = count;
        count++;
    }
    @Override
    public void print() {
        System.out.println("magazine " + num);
    }
}
