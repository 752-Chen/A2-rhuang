import java.util.ArrayList;
import java.util.List;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Extra feature class: a food truck that keeps a list of menu items.
 * An ArrayList is used because the menu grows dynamically and items are
 * displayed in the order they are added.
 */
public class FoodTruck {
    /** Unique identifier of the food truck */
    private final String truckId;
    /** Food truck display name */
    private String truckName;
    /** List of food names currently on the menu */
    private List<String> menuItems;

    /**
     * Constructs a FoodTruck with an empty menu.
     *
     * @param truckId unique truck ID
     * @param truckName food truck display name
     */
    public FoodTruck(String truckId, String truckName) {
        this.truckId = truckId;
        this.truckName = truckName;
        menuItems = new ArrayList<>();
    }

    /**
     * Adds a food item to the truck's menu.
     *
     * @param foodName name of the food to add
     */
    public void addMenuItem(String foodName) {
        menuItems.add(foodName);
        System.out.println("[FOODTRUCK-MENU-ADD] add food: " + foodName);
    }

    // Prints the full food truck menu. 
    public void printWholeMenu() {
        System.out.println("\n FoodTruck[" + truckId + "] " + truckName + " Menu");
        for (String food : menuItems) {
            System.out.println(" - " + food);
        }
    }

    // @return the food truck's unique ID
    public String getTruckId() {
        return truckId;
    }

    // @return the food truck's display name
    public String getTruckName() {
        return truckName;
    }

    /**
     * Returns a readable one-line summary of the food truck for console output.
     *
     * @return a string containing the truck ID, name and menu size
     */
    @Override
    public String toString() {
        return "FoodTruck{truckId='" + truckId + "', name:'" + truckName + "', menu-item-count:" + menuItems.size() + "}";
    }
}
