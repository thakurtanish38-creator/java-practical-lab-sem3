import java.util.Scanner;

public class DailyExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] expenses = new double[7];

        System.out.println("Enter expenses for 7 days:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            expenses[i] = sc.nextDouble();
        }
        System.out.print("Daily budget limit: ");
        double budgetLimit = sc.nextDouble();

        double total = 0;
        int daysAboveBudget = 0;
        for (int i = 0; i < expenses.length; i++) {
            total += expenses[i];
            if (expenses[i] > budgetLimit) daysAboveBudget++;
        }
        double average = total / 7.0;

        System.out.println("\nEXPENSE REPORT");
        System.out.printf("Total Spending: Rs. %.2f%n", total);
        System.out.printf("Average Daily Spending: Rs. %.2f%n", average);
        System.out.println("Days Above Budget: " + daysAboveBudget);

        sc.close();
    }
}
