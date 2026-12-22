import java.util.Scanner;

class CountSpecialCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        int specialCharacterCounter = 0;

        if (!input.isBlank()) {
           

            for (int i = 0; i < input.length(); i++) {
                char specialChar = input.charAt(i);

                if (!Character.isLetterOrDigit(specialChar) && !Character.isWhitespace(specialChar)) {
                    specialCharacterCounter++;
                }
            }
        }
        System.out.println("Count of special characters: " + specialCharacterCounter);
        scanner.close();
    }
}