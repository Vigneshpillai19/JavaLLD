package designpatterns.strategy;

public class BFWaterCapacity implements CalculateWaterCapacity{
    private static BFWaterCapacity instance = null;

    private BFWaterCapacity(){}

    public static BFWaterCapacity getInstance(){
        if(instance == null){
            synchronized (BFWaterCapacity.class){
                if(instance == null){
                    instance = new BFWaterCapacity();
                }
            }
        }
        return instance;
    }

    @Override
    public int getTotalWaterCapacity(int[] arr) {
        int totalCapacity = 0;

        for(int i=0; i<arr.length; i++){
            int left_max = arr[i];
            for(int j=i-1; j>=0; j--){
                left_max = Math.max(left_max, arr[j]);
            }

            int right_max = arr[i];
            for(int j=i+1; j<arr.length; j++){
                right_max = Math.max(right_max, arr[j]);
            }
            totalCapacity += (Math.min(left_max, right_max)-arr[i]);
        }

        return totalCapacity;
    }
}
