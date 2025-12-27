      /**This is documentation comment
 * @param - describes parameters of a method
 * @return - describes return value(used if a method returns something)
 * @author - Author name
 * @version - version info(optional)
 * What is wrapper class?
 *A wrapper class in java is a class that coverts primitive data type into objects.
  why we use Wrapper Class?
    1.Type conversion(Boxing & unboxing)
    2.Using Collections (like ArrayList,HashMap,etc.)-collections cannot store primitive types directly-only objects.
    3.Utility Methods-Wrapper classes have useful built-in methods for coversions and parsing.
    4.Handling Null values-Primitive data types can't be null,but wrapper objects can.Useful in 
    frameworks,databases,or APIs that may return null.
    5.Generic & OOP - Passing primitives as objects to methods.Storing them in generic 
    types(ArrayList<T>).Using them in DSA,reflection,etc.
 */
package oop.Wrapper;
public class Wrapper {
    public static void main(String[] args) {
        //primitive dtat types
        int a = 10;
        double b=5.75;
        //converting primitives to wrapper objects(boxing)
        Integer num = Integer.valueOf(a);
        Double decimal = Double.valueOf(b);
        System.out.println("Boxing:");
        System.out.println("Integer object:"+num);
        System.out.println("Double object:"+decimal);
        //converting wrapper objects to primitives (unboxing)
        int newA=num.intValue();
        double newB=decimal.doubleValue();
        System.out.println("Unboxing:");
        System.out.println("int value:"+newA);
        System.out.println("double value:"+newB);
        //Auto-boxing and Auto-unboxing(java automatically coverts)
        Integer autoBox=a;//auto-boxing
        int autoUnbox=autoBox;//auto-unboxing
        System.out.println("\n Auto-boxing and Auto-unboxing:");
        System.out.println("Auto-Boxed Integer:"+autoBox);
        System.out.println("Auto-Unboxed int:"+autoUnbox);
    }
}
