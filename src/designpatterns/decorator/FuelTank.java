package designpatterns.decorator;

public class FuelTank implements Car{
    private Car car;

    public FuelTank(Car car){
        this.car = car;
    }

    @Override
    public int getCost() {
        return 4500 + (car!=null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "FuelTank" + (car!=null ? (", " + car.getDescription()) : "");
    }
}
