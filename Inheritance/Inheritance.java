package oop.Inheritance;
/**
 * Inheritance means one class acquires(gets) the properties and behaviours (variables and methods) of another class.
 * It is like a child inheriting qualities from parents.
 * In Java:
 * The parent class is called Super Class or Base Class.
 * The child class is called Sub Class or Derived Class.
 * We use the keyword extends.
 * why do we use inheritance?
 * To resue code(no need to rewrite same methods)
 * To reduce duplicate code
 * To increase readability
 * To achieve method overriding(polymorphism)
 * Types of Inheritance in Java
 * 1.Single Inheritance(one parent -> on)
 * 2.Multilevel Inheritance (Gradparent -> parent-> child)
 * 3.Hierachical Inheritance (one parent -> multiple children)
 * java does not support Multiple Inheritance using classes(because of ambiguity problems) But it supports mulitple inheritance through interfaces.
 */
class Animal{
    void eat(){
        System.out.println("Animals eat food");
    }
}
class Dog extends Animal{
  void bark(){
    System.out.println("Dog barks");
  }
}
public class Inheritance{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}
