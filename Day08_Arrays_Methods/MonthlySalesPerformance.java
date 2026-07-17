import java.util.Scanner;

public class MonthlySalesPerformance {

    static void readSales(double[] sales, Scanner sc) {
        for (int i = 0; i < sales.length; i++) {
            System.out.print("Month " + (i + 1) + " sales: ");
            sales[i] = sc.nextDouble();
        }
    }

    static double calculateTotal(double[] sales) {
        double total = 0;
        for (double s : sales) total += s;
        return total;
    }

    static double calculateAverage(double[] sales) {
        return calculateTotal(sales) / sales.length;
    }

    static int countTargetMonths(double[] sales, double target) {
        int count = 0;
        for (double s : sales) {
            if (s >= target) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] sales = new double[12];
        readSales(sales, sc);
        System.out.print("Target: ");
        double target = sc.nextDouble();

        double total = calculateTotal(sales);
        double average = calculateAverage(sales);
        int monthsAchieved = countTargetMonths(sales, target);

        System.out.println("\nSALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f%n", total);
        System.out.printf("Average Monthly Sales: Rs. %.2f%n", average);
        System.out.println("Months Achieving Target: " + monthsAchieved);

        sc.close();
    }
}
