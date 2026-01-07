package dayFour;

public class Bike implements Vehicles{
    @Override
    public void start() {
        System.out.println("Bike is started");
    }

    @Override
    public void stop() {
        System.out.println("Bike is stopped");
    }
}
