import java.util.Scanner;

class CountSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        int spaceCounter = 0;
        
        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char spaceChar = input.charAt(i);
                if (Character.isSpaceChar(spaceChar)) {
                    spaceCounter++;
                }
            }
        }

        System.out.println("Count of spaces: " + spaceCounter);
        scanner.close();
    }
}