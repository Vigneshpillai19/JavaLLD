package designpatterns.adapter;

public class Phonepe {
    private final BankAPI bankAPI;

    public Phonepe(BankAPI bankAPI){
        this.bankAPI = bankAPI;
    }

    public BankAPI getBankAPI() {
        return bankAPI;
    }
}
