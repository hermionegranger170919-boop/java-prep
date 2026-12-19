import java.util.Scanner;

public class ConvertingLowerCaseToUpperCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        String upperCaseWord = "";
        if (!word.isEmpty() && !word.isBlank()) {
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                    int ascii = ch;
                    ch = (char)(ascii - 32);
                }

                upperCaseWord = upperCaseWord + Character.toString(ch);

            }

            System.out.println("Word in UpperCase: " + upperCaseWord);
        }

        scanner.close();
    }
}