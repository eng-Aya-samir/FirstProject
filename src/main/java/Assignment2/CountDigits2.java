package Assignment2;

import java.util.Scanner;

public class CountDigits2 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int num =sc.nextInt();
        int count =0;
        while(num != 0) {
            count++;
            num /= 10;
        }
        System.out.println(count);

        }

    }

