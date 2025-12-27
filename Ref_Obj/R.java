package oop.Ref_Obj;
class Animal{
    void sound(){
        System.out.println("Animal class Sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog class Sound");
    }
    void eat(){
        System.out.println("Dog class eat method");
    }
}
public class R{
    public static void main(String[] args){
           Animal a = new Dog();
           a.sound();
           //a.eat(); it is make an error because eat method is not a member of an animal class .
           Animal b = new Dog();//upcaste
           Dog d = (Dog) b;//downcaste
           d.eat();//now execute 

    }
}
