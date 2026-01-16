package dayFive;

public class TextProcess {
    static void main(String[] args) {
        //String => char ,string pool,Heap ,immutable قابل للتعدد

      /*  String s = "hello big boy!";
        System.out.println(s);
        System.out.println(s.length());
        //Reference point
        String a="Aly";
        String b="Aly";
        System.out.println(a == b); // true => refer to the same object in the string pool
        String c= new String("Aly"); // locate for new location in heap
        System.out.println( a == c);//false compare address
        System.out.println(a.equals(c)); //compare value
        String text ="I love java,it's supper easy";
        String lower =text.toLowerCase();
        System.out.println(lower);
        String upper=text.toUpperCase();
        System.out.println(upper);
        System.out.println(text.charAt(5));
        System.out.println(text.lastIndexOf('e'));
        System.out.println(text.indexOf('e'));
        System.out.println(text.indexOf("java"));

        countWords(text);
        System.out.println(text.repeat(5));
        reverseString(text);
    */


   /* StringBuilder builder = new StringBuilder("Hello,");
      System.out.println(builder);
      builder.append("big boy!"); // add another word(s)
        System.out.println(builder);
        builder.insert(5,"aya");
        System.out.println(builder);
        builder.delete(0,5);
        System.out.println(builder);
        builder.reverse();
        System.out.println(builder);
        builder.replace(0,5,"Route".toLowerCase());
         System.out.println(builder);
       */
        addSpace("EgyptionNationalTeamWillPlayTodayAt 8Pm");
        String str ="hello";
        setUpperChar(str);
}
    public static void countWords(String text){
        String [] words = text.split(" ");
        int numberOfWords = words.length;
        String message = String.format("your text contains %d words.",numberOfWords);
        System.out.println(message);
        for(int i = 0; i < words.length; i++){
            System.out.println(words[i]);
        }
    }
    public static void reverseString(String text){
        String reversedString = "";
        for(int i = text.length()-1; i>=0 ;i--){
            reversedString += text.charAt(i);
        }
        System.out.println(reversedString);
    }
    public static void addSpace(String text){
StringBuilder modifiedText =new StringBuilder();
for(int i=0; i< text.length(); i++){
    char ch =text.charAt(i);
    if(Character.isUpperCase(ch) && i>0){
        modifiedText.append(" ");
    }
    modifiedText.append(ch);
}
        System.out.println(modifiedText);
    }
    public static void setUpperChar(String text){
        StringBuilder sb= new StringBuilder(text);
        if(sb.length() >0){
            sb.setCharAt(0,Character.toUpperCase(sb.charAt(0)));
    }
        System.out.println(sb);
}}