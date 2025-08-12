package designpatterns.decorator;

public class Steering implements Car{
    private Car car;

    public Steering(Car car){
        this.car = car;
    }
    @Override
    public int getCost() {
        return 50 + (car != null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Steering" + (car != null ? ", " + car.getDescription() : "");
    }
}
