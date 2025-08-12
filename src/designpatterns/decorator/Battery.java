package designpatterns.decorator;

public class Battery implements Car{
    private Car car;

    public Battery(Car car){
        this.car = car;
    }

    @Override
    public int getCost() {
        return 2500 + (car!=null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Battery" + (car!=null ? (", " + car.getDescription()) : "");
    }
}
