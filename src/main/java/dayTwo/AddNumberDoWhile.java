package dayTwo;

import java.util.Scanner;

public class AddNumberDoWhile {
    static void main() {
        Scanner sc = new Scanner(System.in);
        boolean again = false;
        do {
            System.out.println("enter first number");
            double num1 = sc.nextDouble();
            System.out.println("enter second number");
            double num2 = sc.nextDouble();
            double sum = num1 + num2;
            System.out.println("The sum is: + sum");
            System.out.println("Would you like to do another sum operation ?");
            again = sc.nextBoolean();
            if (again == false) {
                System.out.println("good bye ya basha");
            }
        }
        while (again);
        sc.close();
    }}




