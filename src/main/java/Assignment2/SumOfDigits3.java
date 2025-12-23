package Assignment2;

import java.util.Scanner;

public class SumOfDigits3 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int num =sc.nextInt();
        int sum =0;
        while( num != 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println(sum);
        }
    }


