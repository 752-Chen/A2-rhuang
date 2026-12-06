import java.util.ArrayList;
import java.util.List;

public class FoodTruck {
    private final String truckId;
    private String truckName;
    private List<String> menuItems;

    public FoodTruck(String truckId, String truckName) {
        this.truckId = truckId;
        this.truckName = truckName;
        menuItems = new ArrayList<>();
    }

    public void addMenuItem(String foodName) {
        menuItems.add(foodName);
        System.out.println("[FOODTRUCK-MENU-ADD] add food: " + foodName);
    }

    public void printWholeMenu() {
        System.out.println("\n FoodTruck[" + truckId + "] " + truckName + " Menu");
        for (String food : menuItems) {
            System.out.println(" - " + food);
        }
    }

    public String getTruckId() { 
        return truckId; 
    }

    public String getTruckName() { 
        return truckName; 
    }

    @Override
    public String toString() {
        return "FoodTruck{truckId='" + truckId + "', name:'" + truckName + "', menu-item-count:" + menuItems.size() + "}";
    }
}
