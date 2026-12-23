import java.util.Scanner;

class FindStringLength {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        int counter = 0;
        if (!input.isBlank()) {
            for(int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                counter++;
            }
        }

        System.out.println("Length of the string is: " + counter);
        scanner.close();
    }
}