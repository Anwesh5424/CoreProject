package com.anwesh.bank;

public class BankWithdrawal {
    void checkWithdrawal(double balance, double amount) {

        if (balance > amount) {
            System.out.println("Withdrawal allowed");
        } else {
            System.out.println("Insufficient balance");
        }

    }

    public static void main(String[] args) {
        BankWithdrawal obj = new BankWithdrawal();
        obj.checkWithdrawal(2000, 500);

    }
}
