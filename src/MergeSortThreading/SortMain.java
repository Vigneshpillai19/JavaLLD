package MergeSortThreading;

import MergeSortThreading.Sort;

public class SortMain {
    public static void main(String[] args) {
        int[] arr = {10,9,8,7,6,5,4,3,2,1};

        Sort s = new Sort(0, arr.length-1, arr);
        Thread t1 = new Thread(s);
        t1.start();

        try{
            t1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        for(int num: arr){
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Main Thread Finished Successfully");
    }
}
