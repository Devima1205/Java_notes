package oop.Enc_Abs;

abstract class Car{
    abstract void start();
}
class Tesla extends Car{
    void start(){
        System.out.println("Car starting with button");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        Car c = new Tesla();
        c.start();
    }
}

/*
 * In this program we create reference type for Car(parent class) and we create object for Tesla(childe class).
 * so we only know the reference type is c so we decide car method will be run. but internally at run time tesla class method will be run.this
 * is know as the abstraction.we don't know how internally it is work.this detail is hide.
 */