package homework3.task2_3;

public class Guitar implements Instrument {
    private int strings;
    public Guitar(int strings) {
        this.strings = strings;
    }
    @Override
    public void play() {
        System.out.println(String.format("The instrument played is a guitar with %s strings", strings));
    }
}
