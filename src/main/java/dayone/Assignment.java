package dayone;

import java.util.Scanner;

public class Assignment {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        //input from user
        System.out.println("Enter first number: ");
        int num1 = input.nextInt();
        System.out.println("Enter second number: ");
        int num2 = input.nextInt();
        // Arithmetic operations
        System.out.println("sum= " + (num1 + num2));
        System.out.println("difference= " + (num1 - num2));
        System.out.println("product= " + (num1 * num2));
        System.out.println("remainder= " + (num1 % num2));
        //if condition
        if (num1 > num2) {
            System.out.println("num1 is greater");
        } else if (num2 > num1) {
            System.out.println("num2 is greater");
        } else {
            System.out.println("both numbers are equal");
        }
        //logical operators
        if (num1 > 0 && num2 > 0) {
            System.out.println("both are positive");
        } else if (num1 > 0 || num2 > 0) {

            System.out.println("one is positive");
        } else {
            System.out.println(" no positive");

        }
        //Ternary Operator
        String greater = (num1 > num2) ? "num1 is greater than num2" : "num2 is greater than num1";
        System.out.println(greater);

        String evenOdd = (num1 % 2 == 0) ? "num1 is even" : "num1 is odd";
        System.out.println(evenOdd);

        
    }
}
