package Assignment2;

import java.util.Scanner;

public class PasswordCheck5 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        String password ="1234" ;
        String input;
        do {
            input = sc.next();
        }  while (input.equals(password));
                System.out.println("correct password");
        }}


