/*8
 * Singleton means - if we want to don't create an multiple object for a class.that time we use singlton.it creates one object and shares it other objects.
 * Instance simply means an object created from a class.
 * toString() - 
 */

package oop.Singleton;
class Single{
    private static Single instance = null;
    private Single(){
        //System.out.println("Constructor ");
    }//private constructor (no one can use new)
    public static Single getInstance(){
        if(instance == null){
            instance = new Single();//constructor runs only here
        }
        return instance;//return existing object
    }

}
public class Singleton{
    public static void main(String[] args) {
        Single obj1 = Single.getInstance();//first call constructor called
        Single obj2 = Single.getInstance();//second call No constructor call
        System.out.println(obj1 == obj2);//true
    }
}
/**
 *first we declare one object and assign the object value null
 second line private Single(){} -> private prevents object creating from outside the class
 Single()->Constructor - creates the object
 {} - > suppose it constructor have body inside the body we write some code like print or initialize value.This constructor must do the other
 statements inside the constructor.that's why we create empty block.so the empty private constructor acts like a gateKeeper - it blocks
 others from using new,and only allows the class itself to create that one single object.
 constructor only call one time.

public static Single getInstance() -> in this line single means not an constructor or class name.in this line single meanse returntype.
It's the class name,used as the return type of the method.That means this method returns an object of type Single.

This getInstance checks if the object are created or not.if create it not call the constructor.if not create call the constructor and create object.

obj1 and obj2 share the same instances so we don't use the new instead of we use className.methodname() like this -> single.getInstance.

getInstance it is a user defined function.we use whatever name we want.
we use get because in private datas we use get and set
 */