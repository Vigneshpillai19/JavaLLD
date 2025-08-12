package designpatterns.adapter.thirdparty;

public class YesBankAPI {
    public double getBalance(String accountNumber, int pin){
        return 100.0;
    }

    public int transferMoney(String fromAccount, String toAccount, int pin, double amount){
        return 1;
    }

    public int registerAccount(String accountNumber, int otp, int pin){
        return 1;
    }
}
