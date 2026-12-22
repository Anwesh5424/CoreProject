package com.anwesh.inheritancebankingassignment;

public class SavingsAccount extends BankAccount {
    double interestRate;

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    void savingsInterest() {
      //   double interest;
        double interest = balance * interestRate / 100;
        double totalBalance = balance+interest;



        System.out.println("Savings Interest Calculation ");
        System.out.println("Savings Interest : " + interest);
        System.out.println("Total Balance : " + totalBalance);
    }

    public SavingsAccount(int accountNumber, String customerName, double balance, double interestRate) {
        super(accountNumber, customerName, balance);
        this.interestRate = interestRate;

    }
}
