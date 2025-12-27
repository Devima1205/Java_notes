package oop.Abst_Interface;

class Car{
    interface Engine{
        void start();
    }
}
class Tesla implements Car.Engine{
    public void start(){
        System.out.println("Engine started");
    }
}
public  class Nest_Interface{
    public static void main(String[] args) {
        Car.Engine e = new Tesla();
        e.start();
    }
}

