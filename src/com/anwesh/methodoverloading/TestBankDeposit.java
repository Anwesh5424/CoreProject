package com.anwesh.methodoverloading;

public class TestBankDeposit {
    public static void main(String[] args) {
        BankingDepositSystem bankingDepositSystem = new BankingDepositSystem();
        bankingDepositSystem.deposit(1000);
        bankingDepositSystem.deposit(2000.5);
        bankingDepositSystem.deposit(4000, 45678);
        bankingDepositSystem.displayTotalDeposit();


    }

}
