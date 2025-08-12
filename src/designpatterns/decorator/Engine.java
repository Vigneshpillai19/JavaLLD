package designpatterns.decorator;

public class Engine implements Car{
    private Car car;

    public Engine(Car car){
        this.car = car;
    }

    @Override
    public int getCost() {
        return 10000 + (car!=null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Engine" + (car!=null ? (", " + car.getDescription()) : "");
    }
}
