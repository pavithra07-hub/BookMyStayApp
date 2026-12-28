
import java.util.*;

class InvalidBookingExceptionUC9 extends Exception {
    public InvalidBookingExceptionUC9(String message) {
        super(message);
    }
}

class BookingValidatorUC9 {

    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    public BookingValidatorUC9() {
        inventory.put("Standard", 2);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);
    }

    public void validateAndBook(String guestName, String roomType)
            throws InvalidBookingExceptionUC9 {

        if (guestName == null || guestName.isBlank()) {
            throw new InvalidBookingExceptionUC9(
                    "Guest name cannot be empty.");
        }

        if (roomType == null || roomType.isBlank()) {
            throw new InvalidBookingExceptionUC9(
                    "Room type cannot be empty.");
        }

        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingExceptionUC9(
                    "Invalid Room Type: " + roomType);
        }

        int available = inventory.get(roomType);

        if (available <= 0) {
            throw new InvalidBookingExceptionUC9(
                    "No rooms available for type: " + roomType);
        }

        inventory.put(roomType, available - 1);

        System.out.println("\nBooking Confirmed!");
        System.out.println("Guest: " + guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Remaining " + roomType
                + " rooms: " + inventory.get(roomType));
    }

    public void displayInventory() {
        System.out.println("\n=== Remaining Room Inventory ===");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(
                    entry.getKey() + ": " + entry.getValue());
        }
    }
}

public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v9.1 ===");

        BookingValidatorUC9 validator = new BookingValidatorUC9();

        String[][] bookingRequests = {
                {"Arun", "Standard"},
                {"Priya", "Deluxe"},
                {"Rahul", "Premium"},
                {"Meena", "Suite"},
                {"Kiran", "Standard"},
                {"Divya", "Suite"}
        };

        for (String[] request : bookingRequests) {

            try {
                validator.validateAndBook(request[0], request[1]);

            } catch (InvalidBookingExceptionUC9 e) {
                System.out.println(
                        "\nBooking Failed: " + e.getMessage());
            }
        }

        validator.displayInventory();

        System.out.println(
                "\nSystem continues running safely...");
    }
}
