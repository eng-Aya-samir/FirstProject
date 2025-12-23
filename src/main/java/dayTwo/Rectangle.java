package dayTwo;

public class Rectangle {
    private double length; //encapsulation
    private double width; //encapsulation

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;

    }

    public void setLength(double length) {
        if (length > 0)
            this.length = length;
        else
            System.out.println("length must be positive");
    }
    public void setWidth(double width) {
        if (width > 0)
            this.width = width;
        else
            System.out.println("width must be positive");
    }
    public double calculateArea(){
        return length*width;
    }

    public static double getArea(double length, double width) {
        return length * width;
    }
}
