import java.util.Scanner;

class CountUpperCaseAndLowerCaseLetters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        int upperCaseCount = 0;
        int lowerCaseCount = 0;

        if (!input.isBlank()) {

            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);

                if (Character.isLowerCase(ch)) {
                    lowerCaseCount++;
                } else if (Character.isUpperCase(ch)) {
                    upperCaseCount++;
                }
            }
        }
        
        System.out.println("Lowercase letter count: " + lowerCaseCount);
        System.out.println("Uppercase letter count: " + upperCaseCount);
        scanner.close();
    }
}