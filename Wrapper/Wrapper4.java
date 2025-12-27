package oop.Wrapper;

public class Wrapper4 {
    //In simply -> wrapper classes "wrap" primitive values into objects, and also "unwrap" them back into primitives when needed.
    public static void main(String[] args) {
        String s = "250";
        int i = Integer.parseInt(s);
        Integer n = Integer.valueOf(i);
        int num = n.intValue();//only use wrapper class object variable for intvalue like n
        String s2 = n.toString();//only use wrapper class object varibale for toString like n
        System.out.println("Compare:"+n.compareTo(200));
        System.out.println("Equal:"+n.equals(100));
       /*
        1.These methods belong to wrapper classes why?
        intValue(),toString(),compareTo(),equals() these methods that belong to wrapper classes like Ineger,Double,Character etc.
        They work only with objects,not with primitive data types.
        2.why the need an object?
        primitive data types(like int,double,etc)are not objects.so they don't have methods - you can't call .anything() like this on them.

        ex:
        int n = 10; n.toString() -> wrong
        Integer n =10; n.toString() ->correct
       */

    }
}
