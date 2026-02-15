public class Car implements Transport {

    private int speed;

    public Car(int speed) {
        this.speed = speed;
    }

    @Override
    public void move() {
        System.out.println("Car is driving");
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
