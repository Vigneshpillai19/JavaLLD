package designpatterns.strategy;

public class CapacityCalculatorFactory {
    static BFWaterCapacity bf = BFWaterCapacity.getInstance();
    static StackWaterCapacity sc = StackWaterCapacity.getInstance();
    static PointerWaterCapacity pc = PointerWaterCapacity.getInstance();

    public static CalculateWaterCapacity getWaterCapacityCalculator(String mode){
        return switch (mode){
            case "BF" -> bf;
            case "SC" -> sc;
            case "PC" -> pc;
            default -> bf;
        };
    }
}
