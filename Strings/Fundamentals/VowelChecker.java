import java.util.Scanner;

class VowelChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the character: ");
        char vowel = scanner.next().toLowerCase().charAt(0);
        switch(vowel) {
            case 'a','e','i','o','u' -> System.out.println("true");
            default -> System.out.println("false");
        }

        scanner.close();
    }
}