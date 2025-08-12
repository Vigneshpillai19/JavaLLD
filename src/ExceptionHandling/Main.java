package ExceptionHandling;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        Scanner sc = null;
        try{
            sc = new Scanner(System.in);
            c.calculate(10, 0);
        }catch(Exception ae){
            System.out.println("Main: " + ae.getMessage());
        } finally {
            System.out.println("SC: " + sc);
            sc.close();
            System.out.println("SC: " + sc);
        }
    }
}
