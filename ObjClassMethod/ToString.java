package oop.ObjClassMethod;

class Student{
    int id=101;
    String name = "Devi";
    /*
    public String toString(){
        return "ID:"+id+",Name:"+name;
    }*/
}
public class ToString {
    public static void main(String[] args){
         Student s =new Student();
         System.out.println(s.toString()); // or sout(s)

    }
}
