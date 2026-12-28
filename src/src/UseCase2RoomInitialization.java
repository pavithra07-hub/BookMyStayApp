
abstract class RoomUC2 {
    private final String type;
    private final int beds;
    private final double price;

    public RoomUC2(String type, int beds, double price) {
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
        System.out.println("Number of Beds: " + beds);
        System.out.printf("Price per Night: $%.2f%n", price);
    }
}

class SingleRoomUC2 extends RoomUC2 {
    public SingleRoomUC2() {
        super("Single Room", 1, 50.0);
    }
}

class DoubleRoomUC2 extends RoomUC2 {
    public DoubleRoomUC2() {
        super("Double Room", 2, 90.0);
    }
}

class SuiteRoomUC2 extends RoomUC2 {
    public SuiteRoomUC2() {
        super("Suite Room", 3, 150.0);
    }
}

public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v2.1 ===");

        int singleRoomAvailable = 5;
        int doubleRoomAvailable = 3;
        int suiteRoomAvailable = 2;

        RoomUC2[] rooms = {
            new SingleRoomUC2(),
            new DoubleRoomUC2(),
            new SuiteRoomUC2()
        };

        int[] availability = {
            singleRoomAvailable,
            doubleRoomAvailable,
            suiteRoomAvailable
        };

        System.out.println("\n=== Available Rooms ===");

        for (int i = 0; i < rooms.length; i++) {
            rooms[i].displayDetails();
            System.out.println("Availability: " + availability[i]);
            System.out.println("--------------------------");
        }
    }
}
