package dayFive;

public class Students {
    private String name;
    private int grade;



    //Setter

    public Students(String name, int grade) {
        this.name=name;
       // this.grade=grade; // set without logic
        setGrade(grade);
    }

    //method ,set grade logic
    public void setGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade; //set with logic
        } else {
            System.out.println("invalid grade");
        }
    }
    public void printInfo(){
        System.out.println("Name : " +name +"Grade: " +grade);
    }
}
