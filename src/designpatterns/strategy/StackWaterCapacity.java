package designpatterns.strategy;

import java.util.Stack;

public class StackWaterCapacity implements CalculateWaterCapacity{
    private static StackWaterCapacity instance = null;

    private StackWaterCapacity(){}

    public static StackWaterCapacity getInstance(){
        if(instance == null){
            synchronized (StackWaterCapacity.class){
                if(instance == null){
                    instance = new StackWaterCapacity();
                }
            }
        }
        return instance;
    }
    @Override
    public int getTotalWaterCapacity(int[] arr) {
        int[] l_max = new int[arr.length];
        int[] r_max = new int[arr.length];

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<arr.length; i++){
            while(!st.empty() && st.peek()<arr[i]){
                st.pop();
            }
            if(st.empty()){
                l_max[i] = arr[i];
            }else{
                l_max[i] = st.peek();
            }

            st.push(arr[i]);
        }

        st = new Stack<>();
        for(int i=arr.length-1; i>=0; i--){
            while(!st.empty() && st.peek()>arr[i]){
                st.pop();
            }
            if(st.empty()){
                r_max[i] = arr[i];
            }else{
                r_max[i] = st.peek();
            }

            st.push(arr[i]);
        }

        int totalCapacity = 0;
        for(int i=0; i<arr.length; i++){
            totalCapacity += (arr[i]-Math.min(l_max[i], r_max[i]));
        }

        /*
        for(int num: l_max){
            System.out.print(num + " ");
        }
        System.out.println();
        for(int num: r_max){
            System.out.print(num + " ");
        }
        System.out.println();
        for(int num: arr){
            System.out.print(num + " ");
        }
        System.out.println();
         */
        return totalCapacity;
    }
}
