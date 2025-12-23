package dayTwo;

import java.util.Scanner;

public class LetterSearch {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your full name: ");
        String fullName =sc.nextLine();
        sc.close();
        boolean letterFound =false;
        for(int i =0; i<fullName.length(); i++){
            char currentLetter = fullName.charAt(i);
            if ( currentLetter=='R' ||  currentLetter=='r') {
                letterFound = true;
                System.out.println("The name contains the letter R");
                break;
            }}
        if(!letterFound){
            System.out.println(" The number does not contain the letter R");
        }
            }
        }

