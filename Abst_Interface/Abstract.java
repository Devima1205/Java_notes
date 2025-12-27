package oop.Abst_Interface;
 
abstract class Car{
     abstract void start();//every car must implement this.we can't do the only method declaration in normal class.
     void wheels(){//common behaviour
        System.out.println("Car has 4 wheels");
     }
}
class Maruti extends Car{
    void start(){
        System.out.println("Strats with key");
    }
}
class Tesla extends Car{
    void start(){
        System.out.println("Starts with button");
    }
}
public class Abstract {
    public static void main(String[] args) {
        Car c = new Tesla();
        c.start();
        //Car c1= new Car(); -> this line gives an error.Because we can't create an object of an abstract class.
        //why?because an abstract class has at least one incomplete method(abstract method).java can't create an object containing an incomplete method.
        //can't create an object but can create a reference
    }
}
