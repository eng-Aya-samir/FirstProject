package dayone;

import java.util.Scanner;

public class ConditionalStatement {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter your Age: ");
        int personAge = scanner.nextInt();
        scanner.close();
        String status = personAge >=18?"good to vote":"not good to vote";
       System.out.println(status);
      if(personAge>=18) {
          System.out.println("eligible for vote");
           }else {
          System.out.println("not eligible for vote");


          System.out.println("Enter a number to decide even or odd");
          int number = scanner.nextInt();
          if (number % 2 == 0) {
              System.out.println("The number " + number + " is even");
           } else {
              System.out.println("The number " + number + " is odd");


              System.out.println("Enter a number to positive or negative or zero");
              int num = scanner.nextInt();
              if (num > 0) {
                  System.out.println("The number is positive ");
              } else if (num < 0) {
                  System.out.println("The number is odd");
              } else {
                  System.out.println("The number is zero");
              }

              System.out.println("Hello from day2 branch");

          }


      }}}



