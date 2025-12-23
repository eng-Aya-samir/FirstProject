package dayTwo;

import java.util.Scanner;

public class Cashier {
    static void main() {
        double total= 0;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number of items: ");
        int quantity =sc.nextInt();
        for(int i=0;i<quantity ;i++) {
            System.out.println("enter the cost of each items: ");
            double price = sc.nextDouble();
            total += price; // total =total+price;
        }
        System.out.println("The total price is: "+ total);
        }
    }

