import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("C");
        System.out.println(languages);
        System.out.println("First language: " + languages.get(0));
    }
}
