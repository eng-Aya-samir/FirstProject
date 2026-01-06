package dayFour;

public class Route {
    // Constructor :special method : call automatically ,call when create on object from class
    //  constructor ,by default exists if no constructor is defined
    //invalid constructor (same name,but with void return type)

  // public Route()
    public Route() {
        System.out.println("hello, Route ");

    }
    //Attributes ,fields
    String name;
    String course;
    String Address;
    public Route(String name,String course,String Address){

        System.out.println("Hello, Iam"+ name +"I teach "+ course + "at" +Address);
    }

}
