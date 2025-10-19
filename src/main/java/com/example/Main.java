package com.example;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        int result=calc.addNum(10,20);
        IO.println(result);
    }
}
