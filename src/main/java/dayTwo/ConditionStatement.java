package dayTwo;

import java.util.Scanner;

public class ConditionStatement {
    static void main() {


         Scanner scanner=new Scanner(System.in);


        /*
        System.out.println("enter first number");
        double firstNum = scanner.nextDouble();
        System.out.println("enter second number");
        double secondNum = scanner.nextDouble();
        System.out.println("enter third number");
        double thirdNum = scanner.nextDouble();
        if(firstNum >secondNum && firstNum>thirdNum) {
            System.out.println("the firstNum is the largest: " + firstNum);
        }else if (secondNum > firstNum && secondNum > thirdNum) {
                System.out.println("the secondNum is the largest: " + secondNum);
            }else{
                System.out.println("the thirdNum is the largest: " + thirdNum);
*/
       /*System.out.println("Enter day name to print day number: ");
         int dayNumber = scanner.nextInt();
        if(dayNumber==1)
            System.out.println("Saturday");
        else if( dayNumber ==2)
            System.out.println("Sunday");
        else if( dayNumber ==3)
            System.out.println("Monday");
        else if( dayNumber ==4)
            System.out.println("Tuesday");
        else if( dayNumber ==5)
            System.out.println("Wednesday");
        else if( dayNumber ==6)
            System.out.println("Thursday");
        else if( dayNumber ==7)
            System.out.println("Friday");
        else
            System.out.println("invalid input ,please enter a number between 1and 7");
*/
        System.out.println("Enter day name to print day number: ");
        String dayNumber = scanner.nextLine();

        switch (dayNumber){
            case "Saturday":
                System.out.println("Saturday");
                break;
            case "Sunday":
                System.out.println("Sunday");
                break; case "Monday":
                System.out.println("Monday");
                break;case "Tuesday":
                System.out.println("Tuesday");
                break; case "Wednesday":
                System.out.println("Wednesday");
                break; case "Thursday":
                System.out.println("Thursday");
                break; case "Friday":
                System.out.println("Friday");
                break;
            default:
                System.out.println("invalid");


      /*  System.out.println("enter first number");
        int a =scanner.nextInt();
        System.out.println("enter second number");
        int b= scanner.nextInt();
        System.out.println("enter third number");
        int c = scanner.nextInt();
        int smallest= scanner.nextInt();
        switch(smallest){
        case 1:
        System.out.println("smallest num is: "+a);
        break;
        case 2:
        System.out.println("smallest num is: "+b);
        break;
        case 3:
        System.out.println("smallest num is: "+c);
        break;
*/



     //  for (int i = 1; i<= 10; i++){
      // System.out.println("hello message");

for (int i =10; i>=1; i--){
    System.out.println("hello message");
}


        }}}






