package Assignment3;

public class SalePerson extends Employee{
    private double commission;
    public SalePerson(int id, String name, double baseSalary,double commission){
        super(id, name, baseSalary);
        this.commission=commission;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary()+commission;
    }
}

