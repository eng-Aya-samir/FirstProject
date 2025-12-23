package dayTwo;

import java.sql.SQLOutput;

public class Casting {
    public static void main(String[] args) {
        //widening casting: convert smaller type to lager type
       /* byte b =10 ;// type byte
        double i= b; // cast to integer
        System.out.println(i);
        if(i instanceof Double){
            System.out.println("double");
        }else{
            System.out.println("hamada");}
        */
        //narrowing :converting a large type to a smaller
        double myDouble = 50.555;
        int myInt = (int) myDouble;
        System.out.println(myInt);
            System.out.println("Integer");



            int x =100;
            String str =Integer.toString(x);
        System.out.println("String value: " +str);
        }

    }




