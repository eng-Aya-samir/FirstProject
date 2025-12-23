package Assignment2;

import java.util.Scanner;

public class Fibonacci10 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int num= sc.nextInt();
        int a =0, b=1;
        for(int i=1;i<=num;i++){
            System.out.println(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
