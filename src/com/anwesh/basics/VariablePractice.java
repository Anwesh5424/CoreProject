package com.anwesh.basics;

public class VariablePractice {
    void addNumbers(int a, int b) {
        int total = a + b;
        System.out.println("Addition of a+b is :" + total);


    }
    int subtractNumbers(int a, int b){
        int result = b - a;
        return result;


    }

    public static void main(String[] args) {
        VariablePractice obj = new VariablePractice();
        obj.addNumbers(10, 20);
        int result = obj.subtractNumbers(20,50);
        System.out.println("substraction of a-b :" + result);



    }
}