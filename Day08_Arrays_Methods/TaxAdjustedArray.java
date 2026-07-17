import java.util.Scanner;

public class TaxAdjustedArray {

    static double[] addTax(double[] prices, double taxRate) {
        double[] adjusted = new double[prices.length];
        for (int i = 0; i < prices.length; i++) {
            adjusted[i] = prices[i] + (prices[i] * taxRate / 100);
        }
        return adjusted;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of items: ");
        int n = sc.nextInt();
        double[] prices = new double[n];

        System.out.println("Enter prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextDouble();
        }
        System.out.print("GST percentage: ");
        double gst = sc.nextDouble();

        double[] adjustedPrices = addTax(prices, gst);

        System.out.print("\nORIGINAL PRICES: ");
        for (double p : prices) System.out.printf("%.2f ", p);

        System.out.print("\nGST-ADJUSTED PRICES: ");
        for (double p : adjustedPrices) System.out.printf("%.2f ", p);
        System.out.println();

        sc.close();
    }
}
