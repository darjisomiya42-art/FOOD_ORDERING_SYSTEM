import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<MenuItem> items;

    public Menu() {
        this.items = new ArrayList<>();
        initializeMenu();
    }

    private void initializeMenu() {
        items.add(new MenuItem(1, "Classic Burger", 8.99, "Juicy beef patty with lettuce, tomato, and cheese."));
        items.add(new MenuItem(2, "Margherita Pizza", 12.50, "Classic pizza with tomato sauce and fresh mozzarella."));
        items.add(new MenuItem(3, "Caesar Salad", 7.00, "Crisp romaine lettuce with parmesan and croutons."));
        items.add(new MenuItem(4, "French Fries", 3.50, "Crispy golden french fries."));
        items.add(new MenuItem(5, "Cola", 2.00, "Chilled refreshing cola."));
    }

    public void displayMenu() {
        System.out.println("\n--- MAIN MENU ---");
        for (MenuItem item : items) {
            System.out.println(item.toString());
        }
        System.out.println("-----------------\n");
    }

    public MenuItem getItemById(int id) {
        for (MenuItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
