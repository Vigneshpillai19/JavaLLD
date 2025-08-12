package designpatterns.decorator;

public class Wheels implements Car{
    private Car car;

    public Wheels(Car car){
        this.car = car;
    }

    @Override
    public int getCost() {
        return 5000 + (car!=null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Wheels" + (car!=null ? ", " + car.getDescription() : "");
    }
}
