package com.anwesh.methodoverriding;

public class TestCalculateInterest {
    public static void main(String[] args) {


        Bank obj1 = new SBI();
        obj1.calculateInterest(20000);

        Bank obj2 = new HDFC();
        obj2.calculateInterest(40000);

        Bank obj3 = new ICICI();
        obj3.calculateInterest(60000);






    }
}
