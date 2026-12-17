package com.anwesh.basics;

public class Arithmetic {
    void calculate() {
        int a = 2;
        int b = 4;

        int p = a + b;
        int q = a - b;
        int r = a * b;
        int s = a / b;

        System.out.println("value of a+b is :" + p);
        System.out.println("value of a-b is :" + q);
        System.out.println("value of a*b is :" + r);
        System.out.println("value of a/b is :" + s);


    }

    public static void main(String[] args) {
        Arithmetic obj = new Arithmetic();
        obj.calculate();

    }
}
