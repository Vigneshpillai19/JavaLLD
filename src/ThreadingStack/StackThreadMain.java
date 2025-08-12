package ThreadingStack;

import ThreadingPractice.Stack;

public class StackThreadMain {
    public static void main(String[] args){
        Stack st = new Stack();

        Thread t1 = new Thread(() -> {
            // Pushing Elements into stack
            for(int i=0; i<10000; i++){
                st.push(i);
            }
        });

        Thread t2 = new Thread(() -> {
            // Popping Elements from stack
            for(int i=0; i<10000; i++){
                st.pop();
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Main Thread Executed Successfully");
    }
}
