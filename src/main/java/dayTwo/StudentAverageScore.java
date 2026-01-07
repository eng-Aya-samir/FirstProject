package dayTwo;

import dayTree.AccessModifier;

import java.util.Scanner;

public class StudentAverageScore {
    static void main() {
        int numberOfStudent=3;
        int numberOfCourses=4;
        AccessModifier x = new AccessModifier();
        x.getName(" route");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i< numberOfStudent;i++){
            int total =0;
            for( int j=0; j < numberOfCourses;j++) {
                System.out.println("enter score for course " + (j) + "for student" + (i));
                double score = sc.nextDouble();
                total += score;
            }
            double avg =total/ numberOfCourses;
            System.out.println("The avarage score of student"+ (i) +" is "+ avg);

        }


    }

}
