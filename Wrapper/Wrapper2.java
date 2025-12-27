/**
 * This Program demonstrates all major uses of Wrapper class
 * 1.Type conversion (Boxing & Unboxing)
 * 2.Using with Collections
 * 3.Utility methods
 * 4.Handling null values
 * 5.Object-Oriented use (Passing objects to methods)
 */
package oop.Wrapper;
import java.util.ArrayList;
public class Wrapper2 {
 //5.Example of OOP Usage - method taking wrapper object
   public static void displaySquare(Integer num){
    System.out.println("Square of"+num+"="+(num*num));
   }
    public static void main(String[] args) {
        //1.Type conversion (boxing & unboxing)
        int a = 10;
        Integer boxed = Integer.valueOf(a);//Boxing
        int unboxed = boxed.intValue();//unboxing
        System.out.println("1.Boxing & Unboxing");
        System.out.println("Boxed Intger:"+boxed);
        System.out.println("Unboxed int:"+unboxed);
        //2.Using Wrapper Class with Collections
        ArrayList<Integer> numbers = new ArrayList<>(); 
        numbers.add(5);//auto-boxing(int -> Integer)
        numbers.add(15);
        numbers.add(25);
        System.out.println("\n 2.Using Wrapper Class with Collections:");
        System.out.println("ArrayList:"+numbers);
        //3.Utility Methods
        int numFromString = Integer.parseInt("123");//string -> int 
        String strFromNum = Integer.toString(456);//int -> String
        System.out.println("String to int:"+numFromString);
        System.out.println("int to String:"+strFromNum);
        //4.Null Handling
        Integer marks = null;//Wrapper can hold null
        System.out.println("\n 4. Null Handling");
        System.out.println("Marks variable can be null:"+marks);
        //5.OOP/Method Argument
        System.out.println("\n 5. OOP Feature:");
        displaySquare(7);//Auto-boxing int->Integer
        
 
        
    }
}
