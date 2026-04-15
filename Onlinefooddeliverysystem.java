class FoodItem {
    String itemName;
    double price;

    FoodItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    void displayItem() {
        System.out.println(itemName + " - ₹" + price);
    }
}

class Restaurant {
    String name;
    FoodItem[] menu;

    Restaurant(String name, FoodItem[] menu) {
        this.name = name;
        this.menu = menu;
    }

    void displayMenu() {
        System.out.println("Restaurant: " + name);
        System.out.println("Menu:");
        for (FoodItem item : menu) {
            item.displayItem();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        FoodItem[] items = {
            new FoodItem("Burger", 120),
            new FoodItem("Pizza", 250),
            new FoodItem("Pasta", 180)
        };

        Restaurant r = new Restaurant("Food Palace", items);
        r.displayMenu();
    }
}