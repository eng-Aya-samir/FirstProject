package dayTwo;

public class OfficeArea {
    static void main() {
    double officeSpace =Rectangle.getArea(10.5,20.5);
        System.out.println("The area of the office is: "+officeSpace);


        Rectangle r= new Rectangle();
        r.setLength(10.5);
        r.setWidth(10.5);
       double i= r.calculateArea();
        System.out.println("the area of the office using instance method is: "+ i);

    }
}
