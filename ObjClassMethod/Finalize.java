package oop.ObjClassMethod;

class Test{
    public void finalize(){
        System.out.println("finalize() method called");
    }
}
public class Finalize {
    public static void main(String[] args) {
        Test t = new Test();
        t=null;//object eligible for GC
        System.gc();//request JVM to run GC
        System.out.println("Main method ends");
    }
}

/*
 * possible output:
 * Main method ends
 * finalize() method called
 * or sometimes:
 * Main method ends
 * 
 * In this above program we didn't call the finalize method.because when the Gc happen finalize automatically calls.
 */