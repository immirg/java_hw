package homework3.task2_3;

public class Trumpet implements Instrument {
    private double diameter;
    public Trumpet(double diameter) {
        this.diameter = diameter;
    }
    @Override
    public void play() {
        System.out.println(String.format("The instrument played is a trumpet with a diameter of %.2f centimeters", diameter));
    }
}
