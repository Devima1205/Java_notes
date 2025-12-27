/**
 * toString() is a method defined in the object class,which is the parent class of all java calsses.That meanse every class in
 * java automatically has a toString() method,even if you don't write it yourself.
 * The toString() method returns a string representation of an object - usually used whe you print an object
 */
package oop.Singleton;

class Student {
    String name = "Devi";
    int age = 21;

    @Override
    public String toString() {
        return "Student[name=" + name + ",age=" + age + "]";
    }
}

public class ToString {

    public static void main(String[] args) {
        Student s1 = new Student();
        // System.out.println(s1);this sout call before the tostring override.
        System.out.println(s1.toString()); // sout(s1) this and s1.tostring both are same.
    }
}
/*
 * we print s1 object.this s1 object automatically calls th object class
 * tostring method and holds the classname@hashcode.
 * tostring() - a string description of th object "Classname@hashcode"
 * we ovveride the tostring() method . after ovverride this is print what we
 * want to print.
 * sout(s1) and sout(s1.tostring()) these two's print the same thing. s1
 * automatically call the toString().
 * after ovverride it print what we write in the code for toString() method.
 * 
 * we use toString in way to ways.
 * 1.print the class object.
 * 2.second is print the array elemnts.
 * 
 * 2.suppose if we print th arr direclty like this -> (arr) it display the
 * address of the array -> [I@hascode.
 * we use loops to print array elemnts or use Arrays.toString() for print the
 * array elemnts and it coverts whole array into a sting.
 * 
 * toString() - method that converts one object into a string
 * Arrays.toString() - static helper method that coverts the whole array into a
 * string.
 * 
 * -----------------------------------------------------------------------------
 * Question              |          Answer
 * -----------------------------------------------------------------------------
 * is arry an object?    |           yes
 * -----------------------------------------------------------------------------
 * why to String?        |       Because everything we print must appear as text
 * -----------------------------------------------------------------------------
 * Does toString() change | No,it just creats a string representation for display
 * data type?
 */