package designpatterns.adapter.thirdparty;

public class KotakBankAPI {
    public String getBalance(long accountNumber, int pin){
        return "100.0";
    }

    public int transferMoney(long fromAccount, long toAccount, int pin, double amount){
        return 1;
    }

    public int registerAccount(long accountNumber, int otp, int pin){
        return 1;
    }
}
