import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Select vehicle type: 1 - Car, 2 - Motorcycle, 3 - Truck, 4 - Bus");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Brand: "); String b = scanner.nextLine();
                System.out.print("Model: "); String m = scanner.nextLine();
                System.out.print("Fuel: "); String f = scanner.nextLine();
                factory = new CarFactory(b, m, f);
                break;
            case "2":
                System.out.print("Type: "); String t = scanner.nextLine();
                System.out.print("Volume: "); int v = Integer.parseInt(scanner.nextLine());
                factory = new MotorcycleFactory(t, v);
                break;
            case "3":
                System.out.print("Capacity: "); double c = Double.parseDouble(scanner.nextLine());
                System.out.print("Axles: "); int a = Integer.parseInt(scanner.nextLine());
                factory = new TruckFactory(c, a);
                break;
            case "4":
                System.out.print("Passenger capacity: "); int p = Integer.parseInt(scanner.nextLine());
                factory = new BusFactory(p);
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        IVehicle vehicle = factory.createVehicle();
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}