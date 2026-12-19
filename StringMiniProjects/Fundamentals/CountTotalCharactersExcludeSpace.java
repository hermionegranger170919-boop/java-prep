import java.util.Scanner;

public class CountTotalCharactersExcludeSpace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word:");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            int counter = 0;
            for (int i = 0; i < word.length(); i++) {
                char letter = word.charAt(i);
                if (Character.isLetter(letter)) {
                    counter++;
                }
            }

            System.out.println("Count of characters is: " + counter);
        }

        scanner.close();
    }
}