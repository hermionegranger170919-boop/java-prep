import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        int counter = 0;
        String letter = word.toLowerCase();
        if (!word.isEmpty()) {
            for (int i = 0; i < word.length(); i++) {
                switch(letter.charAt(i)) {
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        counter++;
                        break;
                    default:
                        break;
                }
            }

            System.out.println("Vowel counts is: " + counter);
        }

        scanner.close();
    }
}