package com.anwesh.methodoverriding;

// method overriding
// same method name with same number of parameters in super class and subclass with different implementation in subclass. here by default subclass will be executed,
//if we wanted to also call super class we will call super class in subclass by using super keyword with the method name 'or' we use @override annotation.

public class Sample1 {
    void display() {
        System.out.println("This is an example of method overring");
    }
}
