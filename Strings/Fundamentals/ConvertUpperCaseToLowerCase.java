import java.util.Scanner;

class ConvertUpperCaseToLowerCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        int ascii = 0;
        String lowerCase = "";
        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char lower = input.charAt(i);
                if (lower >= 'A' && lower <= 'Z') {
                    ascii = lower;
                    lower = (char)(ascii + 32);
                }

                lowerCase += lower;
            }
        }

        System.out.println("LowerCase output is: " +lowerCase);
        scanner.close();
    }
}