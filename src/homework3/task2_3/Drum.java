package homework3.task2_3;

public class Drum implements Instrument {
    private double size;
    public Drum(double size) {
        this.size = size;
    }
    @Override
    public void play() {
        System.out.println(String.format("The instrument played is a drum measuring %.2f centimeters", size));
    }
}
