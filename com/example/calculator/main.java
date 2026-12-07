package com.example.calculator;

public class main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        double a = 10.0;
        double b = 3.0;

        System.out.println("Addition: " + calc.add(a, b));
        System.out.println("Subtraction: " + calc.subtract(a, b));
        System.out.println("Multiplication: " + calc.multiply(a, b));
        System.out.println("Division: " + calc.divide(a, b));
    }
}
