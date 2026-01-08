package Assignment3;

public  abstract class Employee {

    //fields
    private int id;
    private String name;
    private double baseSalary;



    //constructor
    public Employee(int id,String name,double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
        //getter & setter
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    public  String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public  double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    //Abstract Method
    public abstract double calculateSalary() ;

    public void displayInfo(){
        System.out.println("ID: " +id);
        System.out.println("Name: " +name);
        System.out.println("BaseSalary: " +baseSalary);
    }
    }


