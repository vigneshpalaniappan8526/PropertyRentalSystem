package rental;

import java.time.LocalDate;

public class Lease {
    private int leaseId;
    private Property property;
    private Tenant tenant;
    private LocalDate startDate;
    private LocalDate endDate;
    private String rentCycle;
    private boolean status; // true = active, false = terminated

    public Lease(int leaseId, Property property, Tenant tenant, LocalDate startDate, LocalDate endDate, String rentCycle) {
        this.leaseId = leaseId;
        this.property = property;
        this.tenant = tenant;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentCycle = rentCycle;
        this.status = true;
    }

    public void display() {
        System.out.println("Lease ID: " + leaseId + ", Property ID: " + property.getPropertyId() +
                ", Tenant: " + tenant.getName() + ", Start: " + startDate + ", End: " + endDate +
                ", Rent Cycle: " + rentCycle + ", Status: " + (status ? "Active" : "Terminated"));
    }

    public Tenant getTenant() { return tenant; }
    public Property getProperty() { return property; }
    public boolean isActive() { return status; }

    public void terminateLease() {
        status = false;
        property.setStatus(false);
        tenant.removeLease(this);
    }
}
