
import java.util.*;

class ReservationUC8 {
    private final String reservationId;
    private final String guestName;
    private final String roomType;

    public ReservationUC8(String reservationId, String guestName,
                          String roomType) {

        if (reservationId == null || reservationId.isBlank()) {
            throw new IllegalArgumentException("Reservation ID cannot be empty.");
        }

        if (guestName == null || guestName.isBlank()) {
            throw new IllegalArgumentException("Guest name cannot be empty.");
        }

        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type cannot be empty.");
        }

        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

class BookingHistoryUC8 {

    private final List<ReservationUC8> history = new ArrayList<>();

    public void addReservation(ReservationUC8 reservation) {

        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null.");
        }

        for (ReservationUC8 existing : history) {
            if (existing.getReservationId()
                    .equals(reservation.getReservationId())) {
                throw new IllegalArgumentException(
                        "Duplicate reservation ID: "
                                + reservation.getReservationId());
            }
        }

        history.add(reservation);
    }

    public List<ReservationUC8> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(history));
    }

    public int getTotalBookings() {
        return history.size();
    }
}

class BookingReportServiceUC8 {

    public void displayAllBookings(List<ReservationUC8> list) {

        System.out.println("\n=== Booking History ===");

        if (list.isEmpty()) {
            System.out.println("No booking records found.");
            return;
        }

        for (ReservationUC8 reservation : list) {
            System.out.println(
                    "Reservation ID: " + reservation.getReservationId()
                    + ", Guest: " + reservation.getGuestName()
                    + ", Room Type: " + reservation.getRoomType()
            );
        }
    }

    public void generateSummary(List<ReservationUC8> list) {

        Map<String, Integer> roomTypeCount = new LinkedHashMap<>();

        for (ReservationUC8 reservation : list) {
            String roomType = reservation.getRoomType();

            roomTypeCount.put(
                    roomType,
                    roomTypeCount.getOrDefault(roomType, 0) + 1
            );
        }

        System.out.println("\n=== Booking Summary Report ===");

        if (list.isEmpty()) {
            System.out.println("No bookings available for summary.");
            return;
        }

        for (Map.Entry<String, Integer> entry : roomTypeCount.entrySet()) {
            System.out.println(
                    entry.getKey() + " Rooms Booked: " + entry.getValue()
            );
        }

        System.out.println("Total Bookings: " + list.size());
        System.out.println("==============================");
    }
}

public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v8.1 ===");

        BookingHistoryUC8 history = new BookingHistoryUC8();

        history.addReservation(
                new ReservationUC8("RES101", "Arun", "Standard"));

        history.addReservation(
                new ReservationUC8("RES102", "Priya", "Deluxe"));

        history.addReservation(
                new ReservationUC8("RES103", "Rahul", "Suite"));

        history.addReservation(
                new ReservationUC8("RES104", "Meena", "Standard"));

        BookingReportServiceUC8 reportService =
                new BookingReportServiceUC8();

        reportService.displayAllBookings(history.getHistory());
        reportService.generateSummary(history.getHistory());
    }
}
