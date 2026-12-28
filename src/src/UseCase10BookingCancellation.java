
import java.util.*;

class BookingUC10 {
    private final String bookingId;
    private final String roomType;
    private final String roomId;
    private boolean active;

    public BookingUC10(String bookingId, String roomType, String roomId) {
        this.bookingId = bookingId;
        this.roomType = roomType;
        this.roomId = roomId;
        this.active = true;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getRoomId() {
        return roomId;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        active = false;
    }
}

class BookingCancellationServiceUC10 {

    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    private final Map<String, Queue<String>> roomPool =
            new LinkedHashMap<>();

    private final Map<String, BookingUC10> bookings =
            new LinkedHashMap<>();

    private final Stack<String> rollbackStack = new Stack<>();

    public BookingCancellationServiceUC10() {
        initializeInventory();
    }

    private void initializeInventory() {

        inventory.put("Single", 2);
        inventory.put("Double", 2);

        roomPool.put("Single",
                new LinkedList<>(Arrays.asList("S1", "S2")));

        roomPool.put("Double",
                new LinkedList<>(Arrays.asList("D1", "D2")));
    }

    public void bookRoom(String bookingId, String roomType) {

        if (bookingId == null || bookingId.isBlank()) {
            System.out.println("Booking failed: Invalid booking ID.");
            return;
        }

        if (roomType == null || roomType.isBlank()) {
            System.out.println("Booking failed: Invalid room type.");
            return;
        }

        if (bookings.containsKey(bookingId)) {
            System.out.println("Booking failed: Duplicate booking ID.");
            return;
        }

        if (!inventory.containsKey(roomType)) {
            System.out.println("Booking failed: Unknown room type.");
            return;
        }

        if (inventory.get(roomType) <= 0
                || roomPool.get(roomType).isEmpty()) {
            System.out.println("No rooms available for type: " + roomType);
            return;
        }

        String roomId = roomPool.get(roomType).poll();

        inventory.put(roomType, inventory.get(roomType) - 1);

        BookingUC10 booking =
                new BookingUC10(bookingId, roomType, roomId);

        bookings.put(bookingId, booking);

        System.out.println("Booking successful: "
                + bookingId + " -> Room " + roomId);
    }

    public void cancelBooking(String bookingId) {

        System.out.println("\nAttempting cancellation for: " + bookingId);

        if (bookingId == null || !bookings.containsKey(bookingId)) {
            System.out.println(
                    "Cancellation failed: Booking does not exist.");
            return;
        }

        BookingUC10 booking = bookings.get(bookingId);

        if (!booking.isActive()) {
            System.out.println(
                    "Cancellation failed: Booking already cancelled.");
            return;
        }

        String roomType = booking.getRoomType();
        String roomId = booking.getRoomId();

        // Restore the room to the available room pool.
        roomPool.get(roomType).offer(roomId);

        // Increase available inventory.
        inventory.put(roomType, inventory.get(roomType) + 1);

        // Record the cancellation in the rollback stack.
        rollbackStack.push(roomId);

        // Update booking status.
        booking.cancel();

        System.out.println(
                "Cancellation successful for booking: " + bookingId);

        System.out.println("Room released: " + roomId);
    }

    public void displayState() {

        System.out.println("\n=== Current Room Inventory ===");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(
                    entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n=== Available Room Pools ===");

        for (Map.Entry<String, Queue<String>> entry
                : roomPool.entrySet()) {

            System.out.println(
                    entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n=== Booking Records ===");

        if (bookings.isEmpty()) {
            System.out.println("No booking records found.");
        }

        for (BookingUC10 booking : bookings.values()) {
            System.out.println(
                    booking.getBookingId()
                    + " | Room: " + booking.getRoomId()
                    + " | Active: " + booking.isActive()
            );
        }

        System.out.println("\n=== Rollback Stack ===");
        System.out.println(rollbackStack);

        System.out.println("==============================");
    }
}

public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v10.1 ===");

        BookingCancellationServiceUC10 service =
                new BookingCancellationServiceUC10();

        // Create bookings.
        service.bookRoom("B101", "Single");
        service.bookRoom("B102", "Double");
        service.bookRoom("B103", "Single");

        System.out.println("\n--- Before Cancellation ---");
        service.displayState();

        // Cancel a booking.
        service.cancelBooking("B101");

        // Attempt to cancel the same booking again.
        service.cancelBooking("B101");

        // Try an invalid booking ID.
        service.cancelBooking("B999");

        System.out.println("\n--- After Cancellation ---");
        service.displayState();
    }
}
