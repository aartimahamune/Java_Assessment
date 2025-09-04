package java_assessment;

import java.util.*;

public class Assessment10 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        double num1 = sc.nextDouble();

        System.out.println("Enter second number:");
        double num2 = sc.nextDouble();

        System.out.println("Choose an operation: +, -, *, /");
        char op = sc.next().charAt(0);

        double result;

        switch (op) {
            case '+':
                result = num1 + num2;
                System.out.println("Addition: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Subtraction: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Multiplication: " + result);
                break;

            case '/':
                result = num1 / num2;
                System.out.println("Division: " + result);
                break;

            default:
                System.out.println("Invalid operation!");
        }

        sc.close();
    }
}
