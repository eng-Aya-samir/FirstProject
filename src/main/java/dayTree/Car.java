package dayTree;

import java.time.LocalDate;

public class Car {
    String color;
    String model; //field
    int prodYear;  // accessModifier default : access within the same package
    double price;
    //behavior method
    //void :no return type

    void startEngine() {
        System.out.println("Engine started");

    }

    //method with return type
    String getCarInfo() {
        String carInfo = "car model :" + model + "color: " + color + "production year: " + prodYear;
        System.out.println(carInfo);
        return carInfo;
    }

    void carDamageDate(int prodYear) { // parameter to pass value to method
        int currentYear = getCurrentYear();  // dynamic usinglocalDate.now().getYear();
        int damageYear = currentYear - prodYear;
        if (damageYear > 10) {
            System.out.println("the car is damage");
        } else {
            System.out.println("the car is good condition");
        }

    }
    int getCurrentYear(){
      int CurrentYear = LocalDate.now().getYear();// dynamic usinglocalDate.now().getYear();
      return CurrentYear;
}
void carRate(double price){
        if(price >500000) {
            System.out.println("expensive");
        }
            else{
            System.out.println("Affordable");
        }
    }
}


