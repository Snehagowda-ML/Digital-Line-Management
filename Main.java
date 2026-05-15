import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LineManager manager = new LineManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Digital Line Management ===");
            System.out.println("1. Get Regular Token");
            System.out.println("2. Get Priority Token");
            System.out.println("3. Call Next");
            System.out.println("4. Show All Tokens");
            System.out.println("5. Show Waiting");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    manager.generateToken(sc.nextLine(), false);
                    break;
                case 2:
                    System.out.print("Enter your name: ");
                    manager.generateToken(sc.nextLine(), true);
                    break;
                case 3:
                    manager.callNext();
                    break;
                case 4:
                    manager.showAll();
                    break;
                case 5:
                    manager.showWaiting();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}