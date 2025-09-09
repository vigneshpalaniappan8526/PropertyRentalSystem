package rental;

import java.util.List;
import java.util.ArrayList;

public class Tenant {
    private int tenantId;
    private String name;
    private String contact;
    private double deposit;
    private List<Lease> activeLeases;

    public Tenant(int tenantId, String name, String contact, double deposit) {
        this.tenantId = tenantId;
        this.name = name;
        this.contact = contact;
        this.deposit = deposit;
        this.activeLeases = new ArrayList<>();
    }

    // Getters
    public int getTenantId() { return tenantId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public double getDeposit() { return deposit; }
    public List<Lease> getActiveLeases() { return activeLeases; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setContact(String contact) { this.contact = contact; }
    public void setDeposit(double deposit) { this.deposit = deposit; }

    // Lease management
    public void addLease(Lease lease) { activeLeases.add(lease); }
    public void removeLease(Lease lease) { activeLeases.remove(lease); }

    // Display tenant details
    public void display() {
        System.out.println("Tenant ID: " + tenantId + ", Name: " + name + ", Contact: " + contact + ", Deposit: " + deposit);
        if (!activeLeases.isEmpty()) {
            System.out.println("Active Leases:");
            for (Lease lease : activeLeases) {
                lease.display();
            }
        }
    }
}
