package designpatterns.decorator;

public class Main {
    public static void main(String[] args) {
        Car car = new Engine(
                    new FuelTank(
                        new Battery(
                            new Transmitter(
                                new Wheels(
                                    new Steering(
                                        new Chassis(5000)))))));

        System.out.println("Car Cost: " + car.getCost());
        System.out.println("Car Description: " + car.getDescription());
    }
}
