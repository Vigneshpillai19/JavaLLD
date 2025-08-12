package designpatterns.decorator;

public class Transmitter implements Car{
    private Car car;

    public Transmitter(Car car){
        this.car = car;
    }

    @Override
    public int getCost() {
        return 3000 + (car!=null ? car.getCost() : 0);
    }

    @Override
    public String getDescription() {
        return "Transmitter" + (car!=null ? (", " + car.getDescription()) : "");
    }
}
