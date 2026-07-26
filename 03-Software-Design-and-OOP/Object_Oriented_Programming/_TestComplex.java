/*
 * 
 * This program does addition, minus, multiplication and division
 * on two complex numbers.
 * 
 */

import java.util.Scanner;

class TestComplex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial complex number creation
        int real1 = scanner.nextInt();
        int imag1 = scanner.nextInt();
        Complex complex1 = new Complex(real1, imag1);
        System.out.println("Complex number (" + real1 + " + " + imag1 + "i) created");

        while (true) {
            // Read operation
            String operator = scanner.next();
            if (operator.equalsIgnoreCase("q")) {
                break;
            }

            // Read second complex number
            int real2 = scanner.nextInt();
            int imag2 = scanner.nextInt();
            Complex complex2 = new Complex(real2, imag2);

            // Perform the operation based on the operator
            switch (operator) {
                case "+":
                    complex1.add(complex2);
                    System.out.println("After addition: " + complex1);
                    break;
                case "-":
                    complex1.minus(complex2);
                    System.out.println("After subtraction: " + complex1);
                    break;
                case "*":
                    complex1.multiply(complex2);
                    System.out.println("After multiplication: " + complex1);
                    break;
                case "/":
                    complex1.divide(complex2);
                    System.out.println("After division: " + complex1);
                    break;
                default:
                    System.out.println("Invalid operator. Use +, -, *, /, or q to quit.");
                    continue;
            }
        }

        scanner.close();
    }
}
