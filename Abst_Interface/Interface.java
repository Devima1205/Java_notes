package oop.Abst_Interface;

interface Divisable{
    void start();
    void stop();
}
class Carr implements Divisable{
    public void start(){
        System.out.println("Car start");
    }
    public void stop(){
        System.out.println("Car stop");
    }
}
class Bike implements Divisable{
    public void start(){
        System.out.println("Bike start");
    }
    public void stop(){
        System.out.println("Bike stop");
    }
}
public class Interface {
    public static void main(String[] args) {
        Divisable d = new Bike();
        d.start();
        //in interface we can't create a object because we have no body of method (incomplete method).java can't create an object of something that has no method body.
        //only create a refrence
    }
}
