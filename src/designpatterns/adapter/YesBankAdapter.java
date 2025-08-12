package designpatterns.adapter;

import designpatterns.adapter.thirdparty.YesBankAPI;

public class YesBankAdapter implements BankAPI{
    private final YesBankAPI yesBankApi;

    public YesBankAdapter(){
        this.yesBankApi = new YesBankAPI();
    }
    @Override
    public double getBalance(long accountNumber, int pin) {
        return this.yesBankApi.getBalance(String.valueOf(accountNumber), pin);
    }

    @Override
    public int transferMoney(long fromAccount, long toAccount, int pin, double amount) {
        return this.yesBankApi.transferMoney(
                    String.valueOf(fromAccount),
                    String.valueOf(toAccount),
                    pin,
                    amount);
    }

    @Override
    public int registerAccount(long accountNumber, int otp, int pin) {
        return this.yesBankApi.registerAccount(
                    String.valueOf(accountNumber),
                    otp,
                    pin);
    }
}
