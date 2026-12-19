import java.util.Scanner;

public class VowelChecker {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in); 
      System.out.println("Enter the character: ");
      char ch = scanner.next().charAt(0);
      switch(ch) {
                case 'a','e','i','o','u' -> System.out.println("true");
                default -> System.out.println("Not a vowel");
      }

      scanner.close();
    }
}