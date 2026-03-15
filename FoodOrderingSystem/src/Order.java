import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> cart;
    private double totalAmount;

    public Order() {
        this.cart = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public void addItem(MenuItem item, int quantity) {
        // Check if item already exists in cart, update quantity if so
        for (OrderItem orderItem : cart) {
            if (orderItem.getItem().getId() == item.getId()) {
                orderItem.setQuantity(quantity);
                System.out.println("Updated quantity for " + item.getName());
                return;
            }
        }
        // Otherwise add new item
        OrderItem newItem = new OrderItem(item, quantity);
        cart.add(newItem);
        System.out.println(quantity + "x " + item.getName() + " added to cart.");
    }

    public double calculateTotal() {
        totalAmount = 0.0;
        for (OrderItem item : cart) {
            totalAmount += item.getTotalPrice();
        }
        return totalAmount;
    }

    public void printReceipt() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n=================================");
        System.out.println("          YOUR RECEIPT           ");
        System.out.println("=================================");
        for (OrderItem item : cart) {
            System.out.println(item.toString());
        }
        System.out.println("---------------------------------");
        System.out.printf("TOTAL DUE:                  $%.2f%n", calculateTotal());
        System.out.println("=================================\n");
        System.out.println("Thank you for your order!");
    }
    
    public boolean isEmpty() {
        return cart.isEmpty();
    }
}
