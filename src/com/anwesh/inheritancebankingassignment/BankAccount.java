package com.anwesh.inheritancebankingassignment;

public class BankAccount {
    int accountNumber;
    String customerName;
    double balance;

    void display() {
        System.out.println("Savings Account Details ");
        System.out.println("Account Number : "+ accountNumber);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Balance : " + balance);
    }

    public BankAccount(int accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }
}
