package oop.Static;

class MathUtil{
    static int square(int x){
        return x*x;
    }
}
public class StaticMethods {
    public static void main(String[] args){
       System.out.println("Square Vale:"+MathUtil.square(5));//no object needed
    }
}
/*
 * Above program we use static keyword for a method.
 * we call the method without creating any object using class name.
 */
