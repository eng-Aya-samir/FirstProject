package dayFive;

public class Main {
    static void main(String[] args) {
    //Class contains 5 students

      /* Students[] students= new Students[5];
        students[0]= new Students("Aya," , 100);
        students[1]= new Students("Jory," ,98);
        students[2]= new Students("Ali," , 94);
        students[3]= new Students("Omar," , 150);
        students[4]= new Students("Mohamed," , 96);

        students[0].printInfo();
        for(int i =0;i<students.length;i++) {
            students[i].printInfo();
        }
            System.out.println("-------------");

        //enhanced loop
        for(Students s:students){
            s.printInfo();
        }*/

       LinearSearch linearSearch = new LinearSearch();
       linearSearch.search();

    }
}
