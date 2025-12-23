package Assignment2;

import java.util.Scanner;

public class SumUntilZero9 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int num,sum=0;
        do {
            num = sc.nextInt();
            sum += num;
        }  while(num!=0);
        System.out.println(sum);
        }
    }

