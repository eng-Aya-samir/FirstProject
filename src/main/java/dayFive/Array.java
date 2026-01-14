package dayFive;

public class Array {
     static void main(String[] arg){
         //int[] numbers =new int[5];
         int [] numbers ={10,20,30,40,50};
         System.out.println(numbers[2]);
         numbers[0]=25;
         System.out.println(numbers[0]);
         System.out.println("Array length: "+numbers.length);
         System.out.println(numbers);
         for(int i=0;i< numbers.length;i++){
             System.out.println(numbers[i]);
         }
        // System.out.println(numbers[6]); out of range
        // numbers[0]=3.5; invalid provide double ,required int


    }
}
