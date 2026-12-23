import java.util.Scanner;

class ConvertLowerCaseToUpperCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");

        String input = scanner.nextLine();
        int ascii = 0;
        String upperCase = "";

        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char lowerCase = input.charAt(i);
                
                if (lowerCase >= 'a' && lowerCase <= 'z') {
                    ascii = lowerCase;
                    lowerCase = (char)(ascii - 32);
                }

                upperCase += lowerCase;
            }
        }

        System.out.println("Uppercase output is: " + upperCase);
        scanner.close();
    }
}