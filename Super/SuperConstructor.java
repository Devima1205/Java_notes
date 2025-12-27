//You can call the parent's constructor using super()
package oop.Super;

class Ani(){
   Ani(){
    System.out.println("Animal Constructor");
   }
}
class Dogg extends Ani{
    Dogg(){
        super();
        System.out.println("Dog Constructor");
    }
}

public class SuperConstructor {
    public static void main(String[] args) {
        Dog d = new Dog();
    }
}
