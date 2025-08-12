package designpatterns.decorator;

public class Chassis implements Car{
    private Car car;
    private int cost;
    public Chassis(Car car){
        this.car = car;
    }

    public Chassis(int cost){
        this.cost = cost;
    }
    @Override
    public int getCost() {
        return this.cost + (car != null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Chassis" + (car != null ? (", " + car.getDescription()) : "");
    }
}
