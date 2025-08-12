import InheritancePractice.*;

import javax.swing.*;
import java.sql.SQLOutput;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        /*
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        switch(ch) {
            case 'a', 'e', 'i', 'o', 'u' -> {
                System.out.println("Vowel");
            }
            default -> System.out.println("Consonant");
        }

        // Count Digits of a number
        int num = sc.nextInt();
        int digitCount = 0;
        while(num>0){
            digitCount += 1;
            num /= 10;
        }
        System.out.println("Total Digits: " + digitCount);

        */

        System.out.println("Number of Cores: " + Runtime.getRuntime().availableProcessors());

        int num1 = 1;
        int num2 = ++num1;
        System.out.println(num1 + " " + num2);
    }
}