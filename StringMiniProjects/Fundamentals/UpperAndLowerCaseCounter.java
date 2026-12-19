import java.util.Scanner;

public class UpperAndLowerCaseCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = scanner.nextLine();
        if (!word.isEmpty() && !word.isBlank()) {
            int upperCounter = 0;
            int lowerCounter = 0;
            for (int i = 0; i < word.length(); i++) {
                char letter = word.charAt(i);
                if (Character.isLowerCase(letter)) {
                    lowerCounter++;
                } else if (Character.isUpperCase(letter)) {
                    upperCounter++;
                } 
            }

            System.out.println("Upper Case letter count is: " + upperCounter);
            System.out.println("Lower Case letter count is: " + lowerCounter);
        }

        scanner.close();

    }
}