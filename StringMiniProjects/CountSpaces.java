import java.util.Scanner;

public class CountSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            int counter = 0;

            for (int i = 0; i < word.length(); i++) {
                char space = word.charAt(i);
                if (Character.isSpaceChar(space)) {
                    counter++;
                }
            }

            System.out.println("Count of space character: " + counter);
        }

        scanner.close();

    }
}