package Assignment3;

    public class Manager extends Employee{
         double bonus;
public Manager( int id,String name, double baseSalary,double bonus){
    super(id, name, baseSalary);
    this.bonus=bonus;
}

        @Override
        public double calculateSalary() {

            return getBaseSalary()+bonus;
        }
    }
