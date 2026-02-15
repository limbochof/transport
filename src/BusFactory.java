public class BusFactory extends VehicleFactory {
    private int passengers;

    public BusFactory(int passengers) {
        this.passengers = passengers;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengers);
    }
}