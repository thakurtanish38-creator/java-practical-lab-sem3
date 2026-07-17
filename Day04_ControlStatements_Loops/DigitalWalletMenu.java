import java.util.Scanner;

public class DigitalWalletMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;
        int choice;

        do {
            System.out.println("\n1. Add Money  2. Make Payment  3. View Balance  4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Amount to add: ");
                    double addAmount = sc.nextDouble();
                    if (addAmount > 0) {
                        balance += addAmount;
                        System.out.println("Money added successfully.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;
                case 2:
                    System.out.print("Payment amount: ");
                    double payAmount = sc.nextDouble();
                    if (payAmount > 0 && payAmount <= balance) {
                        balance -= payAmount;
                        System.out.println("Payment completed.");
                    } else {
                        System.out.println("Invalid or insufficient balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    break;
                case 4:
                    System.out.println("Thank you.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }
}
