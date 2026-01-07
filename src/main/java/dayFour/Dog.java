package dayFour;

public class Dog extends Animal{
    public void brak() {
        System.out.println("Dog braks");
    }

    @Override // method overriding ,runtime polymorphisn
    public void eat() {
        System.out.println("Dog eats dog food");
    }
}

