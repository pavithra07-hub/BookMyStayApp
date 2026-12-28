
import java.util.*;

class AddOnServiceUC7 {
    private final String name;
    private final double cost;

    public AddOnServiceUC7(String name, double cost) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Service name cannot be empty.");
        }

        if (!Double.isFinite(cost) || cost < 0) {
            throw new IllegalArgumentException("Invalid service cost.");
        }

        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }
}

class ServiceManagerUC7 {

    private final Map<String, List<AddOnServiceUC7>> reservationServices =
            new HashMap<>();

    public void addService(String reservationId, AddOnServiceUC7 service) {

        if (reservationId == null || reservationId.isBlank()) {
            throw new IllegalArgumentException("Reservation ID cannot be empty.");
        }

        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null.");
        }

        reservationServices
                .computeIfAbsent(reservationId, key -> new ArrayList<>())
                .add(service);

        System.out.println(service.getName()
                + " added to reservation " + reservationId);
    }

    public double calculateAdditionalCost(String reservationId) {

        List<AddOnServiceUC7> services =
                reservationServices.get(reservationId);

        if (services == null) {
            return 0.0;
        }

        double total = 0;

        for (AddOnServiceUC7 service : services) {
            total += service.getCost();
        }

        return total;
    }

    public void showServices(String reservationId) {

        List<AddOnServiceUC7> services =
                reservationServices.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No services selected.");
            return;
        }

        System.out.println("\n=== Additional Services ===");
        System.out.println("Reservation ID: " + reservationId);

        for (AddOnServiceUC7 service : services) {
            System.out.printf("%s - $%.2f%n",
                    service.getName(), service.getCost());
        }

        System.out.printf("Total Additional Cost: $%.2f%n",
                calculateAdditionalCost(reservationId));

        System.out.println("===========================\n");
    }
}

public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v7.1 ===");

        ServiceManagerUC7 manager = new ServiceManagerUC7();

        String reservationId = "RES101";

        manager.addService(reservationId,
                new AddOnServiceUC7("Breakfast", 15));

        manager.addService(reservationId,
                new AddOnServiceUC7("Airport Pickup", 25));

        manager.addService(reservationId,
                new AddOnServiceUC7("Spa Access", 40));

        manager.showServices(reservationId);
    }
}
