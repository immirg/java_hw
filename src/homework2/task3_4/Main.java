package homework2.task3_4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Skills> skills = List.of(
                new Skills("java", 10),
                new Skills("js", 10),
                new Skills("c++", 10)
        );
        Car car = new Car("toyota", 2021, 250);
        Human human = new Human(1, "vasya", "pupkin", "asd@asd.com", 31, Gender.MALE, skills, car);
        System.out.println(human);
    }
}
