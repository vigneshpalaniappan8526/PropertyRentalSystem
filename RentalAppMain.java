package rental;

import java.time.LocalDate;

public class RentalAppMain {
    public static void main(String[] args) {
        RentalService service = new RentalService();

        // Add properties
        service.addProperty(new Apartment(1, "123 Main St", 1500, true, false));
        service.addProperty(new House(2, "456 Oak Rd", 2500, 50, true));

        // Add tenants
        service.addTenant(new Tenant(1, "Alice", "1234567890", 500));
        service.addTenant(new Tenant(2, "Bob", "0987654321", 700));

        // List properties
        System.out.println("=== Property List ===");
        service.listProperties();

        // Create leases
        Lease lease1 = service.leaseProperty(1, 1, 1, LocalDate.of(2025, 9, 1), LocalDate.of(2026, 8, 31), "Monthly");
        Lease lease2 = service.leaseProperty(2, 2, 2, LocalDate.of(2025, 9, 1), LocalDate.of(2026, 8, 31), "Monthly");

        // Collect rents
        System.out.println("\n=== Rent Collection ===");
        service.collectRent(lease1);
        service.collectRent(lease2, 2000);
        service.collectRent(lease2, 2000, 100);

        // Generate Reports
        System.out.println("\n=== Reports ===");
        service.generateIncomeReport();
        service.generateOccupancyReport();

        // Terminate a lease
        lease1.terminateLease();
        System.out.println("\nAfter terminating Lease 1:");
        service.generateOccupancyReport();
    }
}
