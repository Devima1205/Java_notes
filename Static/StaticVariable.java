/*
 * static -> it belongs to the class, not the object.
 * Static have more types:
 * 1.static variable
 * 2.satic methods
 * 3.static block
 * 4.static class(nested class)
 * 
 * 1.Static Varibales
 *  A static variable is shared by all objects of a class.It is created only once in memory,when the class is loded.
 * shared by all objects means - if one class is used by many objects that all objects have same value of static varibles value
 * For example:
 * below program - > Student class objects are s1 and s2 these 2 objects print the same name of the college name.because it is static variable.names are different but college name same.
 */

package oop.Static;

class Student{
    static String college = "ABC College";//shared by all
    String name;//instance variable
    Student(String n){
        name = n;
    }
    void show(){
        System.out.println(name+" - "+college);
    }
}

public class StaticVariable {
    public  static void main(String[] args){
        Student s1 = new Student("Devi");
        Student s2 = new Student("Saravana");
        s1.show();
        s2.show();
        Student.college="XYZ University";//changing college name.it change for all object
        s1.show();
        s2.show();
        s1.college="Mano College";
        s1.show();
        s2.show();
    }
}
/*
 *   we change the college name using Student class not using object.because static belongs to the class not an object.
 * above example i change the college name "Mano College".It is looks like we change only for s1 object but it is change also a s2 object because
 * college name is a static varibale.
 */