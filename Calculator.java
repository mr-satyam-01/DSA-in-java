package Basics_of_java;

import java.util.Scanner;

public class Calculator {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your operator");
        char op = input.next().trim().charAt(0);
        while(true) {
            if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
                System.out.println("Enter your first number");
                int num1 = input.nextInt();
                System.out.println("Enter your second number");
                int num2 = input.nextInt();

                if (op == '+') {
                    System.out.println(num1 + num2);
                } else if (op == '-') {
                    System.out.println(num1 - num2);
                } else if (op == '*') {
                    System.out.println(num1 * num2);
                } else if (op == '/') {
                    if(num2 != 0) {
                        System.out.println(num1 / num2);
                    }
                } else if (op == '%') {
                    System.out.println(num1 % num2);
                }
            }
            if(op == 'x' || op == 'X'){
                break;
            }
        }
    }
}
