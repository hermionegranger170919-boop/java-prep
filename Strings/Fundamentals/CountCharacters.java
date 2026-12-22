import java.util.Scanner;

class CountCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();

        int countOfChar = 0;

        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);

                if (!Character.isSpaceChar(ch)) {
                    countOfChar++;
                }
            }
        }

        System.out.println("Count of characters: " + countOfChar);
        scanner.close();
    }
}