package Assignment2;

import java.util.Scanner;

public class Factorial8 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int num =sc.nextInt();
        long fact=1;
        for(int i=1; i<=num;i++) {
            fact *= i;
        }
        System.out.println(fact);
        }
    }

