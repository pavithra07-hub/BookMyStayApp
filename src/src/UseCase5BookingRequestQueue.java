
import java.util.LinkedList;
import java.util.Queue;

class ReservationUC5 {
    private final String guestName;
    private final String roomType;

    public ReservationUC5(String guestName, String roomType) {
        if (guestName == null || guestName.isBlank()) {
            throw new IllegalArgumentException("Guest name cannot be empty.");
        }

        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type cannot be empty.");
        }

        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println(
            "Guest: " + guestName + ", Requested Room: " + roomType
        );
    }
}

class BookingRequestQueueUC5 {
    private final Queue<ReservationUC5> requestQueue = new LinkedList<>();

    public void addRequest(ReservationUC5 reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null.");
        }

        requestQueue.offer(reservation);
        System.out.println("Booking request added successfully.");
    }

    public ReservationUC5 pollRequest() {
        return requestQueue.poll();
    }

    public boolean isEmpty() {
        return requestQueue.isEmpty();
    }

    public int getQueueSize() {
        return requestQueue.size();
    }

    public void displayQueue() {
        System.out.println("\n=== Current Booking Requests ===");

        if (requestQueue.isEmpty()) {
            System.out.println("No pending booking requests.");
        } else {
            for (ReservationUC5 reservation : requestQueue) {
                reservation.displayReservation();
            }
        }

        System.out.println("Pending Requests: " + getQueueSize());
        System.out.println("================================\n");
    }
}

public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {
        System.out.println("=== Book My Stay App v5.1 ===");

        BookingRequestQueueUC5 bookingQueue =
                new BookingRequestQueueUC5();

        ReservationUC5 r1 = new ReservationUC5("Alice", "Single Room");
        ReservationUC5 r2 = new ReservationUC5("Bob", "Suite Room");
        ReservationUC5 r3 = new ReservationUC5("Charlie", "Double Room");

        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        bookingQueue.displayQueue();

        System.out.println("Processing first request...");

        ReservationUC5 processed = bookingQueue.pollRequest();

        if (processed != null) {
            processed.displayReservation();
        } else {
            System.out.println("No booking requests to process.");
        }

        bookingQueue.displayQueue();
    }
}
