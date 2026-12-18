import java.util.Scanner;

public class CountConsonants {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            String letter = word.toLowerCase();
            int counter = 0;
            for (int i = 0; i < word.length(); i++) {
                switch(letter.charAt(i)) {
                    case 'b':
                    case 'c':
                    case 'd':
                    case 'f':
                    case 'g':
                    case 'h':
                    case 'j':
                    case 'k':
                    case 'l':
                    case 'm':
                    case 'n':
                    case 'p':
                    case 'q':
                    case 'r':
                    case 's':
                    case 't':
                    case 'v':
                    case 'w':
                    case 'x':
                    case 'y':
                    case 'z':
                        counter++;
                        break;
                    default:
                        break;
                }
            }

            System.out.println("Consonants count is: " + counter);
        }
        scanner.close();        
    }
}