package com.anwesh.methodoverriding;

public class SBI extends Bank {


    void calculateInterest(double amount) {

        double interestRate = 5;
        double interest = (amount * interestRate) / 100;
        System.out.println("SBI interest is : " + interest);
    }

}
