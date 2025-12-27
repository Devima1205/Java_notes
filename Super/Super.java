package oop.Super;
/**
 * The super keyword is used inside a subclass(child class)to refer to the parent class
 * To access - parent class variables(same variable name),parent method(same method name),call parent class constructor
 * Important Rules
 * 1.super must be the first statement inside a constructor.
 * 2.you can use super only inside a child class
 * 3.you can't use super inside a static method
 * 4.you can't use super to access private members of parent class
 * super.variable -> access parent variables
 * super.method() -> call parent method
 * super() -> call parent constructor
 * 
 *we mention super keyword use subclass so where we use subclasses ? we use subclasses in inheritance so use super keyword for inheritance.
  */

class Animal{
    String color = "White";
}
class Dog extends Animal{
    String color = "Black";
    void printColor(){
        System.out.println(color);//child class color - black
        System.out.println(super.color);//parent class color - white
    }
}
public class Super {
    public static void main(String[] args) {
       Dog d = new Dog();
       d.printColor(); 
    }
}
