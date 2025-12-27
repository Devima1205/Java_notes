package oop.Super;

class Animal{
    void eat(){
        System.out.println("Animal class eat method");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("Dog class eat method");
    }
    void show(){
        super.eat();
        eat();
    }
}
public class SuperMethod {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
    }
}
