package oop.Abst_Interface;

abstract class Caarr{
    abstract void start();
    void wheels(){
        System.out.println("Car has 4 wheels");
    }
}
interface Electric{
    void charge();
}
class Teslaa extends Caarr implements Electric{
       void start(){
        System.out.println("start with button");
       }
       public void charge(){
        System.out.println("Charging.....");
       }
}
public class Abs_Int {
    public static void main(String[] args) {
        Teslaa t = new Teslaa();
        t.start();
        t.wheels();
        t.charge();
    }
}
