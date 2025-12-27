package oop.ObjClassMethod;

class Ex{
    int id;
    Ex(int id){
        this.id=id;
    }
    @Override
    public int hashCode(){
        return id;//simple example
    }
    @Override
    public boolean equals(Object obj){//this Object means Object class.all java class inherit this object class.why this Object obj? we pass the object throw the equals function calling.so we mention the object syntax.suppose if we pass the integer value to the function we write syntex(int value) same as the equal.
        Ex e =(Ex)obj;//in this line we coverting the obj into Ex.Because if didn't convert it java thinks this obj is Object class object.so we mention it this obj refer Ex class.
        return this.id==e.id;
    }
}
public class Hashcode {
    public static void main(String[] args) {
        Ex e1=new Ex(10);
        Ex e2=new Ex(10);
        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
        System.out.println(e1.equals(e2));
    }
}

/*
 * If two objects are equal then their hashCode must be same.
 * Default hashCode():If you don't override it,the default hashCode() gives a value based on the object's     
 * in equals method Object-it is class obj is a object for Object class.Method signature must be Object class but the reference variblae is obj or any other.
 */