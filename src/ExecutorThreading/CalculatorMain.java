package ExecutorThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CalculatorMain {
    public static void main(String[] args) {
        int final_mrp;
        double final_discount;

        MrpCalculator mc = new MrpCalculator(200);
        DiscountCalculator dc = new DiscountCalculator(2);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        Future<Integer> mrp = executor.submit(mc);
        Future<Double> discount = executor.submit(dc);

        try {
            final_mrp = mrp.get();
            final_discount = discount.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Final Price: " + (1-final_discount)*final_mrp);

        executor.shutdown();
    }
}
