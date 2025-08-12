package designpatterns.adapter;

public interface BankAPI {
    public double getBalance(long accountNumber, int pin);

    public int transferMoney(long fromAccount, long toAccount, int pin, double amount);

    public int registerAccount(long accountNumber, int otp, int pin);
}