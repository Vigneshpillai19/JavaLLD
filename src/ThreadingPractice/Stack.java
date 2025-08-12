package ThreadingPractice;

public class Stack {
    int[] arr;
    int top;

    final Object lock;

    public Stack() {
        arr = new int[10];
        top = -1;
        lock = new Object();
    }

    public Stack(int size) {
        arr = new int[size];
        top = -1;
        lock = new Object();
    }

    public boolean isFull() {
        return top == arr.length - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean push(int elem) {
        synchronized (lock) {
            if (this.isFull()) {
                return false;
            }

        /*try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/

            this.top++;
            this.arr[this.top] = elem;
            return true;
        }

    }

    public int pop() {
        synchronized (lock) {
            if (this.isEmpty()) {
                return -1;
            }

        /*try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/

            int elem = this.arr[this.top];
            this.arr[this.top] = Integer.MIN_VALUE;
            this.top--;
            System.out.println(Thread.currentThread().getName());
            return elem;
        }
    }
}
