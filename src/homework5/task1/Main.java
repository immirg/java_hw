package homework5.task1;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        // Напишіть програму, яка зчитує текст з файлу та виводить його на екран
        String text = "Напишіть програму, яка зчитує текст з файлу та виводить його на екран";
        String fileName = "text.txt";
        String currDir = System.getProperty("user.dir");

        Path newDir = Paths.get(currDir, "src", "homework5", "task1", "tsk");
        Files.createDirectories(newDir);

        Path pathWrite = Path.of(String.valueOf(newDir), fileName);
        Files.writeString(pathWrite, text);

        Path pathRead = Path.of(String.valueOf(newDir), fileName);
        List<String> lines = Files.readAllLines(pathRead);
        lines.forEach(System.out::println);
    }
}
