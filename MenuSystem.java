import java.util.Scanner;

public class MenuSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("MENU");
            System.out.println("1. Hi!");
            System.out.println("2. Show Number");
            System.out.println("3. About");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Hello!");
            case 2 -> System.out.println("Your chosen number is 5.");
            case 3 -> System.out.println("This is a MENU System Built in JAVA 1.0 By Jorge, Justine Lloyd B.");
            case 4 -> System.out.println("Exiting Program...");
            default -> System.out.println("Invalid choice. Try again.");
        }
        } while (choice != 4);
    }
}