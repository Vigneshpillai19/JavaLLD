package RaceCondition;

public class Counter{
    private int count;

    public Counter(int count){
        this.count = count;
    }

    public /*synchronized*/ void addCount(){
        this.count += 1;
    }

    public /*synchronized*/ void subtractCount(){
        this.count -= 1;
    }

    public int getCount(){
        return this.count;
    }
}
