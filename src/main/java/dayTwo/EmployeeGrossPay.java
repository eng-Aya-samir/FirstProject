package dayTwo;

import java.util.Scanner;

public class EmployeeGrossPay {
    static void main() {
        int rate =15;
        int maxWeeklyHours =40;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your weekly hours: ");
        double empWeeklHours = sc.nextDouble();

        while(empWeeklHours > maxWeeklyHours || empWeeklHours<= 0) {
            System.out.println("invalid entry .please enter between 1h to 40h");
            System.out.println("enter your weekly hours: ");
            empWeeklHours = sc.nextDouble();
        }
        double grossSalary = empWeeklHours * rate ;
        System.out.println(" your weekly gross Salary is " + grossSalary + "$");

        }

    }

