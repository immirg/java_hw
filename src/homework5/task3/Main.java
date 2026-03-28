package homework5.task3;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        // – Cтворіть текстовий файл з іменами учнів та ід, створити файл з назвами курсу, ід курсу,
        // та ід учнів, які навчаються на цьому курсі.
        // Зчитати обидва файли, об’єднати між собою об’єкти з цих файлів, вивести в консоль та записати в новий файл
        Data result = getData();
        String currDir = System.getProperty("user.dir");
        Path dir = Paths.get(currDir, "src", "homework5", "task3", "tsk");
        Files.createDirectories(dir);

        Path fileCrs = dir.resolve(result.crs());
        Path fileStd = dir.resolve(result.std());
        Path newFl = dir.resolve(result.newFile());
        bufferWriter(result.courses(), fileCrs);
        bufferWriter(result.students(), fileStd);

        List<String> linesCrs = Files.readAllLines(fileCrs);
        List<String> linesStd = Files.readAllLines(fileStd);
        Pattern patternCrs = Pattern.compile("id=(\\d+)");
        Pattern patternStd = Pattern.compile("courseId=(\\d+)");

        mergingFileData(linesCrs, patternCrs, linesStd, patternStd, newFl);
        bufferReader(newFl);
    }
    private static Data getData() {
        String crs = "courses.txt";
        String std = "students.txt";
        String newFile = "newFile.txt";
        String course1 = "id=10110, course=math, studentsId=[1002, 1004, 1005]";
        String course2 = "id=10928, course=history, studentsId=[1001, 1003]";
        String student1 = "name=Bill, id=1001, courseId=10928";
        String student2 = "name=Bob, id=1002, courseId=10110";
        String student3 = "name=Eva, id=1003, courseId=10928";
        String student4 = "name=Lisa, id=1004, courseId=10110";
        String student5 = "name=Adam, id=1005, courseId=10110";
        String[] courses = new String[] {course1, course2};
        String[] students = new String[] {student1, student2, student3, student4, student5};
        return new Data(crs, std, newFile, courses, students);
    }

    private record Data(String crs, String std, String newFile, String[] courses, String[] students) {
    }

    private static void mergingFileData(List<String> linesCrs, Pattern patternCrs, List<String> linesStd, Pattern patternStd, Path newFl) throws IOException {
        boolean append = false;
        for (String course : linesCrs) {
            StringBuilder str = new StringBuilder("Course{" + course + "}, Students[{");
            Matcher m1 = patternCrs.matcher(course);
            int courseIdFromCrs = m1.find() ? Integer.parseInt(m1.group(1)) : 0;

            studentSampleByCourse(linesStd, patternStd, courseIdFromCrs, str);
            str.append("}]");
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(newFl.toFile(), append))) {
                writer.write(String.valueOf(str));
                writer.newLine();
            }
            append = true;
        }
    }
    private static void studentSampleByCourse(List<String> linesStd, Pattern patternStd, int courseIdFromCrs, StringBuilder str) {
        for (String student : linesStd) {
            Matcher m2 = patternStd.matcher(student);
            int courseIdFromStd = m2.find() ? Integer.parseInt(m2.group(1)) : 0;
            if (courseIdFromStd == courseIdFromCrs) {
                str.append(student);
            }
        }
    }
    public static void bufferWriter(String[] lines, Path path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
    public static void bufferReader(Path path) throws IOException{
        try (BufferedReader reader = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
