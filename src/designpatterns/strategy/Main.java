package designpatterns.strategy;

public class Main {
    public static void main(String[] args) {
        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};

        CalculateWaterCapacity cwc = CapacityCalculatorFactory.getWaterCapacityCalculator("SC");
        System.out.println(cwc.getTotalWaterCapacity(arr));
    }
}
