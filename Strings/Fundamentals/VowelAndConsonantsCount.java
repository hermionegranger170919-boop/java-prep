import java.util.Scanner;

class VowelAndConsonantsCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine().toLowerCase();
        int vowel = 0;
        int consonant = 0;
        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                switch(ch) {
                    case 'a','e','i','o','u' -> vowel++;
                    case 'b','c','d','f','g','h','j','k','l','m','n','p','q','r','s','t','v','w','x','y','z' -> consonant++;
                }
            }
        }

        System.out.println("Count of vowels: " + vowel);
        System.out.println("Count of consonants: " + consonant);
        scanner.close();
    }
}