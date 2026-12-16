import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        Map<Character, Integer> frequencies = new LinkedHashMap<>();

        for (char character : input.toCharArray()) {
            if (character != ' ') {
                frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}