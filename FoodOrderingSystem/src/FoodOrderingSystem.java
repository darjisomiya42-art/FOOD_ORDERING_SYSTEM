import java.util.Scanner;

public class FoodOrderingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        Order currentOrder = new Order();
        boolean running = true;

        System.out.println("Welcome to the Java Food Ordering System!");

        while (running) {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item to Order");
            System.out.println("3. View Current Order Receipt");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter choice (1-4): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    menu.displayMenu();
                    break;
                case 2:
                    addItemToOrderFlow(scanner, menu, currentOrder);
                    break;
                case 3:
                    currentOrder.printReceipt();
                    break;
                case 4:
                    if (!currentOrder.isEmpty()) {
                        System.out.println("Checking out...");
                        currentOrder.printReceipt();
                    } else {
                        System.out.println("No items ordered. Goodbye!");
                    }
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 4.");
            }
        }
        scanner.close();
    }

    private static void addItemToOrderFlow(Scanner scanner, Menu menu, Order order) {
        menu.displayMenu();
        System.out.print("Enter the ID of the item you want to order: ");
        int itemId = -1;
        try {
            itemId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid item ID.");
            return;
        }

        MenuItem item = menu.getItemById(itemId);
        if (item == null) {
            System.out.println("Item not found on the menu.");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = -1;
        try {
            quantity = Integer.parseInt(scanner.nextLine());
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
            return;
        }

        order.addItem(item, quantity);
    }
}
