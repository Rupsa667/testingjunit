package com.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    public void addNumTest() {
        assertEquals(30,new Calculator().addNum(10,20));
    }
    @Test
    public void FactorialTest() {
        assertEquals(120,new Factorial().factorial(5));
    }
    @Test
    public void CheckTest1() {
        assertFalse(12>13);
    }
    @Test
    public void CheckTest2() {

        assertTrue(List.of("a","b","c","d").size()==4);
    }

}