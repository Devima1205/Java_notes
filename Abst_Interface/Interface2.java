package oop.Abst_Interface;

interface A{
    void show();
}
interface B{
    void display();
}
class Test implements A,B{
    public void show(){
        System.out.println("show");
    }
    public void display(){
        System.out.println("display");  
    }
}
public class Interface2 {
    public static void main(String[] args) {
        Test t = new Test();
        t.show();
        t.display();
        A a = new Test();
        a.show();
        B b = new Test();
        b.display();
    }
}
