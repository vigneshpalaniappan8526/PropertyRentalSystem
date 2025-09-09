package rental;

public class House extends Property {
    private int gardenSize; // in sq meters
    private boolean hasGarage;

    public House(int propertyId, String address, double rent, int gardenSize, boolean hasGarage) {
        super(propertyId, address, "House", rent);
        this.gardenSize = gardenSize;
        this.hasGarage = hasGarage;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Garden Size: " + gardenSize + " sq.m, Garage: " + hasGarage);
    }

    @Override
    public double maintenanceCharge() {
        return 120.0 + gardenSize * 0.5;
    }
}
