package IteratorPractice;

import java.util.Iterator;

public class CustomIterator implements Iterator<Integer> {
    private int[] arr;
    private int index;

    public CustomIterator(int[] arr){
        this.arr = arr;
        this.index = 0;
        String s = "";
    }

    @Override
    public boolean hasNext() {
        return this.index != (this.arr.length);
    }

    @Override
    public Integer next() {
        return this.arr[this.index++];
    }
}
