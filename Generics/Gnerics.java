package oop.Generics;
class Box<T>{//Generic class // T generic class type
    T value;
    public void set(T value){
        this.value=value;
    }
    public T get(){
        return value;
    }
    public <U> void printData(T data1, U data2){//generic method // U generic metho type
        System.out.println("T data:"+data1);
        System.out.println("U data:"+data2);
    }
}


public class Gnerics {
    public static void main(String[] args) {
        Box<Integer> intBox=new Box<>();
        intBox.set(100);
        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        Box<String> box = new Box<>();
        box.printData("First", 123);
        box.printData("Name", 45.67);

    }
}

/*
   why get only T and printData<T> ?
   get - here T is the type of alue stored in box.get() returns the stored value,so return type must be T.
   <T> before the return type means this is a generic method.it tells java:"This method works with any data type"
 * why class have T and method have U ?
 * when i change U to T it gives error why?
 * because T comes from the class type.U comes from the method type.if i write both T then it clash/conflict.
 * java can't decide:
 * is T from the class?
 * or is T from the method?
 * Example:in a class room two students have same name.teacher calls ram both two ram come.teacher becomes confused.same as the computer.
 * 
 * Differnce between Generic method vs genric class
 * Generic Method:
 * Has <T> before return type
 * used only inside that method
 * Ex: public <T> void display(T data){}
 * Generic class:
 * Has <T> after class name
 * All methods can use T
 * Ex: class Box<T>{}
 * 
 */

