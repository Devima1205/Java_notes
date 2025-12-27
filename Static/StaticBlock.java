package oop.Static;
//A static block is used to initialise static data or run code once when the class is loaded.
public class StaticBlock {
    static int x;
    static{
        x=10;
        System.out.println("Static block executed");
    }
    public static void main(String[] args){
        System.out.println("Main method executed");
        System.out.println("x="+x);
    }
}
/**
 * above program output is :
 * static block executed
 * main method executed
 * x=10
 * these are the output.static block print statement is execute first because static is execute when the class is loaded.
 * we don't create a object for x varibale because x is a static varible and we initialize the x value in static block.
 * we can initialize static varible value inside the static block.but can't initialize the non static varible value inside the
 * static block.because non static varible is belongs to the object.but static not belongs to the object.so that time error cause.
 * 
 */