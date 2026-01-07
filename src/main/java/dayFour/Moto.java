package dayFour;

public class Moto implements Vehicles{
    @Override
    public void start() {
        System.out.println("Moto started");
    }

    @Override
    public void stop() {
        System.out.println("Moto stooped");
    }
}
