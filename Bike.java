public class Bike implements Transport {

    private int speed;

    public Bike(int speed) {
        this.speed = speed;
    }

    @Override
    public void move() {
        System.out.println("Bike is riding");
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
