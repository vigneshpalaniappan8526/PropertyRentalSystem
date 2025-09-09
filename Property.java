package rental;

public class Property {
    protected int propertyId;
    protected String address;
    protected String type; // Apartment or House
    protected double rent;
    protected boolean status; // true = rented, false = available

    public Property(int propertyId, String address, String type, double rent) {
        this.propertyId = propertyId;
        this.address = address;
        this.type = type;
        this.rent = rent;
        this.status = false;
    }

    // Getters and Setters
    public int getPropertyId() { return propertyId; }
    public String getAddress() { return address; }
    public String getType() { return type; }
    public double getRent() { return rent; }
    public boolean isRented() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    // Methods
    public void display() {
        System.out.println("Property ID: " + propertyId + ", Address: " + address +
                ", Type: " + type + ", Rent: " + rent + ", Status: " + (status ? "Rented" : "Available"));
    }

    public double maintenanceCharge() {
        return 100.0;
    }
}
