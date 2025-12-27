package oop.Inheritance;

class GrandParent{
    void gp(){
        System.out.println("This is the Grandparent class");
    }
}
class Parent extends GrandParent{
    void pt(){
        System.out.println("This is the Parent class");
    }
}
 class  Child extends Parent {
    void cd(){
        System.out.println("This is the Child Class");
    }
}
public class MultiLevel {
    public static void main(String[] args) {
        Child c = new Child();
        c.gp();
        c.pt();
        c.cd();
    }
}
