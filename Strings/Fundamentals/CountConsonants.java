import java.util.Scanner;

class CountConsonants {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the input: ");
        String input = scanner.nextLine().toLowerCase();
        int consonantCount = 0;
        if (!input.isBlank()) {
           
            for (int i = 0; i < input.length(); i++) {
                char consonants = input.charAt(i);
                switch(consonants) {
                    case 'b','c','d','f','g','h','j','k','l','m','n','p','q','r','s','t','v','w','x','y','z' -> consonantCount++;
                }
            }

        }
        System.out.println("Count of consonants: " + consonantCount);
        scanner.close();
    }
}