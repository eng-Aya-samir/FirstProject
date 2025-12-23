package Assignment2;

import java.util.Scanner;

public class ReverseNumber1 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int num = sc.nextInt();
        int reverse =0;
        while( num !=0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        System.out.println(reverse);

        }
    }

