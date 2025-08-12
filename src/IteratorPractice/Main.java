package IteratorPractice;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};

        CustomList cl = new CustomList(arr);

        for(int num: cl){
            System.out.println(num);
        }
    }
}
