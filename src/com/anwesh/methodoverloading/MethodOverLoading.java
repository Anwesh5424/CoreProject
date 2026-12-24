package com.anwesh.methodoverloading;

// method overloading
// same method name with different number of parameters
// same method name with same number of parameters with different data types
// parameter = a variable in a method that receive a value(example 'a');
//argument = the actual value passed to a variable (example a = '10')

public class MethodOverLoading {

    void add() {
        System.out.println("This is an example of method overloading");
    }

    void add(int a, int b) {
        int c = a + b;
        System.out.println("value of a+b is : " + c);

    }

    void add(int a, int b, int c) {
        int d = a + b + c;
        System.out.println("value of a+b+c : " + d);
    }

    void add(float a, float b, float c, float d) {
        float e = a + b + c + d;
        System.out.println("addition of decimal values a+b+c+d : " + e);
    }


}
