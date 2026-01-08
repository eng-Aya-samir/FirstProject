package Assignment3;

import java.util.ArrayList;

public class BusinessSystem {

    static void main() {
        ArrayList<Employee> emp=new ArrayList<>();
        emp.add(new Manager(1,"Aya",1000,1000));
        emp.add(new SalePerson(2,"omar",2000,2000));
        emp.add(new Intern(3,"Jory"));
        for(Employee e:emp){
            e.displayInfo();
            System.out.println("TotalSalary: " + e.calculateSalary());
        }

    }
}
