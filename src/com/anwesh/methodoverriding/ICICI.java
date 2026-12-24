package com.anwesh.methodoverriding;

public class ICICI extends HDFC {
    void calculateInterest(double amount) {


        double interestRate = 2;
        double interest = (amount * interestRate) / 100;
        System.out.println("ICICI interest is : " + interest);
    }
}
