package dayTree;

public class AccessModifier {
    public String name; // accessible from anywhere
    protected String Address; // accessible within the same package subclasses
    private String PhoneNumber;// accessible only the same class

    public void getName(String name) {
        System.out.println("Name: " + name);
    }

    protected void getAddress(String address) {
        System.out.println("Address: " + address);
    }
}