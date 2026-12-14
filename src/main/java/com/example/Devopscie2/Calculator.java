
package com.example.Devopscie2;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // Intentional reliability bug for SonarQube
    public int reliabilityTest(String text) {
        if (text == null) {
            System.out.println("Text is null");
        }

        return text.length();
    }
}
