
import java.util.*;

class BookingRequestUC6 {
    private final String customerName;
    private final String roomType;

    public BookingRequestUC6(String customerName, String roomType) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type cannot be empty.");
        }

        this.customerName = customerName;
        this.roomType = roomType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRoomType() {
        return roomType;
    }
}

class RoomAllocationServiceUC6 {

    private final Queue<BookingRequestUC6> bookingQueue = new LinkedList<>();
    private final Map<String, Integer> inventory = new LinkedHashMap<>();
    private final Map<String, Set<String>> allocatedRooms = new LinkedHashMap<>();
    private final Set<String> usedRoomIds = new HashSet<>();
    private int roomCounter = 1;

    public RoomAllocationServiceUC6() {
        initializeInventory();
    }

    private void initializeInventory() {
        inventory.put("Standard", 3);
        inventory.put("Deluxe", 2);
        inventory.put("Suite", 1);

        for (String roomType : inventory.keySet()) {
            allocatedRooms.put(roomType, new LinkedHashSet<>());
        }
    }

    public void addBookingRequest(BookingRequestUC6 request) {
        if (request == null) {
            throw new IllegalArgumentException("Booking request cannot be null.");
        }

        bookingQueue.offer(request);
    }

    public void processBookings() {

        System.out.println("\n=== Processing Booking Requests ===");

        while (!bookingQueue.isEmpty()) {

            BookingRequestUC6 request = bookingQueue.poll();

            String roomType = request.getRoomType();
            String customerName = request.getCustomerName();

            if (!inventory.containsKey(roomType)) {
                System.out.println("Reservation Failed for " + customerName
                        + " - Invalid room type: " + roomType);
                continue;
            }

            if (inventory.get(roomType) <= 0) {
                System.out.println("Reservation Failed for " + customerName
                        + " - No " + roomType + " rooms available.");
                continue;
            }

            String roomId = generateRoomId(roomType);

            allocatedRooms.get(roomType).add(roomId);
            usedRoomIds.add(roomId);

            inventory.put(roomType, inventory.get(roomType) - 1);

            System.out.println("\nReservation Confirmed");
            System.out.println("Customer: " + customerName);
            System.out.println("Room Type: " + roomType);
            System.out.println("Allocated Room ID: " + roomId);
        }

        displayInventory();
    }

    private String generateRoomId(String roomType) {
        String prefix = roomType.substring(0, 2).toUpperCase();
        String roomId;

        do {
            roomId = prefix + String.format("%03d", roomCounter++);
        } while (usedRoomIds.contains(roomId));

        return roomId;
    }

    public void displayInventory() {
        System.out.println("\n=== Remaining Room Inventory ===");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("================================");
    }

    public void displayAllocatedRooms() {
        System.out.println("\n=== Allocated Room Details ===");

        for (Map.Entry<String, Set<String>> entry : allocatedRooms.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("================================");
    }
}

public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v6.1 ===");

        RoomAllocationServiceUC6 allocationService =
                new RoomAllocationServiceUC6();

        allocationService.addBookingRequest(
                new BookingRequestUC6("Arun", "Standard"));

        allocationService.addBookingRequest(
                new BookingRequestUC6("Priya", "Deluxe"));

        allocationService.addBookingRequest(
                new BookingRequestUC6("Rahul", "Standard"));

        allocationService.addBookingRequest(
                new BookingRequestUC6("Meena", "Suite"));

        allocationService.addBookingRequest(
                new BookingRequestUC6("Kiran", "Standard"));

        allocationService.addBookingRequest(
                new BookingRequestUC6("Divya", "Suite"));

        allocationService.processBookings();
        allocationService.displayAllocatedRooms();
    }
}
