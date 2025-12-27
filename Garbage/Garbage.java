/*
 *    Garbage collection in java is the process by which the JVM automatically removes unused or unrefernced objects from 
 * memory to free up space and improve performance.
 * why it is needed?
 * in java memory stored heap
 * object no longer used or referenced - occupies memory
 * memory is not cleared it may cause memory leaks or outofmemoryerror.
 * CG automatically deleted unused objects,so we don't have to free memory manually(unlike in c or c++).
 * How it works?
 * object creation:heap memory
 * Reference removal:when the refernce varibale pointing to that object is reassigned or goes out of scope,the object
 * becomes unreachable.
 * Garbage Collector action:The JVM's CG identifies such unreachable objects & deallocates their memory.
 */
package oop.Garbage;
public class Garbage{
    public static void main(String[] args){
        String str = new String("Hello");//str references "hello"
        str = new String("World");//"hello" object is now unreachable
        System.gc();//suggests JVM to run GC
    }
    @Override
    protected void finalize() throws Throwable{
       System.out.println("Garbage Collected object");
    }
}
/**
 * What do this program?
 * Heap:"Hello"
 * Reference:str->"Hello"
 * Heap before line:
 * "Hello" -> str
 * Heap after line:
 * "Hello"(unreachable)
 * "world"->str   since hello is unreachable it becomes eligible for garbage collection.
 * System.gc() -> this requests the JVM to start the Garbage Collector.
 * It is not guaranteed that CG will run immediately - the JVM decides.
 * If the GC runs,it will:
 *     Find the "Hello" object(unreachable).
 *     Remove it from memory
 *     Before removing,it may call the finalize() method on that object.
 * It is just a request not a command
 * Think of it like politely asking:
 * "Hey JVM,if you have time,please clean up unused objects.
 * But the JVM might reply:"NOt now-I'm busy,Maybe later."
 *If JVM need any extra memory that time it is check unreachable objects.if there is available any unused objects it will do GC.
  so even if you never write system.gc(),the GC will still run automatically in the background.
  Think of it like:
  "Whether you tell it or not,the cleaner(JVM) will eventually clean the room(memory) when it's needed".
  But in c and c++ it needs to reallocation it not happen automatically.we must write it in c and c++.

  if GC happens,the JVM checks whether a finalize() method is overriden.if it exists,JVM will call it once before deleting the object.
  if it doesn't exist,the object is directly removed.
  you don't need overrid finalize(),GC will still happen automatically,but nothing will be displayed because the default 
  finalize() method is empty.
  if you don't write your own finalize() method - it will not print anything.it will not run any extra logic before deleting the object.
  */