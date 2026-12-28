
import java.util.LinkedHashMap;
import java.util.Map;

class RoomInventoryUC3 {

    private final Map<String, Integer> inventory;

    public RoomInventoryUC3() {
        inventory = new LinkedHashMap<>();
    }

    public void addRoomType(String roomType, int available) {

        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type cannot be empty.");
        }

        if (available < 0) {
            throw new IllegalArgumentException("Availability cannot be negative.");
        }

        inventory.put(roomType, available);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void updateAvailability(String roomType, int change) {

        if (!inventory.containsKey(roomType)) {
            System.out.println("Invalid room type: " + roomType);
            return;
        }

        int updatedCount = inventory.get(roomType) + change;

        if (updatedCount < 0) {
            System.out.println("Error: Insufficient rooms available!");
            return;
        }

        inventory.put(roomType, updatedCount);
        System.out.println("Inventory updated successfully.");
    }

    public void displayInventory() {

        System.out.println("\n=== Current Room Inventory ===");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(
                entry.getKey() + " - Available: " + entry.getValue()
            );
        }

        System.out.println("==============================\n");
    }
}

public class UseCase3InventorySetup {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v3.1 ===");

        RoomInventoryUC3 inventory = new RoomInventoryUC3();

        inventory.addRoomType("Single Room", 5);
        inventory.addRoomType("Double Room", 3);
        inventory.addRoomType("Suite Room", 2);

        inventory.displayInventory();

        System.out.println("Booking 1 Single Room...");
        inventory.updateAvailability("Single Room", -1);

        System.out.println("\nBooking 1 Suite Room...");
        inventory.updateAvailability("Suite Room", -1);

        inventory.displayInventory();
    }
}
