package designpatterns.adapter;

import designpatterns.adapter.thirdparty.KotakBankAPI;

public class KotakBankAdapter implements BankAPI{
    private final KotakBankAPI kotakBankApi;

    public KotakBankAdapter(){
        this.kotakBankApi = new KotakBankAPI();
    }
    @Override
    public double getBalance(long accountNumber, int pin) {
        String balance = this.kotakBankApi.getBalance(accountNumber, pin);
        return Double.parseDouble(balance);
    }

    @Override
    public int transferMoney(long fromAccount, long toAccount, int pin, double amount) {
        return this.kotakBankApi.transferMoney(fromAccount, toAccount, pin, amount);
    }

    @Override
    public int registerAccount(long accountNumber, int otp, int pin) {
        return this.kotakBankApi.registerAccount(accountNumber, otp, pin);
    }
}
