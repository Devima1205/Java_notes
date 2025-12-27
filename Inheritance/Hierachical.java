package oop.Inheritance;
class Animal{
    void legs(){
        System.out.println("I have four legs");
    }
}
class Dog extends Animal{
    void dogN(){
        System.out.println("Dog class");
    }
}
class Cat extends Animal{
    void catN(){
        System.out.println("Cat Class");
    }
}
public class Hierachical {
   public static void main(String[] args) {
      Dog d = new Dog();
      d.dogN();
      d.legs();
      Cat c = new Cat();
      c.catN();
      c.legs();
   }
}
