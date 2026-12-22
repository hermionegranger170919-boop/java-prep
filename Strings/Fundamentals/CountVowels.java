import java.util.Scanner;

class CountVowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine().toLowerCase();
        int vowelCount = 0;
        if (!input.isBlank()) {


            for (int i = 0; i < input.length(); i++) {
                char vowel = input.charAt(i);
                switch(vowel) {
                    case 'a','e','i','o','u' -> vowelCount++;
                }
            }

        }

        System.out.println("Count of vowels is: " + vowelCount);
        scanner.close();
    }
}