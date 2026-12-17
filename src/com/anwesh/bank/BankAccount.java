package com.anwesh.bank;

public class BankAccount {
    double balance = 0;

    void depositMoney(double amount) {
        balance = balance + amount;
    }

    void withdrawMoney(double amount) {
        balance = balance - amount;
    }

    void displayBalance() {
        System.out.println("Total available balance in the bank account is : " + balance);


    }

    public static void main(String[] args) {
        BankAccount obj = new BankAccount();
        obj.depositMoney(1000);
        obj.withdrawMoney(500);
        obj.displayBalance();

    }
}

