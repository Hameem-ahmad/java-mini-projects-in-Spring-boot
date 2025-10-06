package com.billa.ahmad.atm;

public class AtmService {

    private Account account;

    public AtmService() {
        this.account = new Account(1234, 1000.0);
    }

    public boolean checkPin(int pinn) {
        return account.getPin() == pinn;
    }

    public double checkBalance() {
        return account.getBalance();
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            account.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        return account.withdraw(amount);
    }
}
