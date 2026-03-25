package homework4.task6;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        // Створити масив з 20 числами.
        for (int i = 0; i < 20; i++) {
            int random = (int) (Math.random() * 101);
            numbers.add(random);
        }
        System.out.println(numbers);

        //  за допомогою способу sorted відсортувати масив
        List<Integer> sort = numbers.stream()
                .sorted((o1, o2) -> o1 - o2)
                .toList();
        System.out.println(sort);

        // за допомогою filter отримати числа, кратні 3
        List<Integer> multipleOfThree = numbers.stream()
                .filter(num -> num % 3 == 0)
                .toList();
        System.out.println(multipleOfThree);

        // за допомогою filter отримати числа, кратні 10
        List<Integer> multipleOfTen = numbers.stream()
                .filter(num -> num % 10 == 0)
                .toList();
        System.out.println(multipleOfTen);

        // перебрати (проітерувати) масив за допомогою foreach()
        numbers.forEach(System.out::println);
        System.out.println("---------------------------");

        // перебрати масив за допомогою map() і отримати новий масив, в якому всі значення будуть у 3 рази більші
        numbers.stream()
                .map(num -> num * 3)
                .forEach(System.out::println);
    }
}
