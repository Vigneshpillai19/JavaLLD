package LambdaFunctions;

public class Main {
    public static void main(String[] args) {
        MathOperation addition = (a, b) -> a+b;
        MathOperation subtraction = (a, b) -> a-b;

        StringOperation strCompare = (a, b) -> a.equals(b) ? 1 : 0;

        calculate(10, 15, (a, b) -> a+b);
        calculate(10, 15, (a, b) -> a-b);
//        calculate(10, 15, (a, b) -> (a, b) -> a.equals(b) ? 1 : 0);
    }

    public static void calculate(int a, int b, MathOperation mathOperationObj){
        System.out.println(mathOperationObj.operate(a, b));
    }

//    public static void calculate(int a, int b, StringOperation stringOperationObj){
//        stringOperationObj.operate(String.valueOf(a), String.valueOf(b));
//    }
}
