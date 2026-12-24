package com.anwesh.methodoverloading;

public class Test {
    public static void main(String[] args) {
        MethodOverLoading methodOverLoading = new MethodOverLoading();
        methodOverLoading.add();
        methodOverLoading.add(2, 4);
        methodOverLoading.add(5, 10, 15);
        methodOverLoading.add(20.5f, 40.8f, 60.5f, 80.4f);

    }
}
