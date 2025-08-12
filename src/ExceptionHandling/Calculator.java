package ExceptionHandling;

public class Calculator {
    public void divide(int a, int b) throws ArithmeticException{
        if(b== 0){
            throw new ArithmeticException("Denominator is 0");
        }

        System.out.println(a/b);
    }

    public void calculate(int a, int b) throws ArithmeticException, ArrayIndexOutOfBoundsException{
        try{
            this.divide(a, b);
        } catch(ArithmeticException ae){
            System.out.println("Calculate: " + ae.getMessage());
            throw ae;
        }finally {
            System.out.println("Finally Executed");
            throw new ArrayIndexOutOfBoundsException("Custom Exception");
        }
    }
}
