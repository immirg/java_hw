package homework5.task2;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        // -Створіть програму, яка записує в текстовий файл список студентів з їхнім ім’ям, віком та курсом навчання.
        // Потім програма повинна прочитати цей файл і вивести інформацію про студентів на екран, відсортувавши їх за віком.
        String student1 = "firstname=Oliver, surname=Green, age=19, course=js";
        String student2 = "firstname=Tom, surname=Cruise, age=23, course=python";
        String student3 = "firstname=Piter, surname=Pan, age=21, course=java";
        String student4 = "firstname=Bill, surname=Smith, age=17, course=php";

        String[] students = new String[] {student1, student2, student3, student4};
        String fileName = "students.txt";
        String currDir = System.getProperty("user.dir");

        Path dir = Path.of(currDir, "src", "homework5", "task2", "tsk");
        Files.createDirectories(dir);
        Path filePath = dir.resolve(fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile()))) {
            for (String student : students) {
                writer.write(student);
                writer.newLine();
            }
        }

        List<String> lines = Files.readAllLines(filePath);
        Pattern pattern = Pattern.compile("age=(\\d+)");
        lines.stream().sorted((s1, s2) -> {
                    Matcher m1 = pattern.matcher(s1);
                    Matcher m2 = pattern.matcher(s2);
                    int age1 = m1.find() ? Integer.parseInt(m1.group(1)) : 0;
                    int age2 = m2.find() ? Integer.parseInt(m2.group(1)) : 0;
                    return age1 - age2;
                })
                .forEach(System.out::println);
    }
}
