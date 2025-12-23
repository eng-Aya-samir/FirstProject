package Assignment2;

import java.util.Scanner;

public class DivisibleBy5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num;
        do {
            num = sc.nextInt();
        }
        while (num % 5 != 0) ;
            System.out.println("Divisible by 5");
        }
    }



