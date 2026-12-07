package com.example.calculator;
public class Calculator {
public static void main (String [] args) {
    Calculator calc  = new Calculator ();
    System.out.println("Сумма : "+
    calc.add(2, 3));
}
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }
}

