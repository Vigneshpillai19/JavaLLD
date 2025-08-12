package sgtInterview;

import java.util.Scanner;

public class Main {

    public static long findFactorialRecur(int num){
        if(num<2){
            return 1L;
        }
        return num * findFactorialRecur(num-1);
    }
    public static long findFactorialLoop(int num){
        long fact = 1L;
        for(int i=2; i<=num; i++){
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) throws IllegalArgumentException{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int inp = sc.nextInt();

        if(inp<0){
            throw new IllegalArgumentException("Factorial of negative number cannot exist...");
        }

        System.out.println("Factorial Using Loop: " + findFactorialLoop(inp));
        System.out.println("Factorial Using Recursion: " + findFactorialRecur(inp));

    }
}
