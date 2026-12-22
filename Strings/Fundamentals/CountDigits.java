import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       System.out.println("Enter the input: ");
       String input = scanner.nextLine();
       int digitCounter = 0;

       if (!input.isBlank()) {

            for (int i = 0; i < input.length(); i++) {
                
                char digit = input.charAt(i);
                if (Character.isDigit(digit)) {
                    digitCounter++;
                }
            }
       }

       System.out.println("Count of digits: " + digitCounter);
       scanner.close();
    }
}