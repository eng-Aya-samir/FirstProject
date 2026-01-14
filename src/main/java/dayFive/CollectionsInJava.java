package dayFive;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CollectionsInJava {

    // Arrays are fixed size -once created can't resize them
    // Collection are dynamic , more powerful , built in methods
     static void main(String[] args) {
         String[] names = new String[3];
         names[0] = "Aya";
         names[1] = "Omar";
         names[2] = "Aly";
        // names[3] = "Jory"; // out of index
         // Collection solve this problem => add , remove , search,sort
         arrayListDemo();
         hashSetDemo();
         hashMapDemo();
     }
     public static void arrayListDemo() {
         ArrayList<String> list = new ArrayList<>(); // no size limit
         list.add("Aya");
         list.add("Jory");
         list.add("Omar");
         list.add("Sara");
         list.add("Aya"); // Allow duplicates
         System.out.println(list);
         System.out.println(list.get(0));  // Access by index
         System.out.println(list.getFirst());  // Access by 1st index
         System.out.println(list.getLast());  // Access by  last index
         list.remove("Aya");
         list.remove(3);
         System.out.println(list);
         list.add(0, "Aya");
         System.out.println(list);
         /*
         for(String s: list){
             System.out.println(s);
             // Lambda Expression
             list.forEach(System.out::println);// print all inside Array
         }*/
         System.out.println("Contains Sara ?" + list.contains("Sara"));
         System.out.println(list.getFirst());
     } //HashSet(No duplicates)
         public static void hashSetDemo(){
             HashSet<String> colors = new HashSet<>();
             colors.add("Red");
             colors.add("Blue");
             colors.add("Black");
             colors.add("Red");
             colors.add("Yellow");
             System.out.println(colors);
         }
         //HashMap
       public static void hashMapDemo() {
           HashMap<Integer, String> map = new HashMap<>();
           map.put(1, "Cairo");
           map.put(2, "Sohag");
           map.put(3, "Alex");
           map.put(4, "Red Sea");
           System.out.println(map);
           System.out.println(map.size());
           System.out.println(map.get(2));
           System.out.println(map.remove(2));
           System.out.println(map.containsValue(5)); // false
           System.out.println(map.containsValue("Red Sea")); // false
           map.forEach(((k, s) -> System.out.println(k +" "+s) ));

           map.putIfAbsent(8,"Aswan");
           map.putIfAbsent(2,"Aswan");
           map.putIfAbsent(1,"Aswan");
           System.out.println(map);




       }
     }

