package oop.Static;
class Outer{
    static class Inner{
        void display(){
            System.out.println("Static nested class");
        }
    }
}
public class StaticNested {
    public static void main(String[] args){
         Outer.Inner obj = new Outer.Inner();
         obj.display();
    }
}
/*
    In above program we don't create a object for outer class because the inner class is used static keyword.
  so the inner class don't need outer class object.but the inner class method need an inner class object so we create a object
  for inner class.Outer.Inner obj it means .we call the inner class using outer class name and create obj for inner class.
  suppose we declare display method static that time we don't need an object.we call like this -> Outer.Inner.display()-> in this line we decare display method also a static variable.

 */