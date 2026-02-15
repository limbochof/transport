public class Truck implements IVehicle {
    private double capacity;
    private int axles;

    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Truck with " + axles + " axles is driving.");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling truck for " + capacity + " tons.");
    }
}