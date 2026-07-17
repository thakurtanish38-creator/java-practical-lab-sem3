import java.util.Scanner;

class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    CartItem updateQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    double calculateAmount() {
        return this.unitPrice * this.quantity;
    }

    void display(double amount) {
        System.out.println("\nCART ITEM");
        System.out.println("Item: " + itemName);
        System.out.printf("Unit Price: Rs. %.2f%n", unitPrice);
        System.out.println("Updated Quantity: " + quantity);
        System.out.printf("Current Total: Rs. %.2f%n", amount);
    }
}

public class ShoppingCartItemUpdate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Item: ");
        String item = sc.nextLine();
        System.out.print("Unit price: ");
        double price = sc.nextDouble();
        System.out.print("Initial quantity: ");
        int initialQty = sc.nextInt();
        System.out.print("Updated quantity: ");
        int updatedQty = sc.nextInt();

        CartItem cartItem = new CartItem(item, price, initialQty);
        double amount = cartItem.updateQuantity(updatedQty).calculateAmount();
        cartItem.display(amount);

        sc.close();
    }
}
