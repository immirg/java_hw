package homework2.task2;

public class Main {
    public static void main(String[] args) {
        EnginType enginType = EnginType.PETROL;
        Engine engine = new Engine(500, enginType, 8);
        Car car = new Car("Q8", "Audi", 2020, "black", 40000, engine);
        System.out.println(car);
    }
}
