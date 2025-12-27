/**
 * final and this keyword 
 * final- > 
 * final varibale can't be changed.
 * used with varibales - makes them constant(can't change after initialisation).
 * used with classes - can't be inherited.
 * used with methods - can't be overridden in a subclass.
 * this - > 
 * constructor using 'this' keyword,'this' refers to the current object.
 * Refers to the current object.
 * used to differentiate between instance varibales and parameters with the same name.
 * can be used to call anohter constructor in the same class(this()).
 */
package oop.Keyword;

class Student{
    final int rollNumber;
    String name;
    Student(int rollNumber,String name){
        this.rollNumber=rollNumber;
        this.name=name;
    }
    void display(){
        System.out.println("Roll Number:"+this.rollNumber);
        System.out.println("Name:"+this.name);
    }
}
final class College{
    void showMessage(){
        System.out.println("Welcome to Thiruvalluvar College!");
    }
}
/*class College2 extends College{ -> final class can't inherit
    void display(){
        System.out.println("This is college 2 class");
    }
}*/
public class Keyword {
    public static void main(String[] args) {
        Student s1 = new Student(101,"Devi");
        //s1.rollNumber=103; -> final keyword variable can't change
        s1.display();
        Student s2 = new Student(102,"Gayu");
        s2.display();
        /* College2 c = new College2();
        c.showMessage();
        c.display();   // final class can't inherit
        */
    }
}
