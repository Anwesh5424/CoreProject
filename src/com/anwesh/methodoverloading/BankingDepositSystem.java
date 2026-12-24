package com.anwesh.methodoverloading;

// Part 1: Method Overloading
//1. Bank Deposit System
//Create a BankAccount class with overloaded deposit() methods. Implement deposit operations using
//an integer amount, a double amount, and an amount with a transaction reference number.

public class BankingDepositSystem {
    double totalDeposit = 0;


    void deposit(int amount) {
        totalDeposit = totalDeposit + amount;
        System.out.println("Deposit Successful");
        System.out.println("Deposit amount : " + amount);

    }

    void deposit(double amount) {
        totalDeposit = totalDeposit + amount;
        System.out.println("Deposit Successful");
        System.out.println("Deposit amount : " + amount);


    }

    void deposit(int amount, int referenceNumber) {
        totalDeposit = totalDeposit + amount;
        System.out.println("Deposit Successful");
        System.out.println("Deposit amount : " + amount);
        System.out.println("Transaction Reference: " + referenceNumber);


    }

    void displayTotalDeposit() {
        System.out.println("Total deposited amount : " + totalDeposit);
    }
}
