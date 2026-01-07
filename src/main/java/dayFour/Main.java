package dayFour;

import java.util.Scanner;

public class Main {
    static void main() {
        //  Route route =new Route();
        //  Route r=new Route("Route","OOP","Dokki");
        //  Route newRoute=new Route("Route","AI","Nasr city");
/*
        Scanner s = new Scanner(System.in);
        System.out.println("Enter route name: ");
        String routeName = s.nextLine();
        System.out.println("Enter route password: ");
        String password = s.nextLine();
        Login login = new Login(routeName, password);
*/
     /*BankAccount account =new BankAccount(10000);
      double result = account.getBalance();
        System.out.println(result);

        account.setBalance(5000);
        System.out.println( "your balance is : " +account.getBalance());


      */


     /*   Dog d=new Dog();
        d.eat();
        d.brak();
        Cat c= new Cat();
        c.eat();
        c.makeSound();
        */
      /*  Shape s1=new Circle();
        s1.draw();
        Shape s2=new Square();
        s2.draw();
        s2.info();
*/
    /*    Vehicles moto = new Moto();
        moto.start();
        moto.stop();

        Vehicles b= new Bike();
        b.start();
        b.stop();
        */
        MathUtils math=new MathUtils();
        System.out.println( math.add(5,10));  // call the original method int
        System.out.println( math.add(2.5,4.5));  //call overloaded method
        System.out.println( math.add(2.5,3f));  // edge case : use double method


    }}

