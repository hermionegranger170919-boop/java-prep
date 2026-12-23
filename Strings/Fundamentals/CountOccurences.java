import java.util.Scanner;

class CountOccurences {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine();
        System.out.println("Enter the character whose occurence we need to find out: ");
        char target = scanner.next().charAt(0);
        int frequency = 0;

        if (!input.isBlank()) {
            for (int i = 0; i < input.length(); i++) {
                char source = input.charAt(i);
                if (source == target) {
                    frequency++ ;
                }
            }
        }

        System.out.println("Occurence of character: " + frequency);
        scanner.close();
    }
}