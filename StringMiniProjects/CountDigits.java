import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the data to count digits: ");
        String word = scanner.nextLine();
        int counter = 0;
        if (!word.isEmpty() && !word.isBlank()) {
            for (int i = 0; i < word.length(); i++) {
                 char digit = word.charAt(i);
                if (Character.isDigit(digit)) {
                     counter++;
                  
                }
            }

            System.out.println("Count of digit is: " + counter);
        
        }
        scanner.close();
        
    }
}