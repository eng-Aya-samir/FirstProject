package dayone;

public class Operatoros{
     public static void main(String[] args) {
         int a=10;
         int b = 20;

         int result =a+b; a=a+2;
         System.out.println(a);
         a+=2;
         a-=2;
         a*=2;



         System.out.println("The sum of int a and int b is: "+result);
      //  System.out.println(a+b);
       //  System.out.println("The sum of int a and int b is: "+a+b);
       // System.out.println("The sum of int a and int b is: "+(a+b));
         System.out.printf("The sum of a and b is: %d%n", a+b);
         System.out.printf("The sum of a and b is: %d%n", a*b);
         System.out.printf("The sum of a and b is: %d%n", b/a);
         System.out.printf("The sum of a and b is: %d%n", b-a);

        //nt x=17;
      // int y=5;
       //System.out.println(x%y); //2
         System.out.println(a>b);
         System.out.println(a<b);
         System.out.println(a>=b);
         System.out.println(a<=b);
         System.out.println(a==b);
         System.out.println(a!=b);
         int adbi=30;
         int almi =40;
         //logical Operators
         boolean tamioz = true;
         boolean val1 = true;
         boolean val2 =false;
         System.out.println(val1 && val2);
         System.out.println(val1 || val2);
         System.out.println(!val1);
         System.out.println(!val2);

         if(adbi>almi || tamioz) {
             System.out.println("ادخل ادبي");
         }else{
             System.out.println("ادخل علمي");


             int num=10;
             System.out.println(num++);   ; //post-icrement
             System.out.println(num);

             ++num; // pre-increment
             System.out.println(num);

             int c=100,d=200,e;
             e =(c>d)? c:d; // ternary operatoros
             System.out.println("The largest value is: "+e);
             if(c>d) {
                 e = c;
             }else {
                 e = d;
             }System.out.println("The largest value is: "+e);
             }

         }

    }

