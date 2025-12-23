package Assignment2;

import java.util.Scanner;

public class Palindrome11 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
        int original =num;
        int reverse =0;
        while(num!=0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        if(original==reverse)
            System.out.println("palindrome");
        else
            System.out.println("Not palindrome");

        }
    }

