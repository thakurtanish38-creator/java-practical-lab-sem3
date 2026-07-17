import java.util.Scanner;

public class OnlineOrderBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter item price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        System.out.print("Enter delivery charge: ");
        double delivery = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discountPct = sc.nextDouble();

        double subtotal = price * qty;
        double discountAmount = subtotal * discountPct / 100;
        double afterDiscount = subtotal - discountAmount;
        double finalAmount = afterDiscount + delivery;

        System.out.println("\nORDER BILL");
        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("Discount: Rs. %.2f%n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f%n", delivery);
        System.out.printf("Final Payable Amount: Rs. %.2f%n", finalAmount);

        sc.close();
    }
}
