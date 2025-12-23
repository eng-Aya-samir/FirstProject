package Assignment2;

import java.util.Scanner;

public class MenuProgram7 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int choice;
        do {
            System.out.println("1.hello");
            System.out.println("2.Bye");
            System.out.println("3.Exit");
            choice = sc.nextInt();
            if (choice == 1)
                System.out.println("hello");
            else if (choice == 2)
                System.out.println("Bye");
        }while (choice !=3 );



        }}
