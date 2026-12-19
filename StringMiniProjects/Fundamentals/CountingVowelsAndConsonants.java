import java.util.Scanner;

public class CountingVowelsAndConsonants {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            int vowel = 0;
            int consonants = 0;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                switch(ch) {
                    case 'a','e','i','o','u' -> vowel++;
                    case 'b','c','d','f','g','h','j','k','l','m','n','p','q','r','s','t','v','w','x','y','z' -> consonants++;
                    default -> System.out.println("No vowels and consonants");
                }
            }

            System.out.println("Count of vowels: " + vowel);
            System.out.println("Count of consonants: " + consonants);
        }

        scanner.close();

    }
}