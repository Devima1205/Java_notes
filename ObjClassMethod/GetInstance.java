package oop.ObjClassMethod;

class A{

}
class B extends A{

}
public class GetInstance {
    public static void main(String[] args) {
        A a= new A();
        B b=new B();
        System.out.println(b instanceof A);//true -> because b is inherit A and instanceof also work child class
        System.out.println(a.getClass()==b.getClass());//false -> because getclass only check the same class not child or parent
    }
}
