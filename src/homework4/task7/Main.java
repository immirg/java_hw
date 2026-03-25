package homework4.task7;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Olivia", 22, 3);
        Driver driver2 = new Driver("Bill", 34, 8);
        Driver driver3 = new Driver("Bob", 55, 30);
        Driver driver4 = new Driver("Tom", 19, 1);
        Driver driver5 = new Driver("Alfie", 43, 4);
        Driver driver6 = new Driver("Eva", 34, 5);
        Driver driver7 = new Driver("Williams", 37, 9);

        ArrayList<Car> cars = new ArrayList<>();
        Car car1 = new Car("audi", 280, driver1, 32000, 2022);
        Car car2 = new Car("lexus", 260, driver2, 32000, 2021);
        Car car3 = new Car("toyota", 270, driver3, 32000, 2012);
        Car car4 = new Car("suzuki", 220, driver4, 32000, 2019);
        Car car5 = new Car("reno", 200, driver5, 32000, 2025);
        Car car6 = new Car("bmw", 280, driver6, 32000, 2023);
        Car car7 = new Car("mazda", 210, driver7, 32000, 2017);

        cars.add(car1);
        cars.add(car2);
        cars.add(car3);
        cars.add(car4);
        cars.add(car5);
        cars.add(car6);
        cars.add(car7);

        // Зробити половині автопарку ремонт мотора, що збільшить потужність автомобілів на 10% (переприсвоєння змінної потужності)
        IntStream.range(0, cars.size())
                .filter(i -> i % 2 != 0)
                .mapToObj(i -> cars.get(i).engineRepair())
                .forEach(System.out::println);

        //Після того в масиві цих автівок зробити перевірку досвіду ВСІХ наших водіїв.
        //Якщо досвід водія менший за 5 років, але його вік більший за 25, то необідно відправити його на курси підвищення кваліфікації,
        // що збільшить йому досвід на 1 рік.
        cars.stream()
                .filter(car -> car.getDriver().getDrivingExperience() < 5 && car.getDriver().getAge() > 25)
                .map(car -> car.getDriver().improvingQualifications())
                .forEach(System.out::println);

        // Також спробуйте порахувати суму, яку потрібно потратити для покупки всіх цих авто
        double sum = cars.stream()
                .mapToDouble(Car::getPrice)
                .sum();
        System.out.println(sum);
    }
}
