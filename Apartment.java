package rental;

public class Apartment extends Property {
    private boolean hasGym;
    private boolean hasPool;

    public Apartment(int propertyId, String address, double rent, boolean hasGym, boolean hasPool) {
        super(propertyId, address, "Apartment", rent);
        this.hasGym = hasGym;
        this.hasPool = hasPool;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Gym: " + hasGym + ", Pool: " + hasPool);
    }

    @Override
    public double maintenanceCharge() {
        return 150.0;
    }
}
