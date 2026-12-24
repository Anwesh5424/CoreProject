package com.anwesh.methodoverriding;

public class HDFC extends SBI {
    void calculateInterest(double amount) {

        double interestRate = 4;
        double interest = (amount * interestRate) / 100;
        System.out.println("HDFC interest is : " + interest);
    }

}
