package com.example;

public class Factorial {
    public int factorial(int number) {
        int fact = 1;
        while (number != 0) {
            fact = fact * number;
            number--;
        }
        return fact;
    }
}

