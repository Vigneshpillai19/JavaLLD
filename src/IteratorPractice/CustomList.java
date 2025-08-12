package IteratorPractice;

import java.util.Iterator;

public class CustomList implements Iterable<Integer> {
    private int[] arr;

    public CustomList(int[] arr){
        this.arr = arr;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new CustomIterator(this.arr);
    }

    public int[] getArr() {
        return arr;
    }

    public void setArr(int[] arr) {
        this.arr = arr;
    }
}
