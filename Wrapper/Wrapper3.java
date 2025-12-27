/**
 * Common Functions in Wrapper Classes
 * 1.valueOf()->Converts a primitive data type or string into a wrapper object
 * 2.xxxValue()->Converts a wrapper object back into its primitive type.(xxx means-data type like int,char)
 * 3.parsexxx()->Converts a string into a primitive data type
 * 4.toString()->Converts a wrapper object or primitive value into a string.
 * 5.compareTo()->Compares two wrapper objects.Returns 0 if equal,positive if greater,and negative if smaller.
 * 6.equals()->Checks between two wrapper objects.
 * 7.MAX_VALUE and MIN_VALUE -> Returns the maximum and minimum value that a wrapper type can store.
 * 8.isDigit(),isLetter(),etc.(for Character class) -> used to  test character properties.
 * 9.isNaN()(for float and double) -> checks if the value is "Not-a-Number".
 * 10.compare()->Compares tow Primitive values directly.
 */
package oop.Wrapper;

public class Wrapper3 {
    public static void main(String[] args) {
        //Integer num = 10 and Integer num = Integer.valueOf(10) both are same.Both converts a primitive or string into object.
        //Integer num = 10 -> It is internally work Integer.valueOf(10)
        //Intger num =10 -> autoboxing and int x = num -> auto-unboxing
        Integer num = Integer.valueOf(10);//when we use this?we want to control the coversion manually(no automatic autoboxing).that time we use this valueOf
        int val = num.intValue();//manual unboxing -> instead of we write this -> int val = num -> automatic unboxing
        String str = num.toString();//this way or String str.String.valueOf(number) this 2 way is okay.but don't do String str = number - > it is make error
        int parsed = Integer.parseInt("200");
        System.out.println("Value:"+val);
        System.out.println("String:"+str);
        System.out.println("Parsed int:"+parsed);
        System.out.println("Compare:"+num.compareTo(200));
        System.out.println("Equal:"+num.equals(100));
        System.out.println("Max Value:"+Integer.MAX_VALUE);
    }
    
}
