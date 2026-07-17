import java.util.Scanner;

class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    void openAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }

    void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f%n", balance);
    }
}

public class BankAccountOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();

        System.out.print("Account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Holder: ");
        String holder = sc.nextLine();
        System.out.print("Opening balance: ");
        double opening = sc.nextDouble();
        account.openAccount(accNo, holder, opening);

        System.out.print("Deposit: ");
        double deposit = sc.nextDouble();
        account.deposit(deposit);

        System.out.print("Withdrawal: ");
        double withdrawal = sc.nextDouble();
        account.withdraw(withdrawal);

        account.displayAccount();
        sc.close();
    }
}
