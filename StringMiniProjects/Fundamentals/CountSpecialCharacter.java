import java.util.Scanner;

public class CountSpecialCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            int counter = 0;
            for (int i = 0; i < word.length(); i++) {
                char specialCharacter = word.charAt(i);
                if (!Character.isLetterOrDigit(specialCharacter) && !Character.isWhitespace(specialCharacter) && !Character.isSpaceChar(specialCharacter)) {
                    counter++;
                }
            }

            System.out.println("Count of special character is: " + counter);
        }

        scanner.close();
    }
}
