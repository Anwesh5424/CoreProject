package com.anwesh.inheritancebankingassignment;

public class TestBankAccount {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(10023456, "Anwesh", 10000, 4);
        savingsAccount.savingsInterest();
        savingsAccount.display();


    }
}
