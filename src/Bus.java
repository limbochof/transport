public class Bus implements IVehicle {
    private int passengerCapacity;

    public Bus(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void drive() {
        System.out.println("Bus with " + passengerCapacity + " passengers is driving.");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling bus at the station.");
    }
}