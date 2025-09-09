package rental;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class RentalService {
    private List<Property> properties;
    private List<Tenant> tenants;
    private List<Lease> leases;

    public RentalService() {
        properties = new ArrayList<>();
        tenants = new ArrayList<>();
        leases = new ArrayList<>();
    }

    // Add properties & tenants
    public void addProperty(Property p) { properties.add(p); }
    public void addTenant(Tenant t) { tenants.add(t); }

    // List all properties
    public void listProperties() {
        for(Property p : properties) {
            p.display();
            System.out.println("Maintenance Charge: " + p.maintenanceCharge());
            System.out.println("-------------");
        }
    }

    // Lease property
    public Lease leaseProperty(int leaseId, int propertyId, int tenantId, LocalDate start, LocalDate end, String cycle) {
        Property prop = properties.stream().filter(p -> p.getPropertyId() == propertyId && !p.isRented()).findFirst().orElse(null);
        Tenant ten = tenants.stream().filter(t -> t.getTenantId() == tenantId).findFirst().orElse(null);

        if(prop != null && ten != null) {
            Lease lease = new Lease(leaseId, prop, ten, start, end, cycle);
            prop.setStatus(true);
            ten.addLease(lease);
            leases.add(lease);
            return lease;
        }
        return null;
    }

    // Collect Rent (Method Overloading)
    public void collectRent(Lease lease) {
        System.out.println("Collected full rent of " + lease.getProperty().getRent() + " from " + lease.getTenant().getName());
    }

    public void collectRent(Lease lease, double amount) {
        System.out.println("Collected partial rent of " + amount + " from " + lease.getTenant().getName());
    }

    public void collectRent(Lease lease, double amount, double lateFee) {
        System.out.println("Collected " + amount + " with late fee " + lateFee + " from " + lease.getTenant().getName());
    }

    // Generate Monthly Income Report
    public void generateIncomeReport() {
        double total = 0;
        for(Lease l : leases) {
            if(l.isActive()) total += l.getProperty().getRent();
        }
        System.out.println("Monthly Income: " + total);
    }

    // Generate Occupancy Report
    public void generateOccupancyReport() {
        long rented = properties.stream().filter(p -> p.isRented()).count();
        System.out.println("Total Properties: " + properties.size() + ", Occupied: " + rented + ", Available: " + (properties.size() - rented));
    }
}
