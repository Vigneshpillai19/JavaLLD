package designpatterns.adapter;

public class Main {
    public static void main(String[] args) {
        Phonepe phonepe = new Phonepe(new KotakBankAdapter());
        phonepe = new Phonepe(new YesBankAdapter());
    }
}
