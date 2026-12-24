import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ThrowsExample {
    static String readFile(Path path) throws IOException {
        return Files.readString(path);
    }

    public static void main(String[] args) {
        try {
            System.out.println(readFile(Path.of("notes.txt")));
        } catch (IOException e) {
            System.out.println("Unable to read the file.");
        }
    }
}
