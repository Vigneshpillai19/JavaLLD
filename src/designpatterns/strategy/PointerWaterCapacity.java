package designpatterns.strategy;

public class PointerWaterCapacity implements CalculateWaterCapacity{
    private static PointerWaterCapacity instance = null;

    private PointerWaterCapacity(){}

    public static PointerWaterCapacity getInstance(){
        if(instance == null){
            synchronized (PointerWaterCapacity.class){
                if(instance == null){
                    instance = new PointerWaterCapacity();
                }
            }
        }
        return instance;
    }
    @Override
    public int getTotalWaterCapacity(int[] arr) {
        int left = 0, right = arr.length-1;
        int totalCapacity = 0, left_max = arr[left++], right_max = arr[right--];

        while(left<=right){
            if(arr[left]<=arr[right]){
                left_max = Math.max(left_max, arr[left]);
                totalCapacity += (left_max-arr[left]);
                left++;
            }else{
                right_max = Math.max(right_max, arr[right]);
                totalCapacity += (right_max-arr[right]);
                right--;
            }
        }

        return totalCapacity;
    }
}
