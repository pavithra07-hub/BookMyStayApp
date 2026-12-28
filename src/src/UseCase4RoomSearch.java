
import java.util.HashMap;
import java.util.Map;

abstract class RoomUC4 {
    private final String type;
    private final int beds;
    private final double price;

    public RoomUC4(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public int getBeds() {
        return beds;
    }

    public double getPrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Beds: " + beds);
        System.out.printf("Price per Night: $%.2f%n", price);
    }
}

class SingleRoomUC4 extends RoomUC4 {
    public SingleRoomUC4() {
        super("Single Room", 1, 50.0);
    }
}

class DoubleRoomUC4 extends RoomUC4 {
    public DoubleRoomUC4() {
        super("Double Room", 2, 90.0);
    }
}

class SuiteRoomUC4 extends RoomUC4 {
    public SuiteRoomUC4() {
        super("Suite Room", 3, 150.0);
    }
}

class RoomInventoryUC4 {
    private final Map<String, Integer> inventory = new HashMap<>();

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

    public Map<String, Integer> getInventorySnapshot() {
        return new HashMap<>(inventory);
    }
}

class RoomSearchServiceUC4 {
    private final RoomInventoryUC4 inventory;
    private final RoomUC4[] rooms;

    public RoomSearchServiceUC4(RoomInventoryUC4 inventory, RoomUC4[] rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    public void displayAvailableRooms() {
        System.out.println("\n=== Available Rooms ===");

        boolean found = false;

        for (RoomUC4 room : rooms) {
            int availability = inventory.getAvailability(room.getType());

            if (availability > 0) {
                room.displayDetails();
                System.out.println("Availability: " + availability + "\n");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Sorry, no rooms are currently available.");
        }

        System.out.println("=======================\n");
    }
}

public class UseCase4RoomSearch {

    public static void main(String[] args) {
        System.out.println("=== Book My Stay App v4.1 ===");

        RoomInventoryUC4 inventory = new RoomInventoryUC4();

        inventory.addRoomType("Single Room", 5);
        inventory.addRoomType("Double Room", 0);
        inventory.addRoomType("Suite Room", 2);

        RoomUC4[] rooms = {
            new SingleRoomUC4(),
            new DoubleRoomUC4(),
            new SuiteRoomUC4()
        };

        RoomSearchServiceUC4 searchService =
                new RoomSearchServiceUC4(inventory, rooms);

        searchService.displayAvailableRooms();
    }
}
