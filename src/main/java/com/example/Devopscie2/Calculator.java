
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

    // Intentional code smell for SonarQube testing
    public void codeSmellTest() {
        int a = 10;
        int b = 20;
        int c = 30;

        System.out.println(a);
    }

}
