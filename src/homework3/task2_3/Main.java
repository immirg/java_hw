package homework3.task2_3;

public class Main {
    public static void main(String[] args) {
        Guitar guitar = new Guitar(4);
        Drum drum = new Drum(30);
        Trumpet trumpet = new Trumpet(15);
        Instrument[] instruments = new Instrument[] {guitar, drum, trumpet};

        for (Instrument instrument : instruments) {
            instrument.play();
        }
    }
}
