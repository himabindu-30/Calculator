package org.example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, result;
        char op, choice;

        while (true) {
            // Validate first number
            while (true) {
                System.out.print("Enter first number: ");
                if (sc.hasNextInt()) {
                    n1 = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid input! Please enter an integer.");
                    sc.next(); // clear invalid input
                }
            }

            // Validate second number
            while (true) {
                System.out.print("Enter second number: ");
                if (sc.hasNextInt()) {
                    n2 = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid input! Please enter an integer.");
                    sc.next(); // clear invalid input
                }
            }

            // Validate operator
            while (true) {
                System.out.print("Enter an operator (+, -, *, /, %): ");
                String input = sc.next();
                if (input.length() == 1) {
                    op = input.charAt(0);
                    if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
                        break;
                    }
                }
                System.out.println("Invalid operator! Please enter one of { + - * / % }");
            }

            // Perform operation safely
            result = 0;
            switch (op) {
                case '+':
                    result = n1 + n2;
                    break;
                case '-':
                    result = n1 - n2;
                    break;
                case '*':
                    result = n1 * n2;
                    break;
                case '/':
                    if (n2 == 0) {
                        System.out.println("Division by zero is not allowed!");
                        continue; // restart loop
                    }
                    result = n1 / n2;
                    break;
                case '%':
                    if (n2 == 0) {
                        System.out.println("Modulo by zero is not allowed!");
                        continue; // restart loop
                    }
                    result = n1 % n2;
                    break;
            }

            System.out.println("Result: " + result);
            System.out.println("==============================================================");

            // Validate continue option
            while (true) {
                System.out.print("Do you want to continue (y/n): ");
                String input = sc.next().toLowerCase();
                if (input.equals("y")) {
                    choice = 'y';
                    break;
                } else if (input.equals("n")) {
                    choice = 'n';
                    break;
                } else {
                    System.out.println("Invalid choice! Please enter 'y' or 'n'.");
                }
            }

            if (choice == 'n') {
                System.out.println("Exiting...");
                break;
            }
        }

        sc.close();
    }
}